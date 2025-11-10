// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assume.java

package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;

// Referenced classes of package org.junit:
//            AssumptionViolatedException

public class Assume
{

    public Assume()
    {
    }

    public static void assumeTrue(boolean b)
    {
        assumeThat(Boolean.valueOf(b), CoreMatchers.is(Boolean.valueOf(true)));
    }

    public static void assumeFalse(boolean b)
    {
        assumeTrue(!b);
    }

    public static void assumeTrue(String message, boolean b)
    {
        if(!b)
            throw new AssumptionViolatedException(message);
        else
            return;
    }

    public static void assumeFalse(String message, boolean b)
    {
        assumeTrue(message, !b);
    }

    public static transient void assumeNotNull(Object objects[])
    {
        assumeThat(Arrays.asList(objects), CoreMatchers.everyItem(CoreMatchers.notNullValue()));
    }

    public static void assumeThat(Object actual, Matcher matcher)
    {
        if(!matcher.matches(actual))
            throw new AssumptionViolatedException(actual, matcher);
        else
            return;
    }

    public static void assumeThat(String message, Object actual, Matcher matcher)
    {
        if(!matcher.matches(actual))
            throw new AssumptionViolatedException(message, actual, matcher);
        else
            return;
    }

    public static void assumeNoException(Throwable e)
    {
        assumeThat(e, CoreMatchers.nullValue());
    }

    public static void assumeNoException(String message, Throwable e)
    {
        assumeThat(message, e, CoreMatchers.nullValue());
    }
}
