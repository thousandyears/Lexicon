# Kotlin Lexicon

The runtime for Kotlin generated from a lexicon by the `kotlin-lexicon` generator. It is the Kotlin version of `SwiftLexicon`, and is multiplatform: JVM, iOS and macOS.

```sh
swift run lexicon-generate my.taskpaper --type kotlin-lexicon
```

```kotlin
dependencies {
    implementation("com.github.ghosalmartin.Lexicon:kotlin-lexicon:<tag>") // JVM; JitPack cannot build Apple targets
}
```

## Tags

Each lexicon class becomes an `L_…` class and an `I_…` interface, and each child becomes a property:

```kotlin
test.one.more.time.toString()      // "test.one.more.time"
test.two.bad == test.two.no.good   // synonyms are the tag they stand for
```

## Indexed tags

Indexing a tag gives a `K`, which keeps its indices as you go down to children:

```kotlin
val k = test.one[1].more[2].time["3"]

k.toString()            // "test.one[1].more[2].time[3]"
k.`___`                 // test.one.more.time
k.index()               // "3"
k.index(test.one)       // 1
```

As in Swift, the id, tag and indices are named `__`, `___` and `____` so that they never hide a lexicon child of the same name. Kotlin needs backticks for these names.

## Limitations

- Sibling names that differ only by case, such as `One` and `one`, generate classes whose files overwrite each other on case-insensitive file systems (macOS by default), which fails at runtime.
- A class with two types that both have a child of the same name can't use that child: Kotlin reports an ambiguous call. Swift has the same problem.

## Testing

`Tests/KotlinLexiconTests/Resources/test.kt` is what the generator must produce for `test.taskpaper`. The Swift tests check the generator against it, and `./gradlew jvmTest macosArm64Test` here compiles it and tests the runtime with it.
