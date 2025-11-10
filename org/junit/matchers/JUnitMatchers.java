// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnitMatchers.java

package org.junit.matchers;

import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.hamcrest.core.CombinableMatcher;
import org.junit.internal.matchers.StacktracePrintingMatcher;

public class JUnitMatchers
{

    public JUnitMatchers()
    {
    }

    /**
     * @deprecated Method hasItem is deprecated
     */

    public static Matcher hasItem(Object element)
    {
        return CoreMatchers.hasItem(element);
    }

    /**
     * @deprecated Method hasItem is deprecated
     */

    public static Matcher hasItem(Matcher elementMatcher)
    {
        return CoreMatchers.hasItem(elementMatcher);
    }

    /**
     * @deprecated Method hasItems is deprecated
     */

    public static transient Matcher hasItems(Object elements[])
    {
        return CoreMatchers.hasItems(elements);
    }

    /**
     * @deprecated Method hasItems is deprecated
     */

    public static transient Matcher hasItems(Matcher elementMatchers[])
    {
        return CoreMatchers.hasItems(elementMatchers);
    }

    /**
     * @deprecated Method everyItem is deprecated
     */

    public static Matcher everyItem(Matcher elementMatcher)
    {
        return CoreMatchers.everyItem(elementMatcher);
    }

    /**
     * @deprecated Method containsString is deprecated
     */

    public static Matcher containsString(String substring)
    {
        return CoreMatchers.containsString(substring);
    }

    /**
     * @deprecated Method both is deprecated
     */

    public static org.hamcrest.core.CombinableMatcher.CombinableBothMatcher both(Matcher matcher)
    {
        return CoreMatchers.both(matcher);
    }

    /**
     * @deprecated Method either is deprecated
     */

    public static org.hamcrest.core.CombinableMatcher.CombinableEitherMatcher either(Matcher matcher)
    {
        return CoreMatchers.either(matcher);
    }

    public static Matcher isThrowable(Matcher throwableMatcher)
    {
        return StacktracePrintingMatcher.isThrowable(throwableMatcher);
    }

    public static Matcher isException(Matcher exceptionMatcher)
    {
        return StacktracePrintingMatcher.isException(exceptionMatcher);
    }
}
