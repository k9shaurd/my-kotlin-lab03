import kotlin.test.Test
import kotlin.test.assertEquals

class MainTest {

    @Test
    fun testRowsGetValue() {
        val row = Rows("Test")
        assertEquals("Test", row.getValue())
    }

    @Test
    fun testRowsLength() {
        val row = Rows("Hello")
        assertEquals(5, row.length)
    }

    @Test
    fun testRowsInsertLetter() {
        val row = Rows("abc")
        assertEquals("a b c", row.insertLetter())
    }

    @Test
    fun testUpperCaseLetterConstructor() {
        val up = UpperCaseLetter("mixedCase")
        assertEquals("MIXEDCASE", up.getValue())
    }

    @Test
    fun testUpperCaseLetterInsertLetter() {
        val up = UpperCaseLetter("HI")
        assertEquals("H/I", up.insertLetter())
    }

    @Test
    fun testUpperCaseLetterLength() {
        val up = UpperCaseLetter("world")
        assertEquals(5, up.length)
    }

    @Test
    fun testLowerCaseLetterConstructor() {
        val down = LowerCaseLetter("MixedCase")
        assertEquals("mixedcase", down.getValue())
    }

    @Test
    fun testLowerCaseLetterInsertLetter() {
        val down = LowerCaseLetter("BYE")
        assertEquals("b\\y\\e", down.insertLetter())
    }

    @Test
    fun testLowerCaseLetterLength() {
        val down = LowerCaseLetter("WORLD")
        assertEquals(5, down.length)
    }
}