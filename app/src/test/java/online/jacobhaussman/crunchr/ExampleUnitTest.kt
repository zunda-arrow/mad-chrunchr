package online.jacobhaussman.crunchr

import online.jacobhaussman.crunchr.math.doMath
import online.jacobhaussman.crunchr.math.parseMathExpression
import org.junit.Test

import org.junit.Assert.*

/**
 *  local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun testMath() {
        assertEquals(doMath("1"), 1.0, .01);
        assertEquals(doMath("1+1"), 2.0, .01);
    }

    @Test
    fun testHarderMath() {
        assertEquals(doMath("1+1+1"), 3.0, .01);
    }

    @Test
    fun testParens() {
        assertEquals(doMath("(1+1)"), 2.0, .01);
        assertEquals(doMath("2*(1+1)"), 4.0, .01);
        assertEquals(doMath("(1+1)*2"), 4.0, .01);
        assertEquals(doMath("(1+1)*(1+5)"), 12.0, .01);
    }

    @Test
    fun testDecimal() {
        assertEquals(doMath("1.5+1.5"), 3.0, .01);
    }

    @Test
    fun testNegative() {
        assertEquals(doMath("1+-1"), 0.0, .01);
        assertEquals(doMath("1+-2"), -1.0, .01);
        assertEquals(doMath("-1.5+-1.5"), -3.0, .01);
    }
}