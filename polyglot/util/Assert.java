// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assert.java

package polyglot.util;


public final class Assert
{
    private static class AssertionFailedError extends Error
    {

        public AssertionFailedError()
        {
        }

        public AssertionFailedError(String s)
        {
            super(s);
        }
    }


    public static void check(boolean ok)
    {
        if(!ok)
            throw new AssertionFailedError("Assertion failed");
        else
            return;
    }

    public static void check(String condition, boolean ok)
    {
        if(!ok)
            throw new AssertionFailedError("Assertion \"" + condition + "\" failed.");
        else
            return;
    }

    private Assert()
    {
    }
}
