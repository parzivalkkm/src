// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableCauseMatcher.java

package org.junit.internal.matchers;

import org.hamcrest.*;

public class ThrowableCauseMatcher extends TypeSafeMatcher
{

    public ThrowableCauseMatcher(Matcher causeMatcher)
    {
        this.causeMatcher = causeMatcher;
    }

    public void describeTo(Description description)
    {
        description.appendText("exception with cause ");
        description.appendDescriptionOf(causeMatcher);
    }

    protected boolean matchesSafely(Throwable item)
    {
        return causeMatcher.matches(item.getCause());
    }

    protected void describeMismatchSafely(Throwable item, Description description)
    {
        description.appendText("cause ");
        causeMatcher.describeMismatch(item.getCause(), description);
    }

    public static Matcher hasCause(Matcher matcher)
    {
        return new ThrowableCauseMatcher(matcher);
    }

    protected volatile void describeMismatchSafely(Object x0, Description x1)
    {
        describeMismatchSafely((Throwable)x0, x1);
    }

    protected volatile boolean matchesSafely(Object x0)
    {
        return matchesSafely((Throwable)x0);
    }

    private final Matcher causeMatcher;
}
