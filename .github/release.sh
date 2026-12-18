#!/usr/bin/env bash
# Releases what is new since the last version, if any of it is a feature or a fix. The next semantic version comes from
# the conventional commit subjects since the last tag: a breaking change (`type!:`, or `BREAKING CHANGE:` in a body)
# bumps the major, or the minor while the major is 0; a `feat` bumps the minor; a `fix`, `perf` or `build(deps)` the
# patch. The first release is 0.1.0. It is tagged by a GitHub release whose notes list those commits, and JitPack is
# asked to build it; the release job then publishes it to GitHub Packages.
#
# Run in CI by the release job, with GH_TOKEN set, on the commit to release. DRY_RUN=1 prints the version and the notes
# and releases nothing.
set -euo pipefail

if [ -n "$(git tag --contains HEAD --list 'v*')" ]; then
    echo "Already released in $(git tag --contains HEAD --list 'v*' | head -1)."
    exit 0
fi

last=$(git describe --tags --abbrev=0 --match 'v[0-9]*.[0-9]*.[0-9]*' 2>/dev/null || true)
range=${last:+$last..}HEAD
# The type of a subject, after an optional ticket prefix such as VCOM-123/.
ticket='^([A-Z][A-Z0-9]*-[0-9]+/)?'
subjects=$(git log --no-merges --format=%s "$range")

pick() { grep -E "${ticket}$1(\([^)]*\))?!?: " <<<"$subjects" || true; }
breaking=$( { grep -E "${ticket}[a-z]+(\([^)]*\))?!: " <<<"$subjects" || true; } )
broken_body=$(git log --no-merges --format=%b "$range" | grep -E '^BREAKING[ -]CHANGE: ' || true)
features=$(pick feat)
fixes=$(pick fix)
performance=$(pick perf)
dependencies=$(pick 'build\(deps\)')

if [ -z "$last" ]; then
    next=0.1.0
else
    IFS=. read -r major minor patch <<<"${last#v}"
    if [ -n "$breaking$broken_body" ]; then
        if [ "$major" -eq 0 ]; then next="0.$((minor + 1)).0"; else next="$((major + 1)).0.0"; fi
    elif [ -n "$features" ]; then
        next="$major.$((minor + 1)).0"
    elif [ -n "$fixes$performance$dependencies" ]; then
        next="$major.$minor.$((patch + 1))"
    else
        echo "Nothing to release since $last: no feature, fix or breaking change."
        exit 0
    fi
fi
tag="v$next"

# Each subject as a line of the notes: the scope in bold, then what it does.
lines() { sed -E "s|${ticket}[a-z]+(\(([^)]*)\))?!?: (.*)|- **\3**: \4|; s|^- \*\*\*\*: |- |" <<<"$1"; }
if [ -z "$last" ]; then notes="The first release."; else notes=$(
    section() { [ -n "$2" ] && printf '## %s\n\n%s\n\n' "$1" "$(lines "$2")"; return 0; }
    section "Breaking changes" "$breaking"
    section "Features" "$features"
    section "Fixes" "$fixes"
    section "Performance" "$performance"
    section "Dependencies" "$(sort -u <<<"$dependencies" | sed '/^$/d')"
    [ -n "$last" ] && [ -n "${GITHUB_REPOSITORY:-}" ] && printf '**Changes**: https://github.com/%s/compare/%s...%s\n' "$GITHUB_REPOSITORY" "$last" "$tag"
    true
); fi

if [ "${DRY_RUN:-}" = 1 ]; then
    printf '%s\n\n%s\n' "$tag" "$notes"
    exit 0
fi

gh release create "$tag" --target "$(git rev-parse HEAD)" --title "$tag" --notes "$notes"
echo "Released $tag."
# For the steps that publish it: the version, as 1.2.3.
[ -n "${GITHUB_OUTPUT:-}" ] && echo "version=$next" >>"$GITHUB_OUTPUT"
# JitPack builds a version the first time it is asked for; ask now, so it is ready when someone needs it.
curl -fsS -m 30 -o /dev/null "https://jitpack.io/com/github/$GITHUB_REPOSITORY/$tag/build.log" || echo "JitPack didn't answer; it builds $tag when first asked."
