// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableMessageMatcher.java

package org.junit.internal.matchers;

import org.hamcrest.*;

public class ThrowableMessageMatcher extends TypeSafeMatcher
{

    public ThrowableMessageMatcher(Matcher matcher)
    {
        this.matcher = matcher;
    }

    public void describeTo(Description description)
    {
        description.appendText("exception with message ");
        description.appendDescriptionOf(matcher);
    }

    protected boolean matchesSafely(Throwable item)
    {
        return matcher.matches(item.getMessage());
    }

    protected void describeMismatchSafely(Throwable item, Description description)
    {
        description.appendText("message ");
        matcher.describeMismatch(item.getMessage(), description);
    }

    public static Matcher hasMessage(Matcher matcher)
    {
        return new ThrowableMessageMatcher(matcher);
    }

    protected volatile void describeMismatchSafely(Object x0, Description x1)
    {
        describeMismatchSafely((Throwable)x0, x1);
    }

    protected volatile boolean matchesSafely(Object x0)
    {
        return matchesSafely((Throwable)x0);
    }

    private final Matcher matcher;
}
