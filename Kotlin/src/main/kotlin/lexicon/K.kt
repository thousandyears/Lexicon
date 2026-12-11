package lexicon

/**
 * A tag with indices for itself and its ancestors, e.g. `app.document[42].editor`.
 *
 * Generated code adds each child of [A] as a property, so `test.one[1].more` keeps the index of `one`.
 */
public class K<out A : I> private constructor(
    /** The tag. */
    public val `___`: A,
    /** The index of each indexed tag on the way to [___]. */
    public val `____`: Map<L, Any>,
) : I {

    /** The id with every index inserted after its tag, e.g. `app.document[42].editor`. */
    override val `__`: String = `____`.entries
        .sortedByDescending { it.key.`__`.length }
        .fold(`___`.`__`) { id, (tag, index) ->
            require(id.startsWith(tag.`__`)) { "$tag is not ${`___`.`__`} or one of its ancestors" }
            id.substring(0, tag.`__`.length) + "[$index]" + id.substring(tag.`__`.length)
        }

    /** The same tag with its own index set to [index]. */
    public operator fun get(index: Any): K<A> = K(`___`, `____` + (`___` as L to index))

    /** The index of [tag], by default this tag's own. */
    public fun index(tag: L = `___` as L): Any? = `____`[tag]

    override fun equals(other: Any?): Boolean = other is K<*> && other.`___` == `___` && other.`____` == `____`
    override fun hashCode(): Int = 31 * `___`.hashCode() + `____`.hashCode()
    override fun toString(): String = `__`

    public companion object {
        /** [tag] carrying [indices]; used by generated code to step from a tag to its child. */
        public operator fun <A : L> invoke(tag: A, indices: Map<L, Any> = emptyMap()): K<A> = K(tag, indices)
    }
}
