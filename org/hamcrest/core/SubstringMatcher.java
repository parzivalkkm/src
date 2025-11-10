// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstringMatcher.java

package org.hamcrest.core;

import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

public abstract class SubstringMatcher extends TypeSafeMatcher
{

    protected SubstringMatcher(String substring)
    {
        this.substring = substring;
    }

    public boolean matchesSafely(String item)
    {
        return evalSubstringOf(item);
    }

    public void describeMismatchSafely(String item, Description mismatchDescription)
    {
        mismatchDescription.appendText("was \"").appendText(item).appendText("\"");
    }

    public void describeTo(Description description)
    {
        description.appendText("a string ").appendText(relationship()).appendText(" ").appendValue(substring);
    }

    protected abstract boolean evalSubstringOf(String s);

    protected abstract String relationship();

    public volatile void describeMismatchSafely(Object x0, Description x1)
    {
        describeMismatchSafely((String)x0, x1);
    }

    public volatile boolean matchesSafely(Object x0)
    {
        return matchesSafely((String)x0);
    }

    protected final String substring;
}
