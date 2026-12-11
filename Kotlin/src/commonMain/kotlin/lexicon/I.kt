package lexicon

/** Anything identified by a lexicon id, such as `app.document.editor`. */
public interface I {
    /** The id. Named so that it cannot collide with a lexicon child, which generated code adds as a property. */
    public val `__`: String
}
