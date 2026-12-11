package lexicon

/** A lexicon tag. Generated code subclasses it once per lexicon class; two tags are equal when their ids are. */
public open class L(final override val `__`: String) : I {
    final override fun equals(other: Any?): Boolean = other is L && other.`__` == `__`
    final override fun hashCode(): Int = `__`.hashCode()
    final override fun toString(): String = `__`
}

/** This tag with [index], e.g. `app.document[id]`. */
public operator fun <A : L> A.get(index: Any): K<A> = K(this, mapOf(this to index))
