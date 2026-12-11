import lexicon.K
import lexicon.get
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull

/** Runs against the generator's expected output, `Tests/KotlinLexiconTests/Resources/test.kt`. */
class KTest {

    @Test
    fun code() {
        assertEquals("test.one.more.time.one.more.time", test.one.more.time.one.more.time.toString())
        assertEquals(test.two.no.good, test.two.bad)
        assertEquals("test.two.no.good", test.two.bad.toString())
    }

    @Test
    fun k() {
        val k = test.one[1].more[2].time["3"].one[0]

        assertEquals(test.one.more.time.one, k.`___`)
        assertEquals("test.one[1].more[2].time[3].one[0]", k.toString())

        assertEquals(0, k.index())
        assertEquals(1, k.index(test.one))
        assertEquals(2, k.index(test.one.more))
        assertEquals("3", k.index(test.one.more.time))
        assertNull(k.index(test.two))
    }

    @Test
    fun `an index can be skipped or replaced`() {
        assertEquals("test.one.more[2].time", test.one.more[2].time.toString())
        assertEquals("test.one[2]", test.one[1][2].toString())
        assertEquals(test.one.more.time, K(test.one.more.time).`___`)
        assertEquals("test.one.more.time", K(test.one.more.time).toString())
    }

    @Test
    fun `synonyms keep their indices`() {
        assertEquals("test.two[5].no.good", test.two[5].bad.toString())
        assertEquals(test.two[5].no.good, test.two[5].bad)
    }

    @Test
    fun equality() {
        assertEquals(test.one[1].more, test.one[1].more)
        assertEquals(setOf(test.one[1].more), setOf(test.one[1].more))
        assertNotEquals(test.one[1].more, test.one[2].more)
        // Like Swift, indices compare by value and type, even when they print the same.
        assertNotEquals(test.one[1].more, test.one["1"].more)
        assertEquals(test.one[1].more.toString(), test.one["1"].more.toString())
    }

    @Test
    fun `synonyms of inherited children are the tag they stand for`() {
        assertEquals(test.one.good, test.one.fine)
        assertEquals("test.one[1].good", test.one[1].fine.toString())
    }

    @Test
    fun `keywords are names like any other`() {
        assertEquals("object.in[2]", `object`.`in`[2].toString())
    }
}
