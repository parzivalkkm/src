// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assert.java

package junit.framework;


// Referenced classes of package junit.framework:
//            AssertionFailedError, ComparisonFailure

/**
 * @deprecated Class Assert is deprecated
 */

public class Assert
{

    protected Assert()
    {
    }

    public static void assertTrue(String message, boolean condition)
    {
        if(!condition)
            fail(message);
    }

    public static void assertTrue(boolean condition)
    {
        assertTrue(null, condition);
    }

    public static void assertFalse(String message, boolean condition)
    {
        assertTrue(message, !condition);
    }

    public static void assertFalse(boolean condition)
    {
        assertFalse(null, condition);
    }

    public static void fail(String message)
    {
        if(message == null)
            throw new AssertionFailedError();
        else
            throw new AssertionFailedError(message);
    }

    public static void fail()
    {
        fail(null);
    }

    public static void assertEquals(String message, Object expected, Object actual)
    {
        if(expected == null && actual == null)
            return;
        if(expected != null && expected.equals(actual))
        {
            return;
        } else
        {
            failNotEquals(message, expected, actual);
            return;
        }
    }

    public static void assertEquals(Object expected, Object actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, String expected, String actual)
    {
        if(expected == null && actual == null)
            return;
        if(expected != null && expected.equals(actual))
        {
            return;
        } else
        {
            String cleanMessage = message != null ? message : "";
            throw new ComparisonFailure(cleanMessage, expected, actual);
        }
    }

    public static void assertEquals(String expected, String actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, double expected, double actual, double delta)
    {
        if(Double.compare(expected, actual) == 0)
            return;
        if(Math.abs(expected - actual) > delta)
            failNotEquals(message, new Double(expected), new Double(actual));
    }

    public static void assertEquals(double expected, double actual, double delta)
    {
        assertEquals(null, expected, actual, delta);
    }

    public static void assertEquals(String message, float expected, float actual, float delta)
    {
        if(Float.compare(expected, actual) == 0)
            return;
        if(Math.abs(expected - actual) > delta)
            failNotEquals(message, new Float(expected), new Float(actual));
    }

    public static void assertEquals(float expected, float actual, float delta)
    {
        assertEquals(null, expected, actual, delta);
    }

    public static void assertEquals(String message, long expected, long actual)
    {
        assertEquals(message, Long.valueOf(expected), Long.valueOf(actual));
    }

    public static void assertEquals(long expected, long actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, boolean expected, boolean actual)
    {
        assertEquals(message, Boolean.valueOf(expected), Boolean.valueOf(actual));
    }

    public static void assertEquals(boolean expected, boolean actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, byte expected, byte actual)
    {
        assertEquals(message, Byte.valueOf(expected), Byte.valueOf(actual));
    }

    public static void assertEquals(byte expected, byte actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, char expected, char actual)
    {
        assertEquals(message, Character.valueOf(expected), Character.valueOf(actual));
    }

    public static void assertEquals(char expected, char actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, short expected, short actual)
    {
        assertEquals(message, Short.valueOf(expected), Short.valueOf(actual));
    }

    public static void assertEquals(short expected, short actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertEquals(String message, int expected, int actual)
    {
        assertEquals(message, Integer.valueOf(expected), Integer.valueOf(actual));
    }

    public static void assertEquals(int expected, int actual)
    {
        assertEquals(((String) (null)), expected, actual);
    }

    public static void assertNotNull(Object object)
    {
        assertNotNull(null, object);
    }

    public static void assertNotNull(String message, Object object)
    {
        assertTrue(message, object != null);
    }

    public static void assertNull(Object object)
    {
        if(object != null)
            assertNull((new StringBuilder()).append("Expected: <null> but was: ").append(object.toString()).toString(), object);
    }

    public static void assertNull(String message, Object object)
    {
        assertTrue(message, object == null);
    }

    public static void assertSame(String message, Object expected, Object actual)
    {
        if(expected == actual)
        {
            return;
        } else
        {
            failNotSame(message, expected, actual);
            return;
        }
    }

    public static void assertSame(Object expected, Object actual)
    {
        assertSame(null, expected, actual);
    }

    public static void assertNotSame(String message, Object expected, Object actual)
    {
        if(expected == actual)
            failSame(message);
    }

    public static void assertNotSame(Object expected, Object actual)
    {
        assertNotSame(null, expected, actual);
    }

    public static void failSame(String message)
    {
        String formatted = message == null ? "" : (new StringBuilder()).append(message).append(" ").toString();
        fail((new StringBuilder()).append(formatted).append("expected not same").toString());
    }

    public static void failNotSame(String message, Object expected, Object actual)
    {
        String formatted = message == null ? "" : (new StringBuilder()).append(message).append(" ").toString();
        fail((new StringBuilder()).append(formatted).append("expected same:<").append(expected).append("> was not:<").append(actual).append(">").toString());
    }

    public static void failNotEquals(String message, Object expected, Object actual)
    {
        fail(format(message, expected, actual));
    }

    public static String format(String message, Object expected, Object actual)
    {
        String formatted = "";
        if(message != null && message.length() > 0)
            formatted = (new StringBuilder()).append(message).append(" ").toString();
        return (new StringBuilder()).append(formatted).append("expected:<").append(expected).append("> but was:<").append(actual).append(">").toString();
    }
}
