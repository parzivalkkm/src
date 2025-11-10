// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Every.java

package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.*;

public class Every extends TypeSafeDiagnosingMatcher
{

    public Every(Matcher matcher)
    {
        this.matcher = matcher;
    }

    public boolean matchesSafely(Iterable collection, Description mismatchDescription)
    {
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object t = i$.next();
            if(!matcher.matches(t))
            {
                mismatchDescription.appendText("an item ");
                matcher.describeMismatch(t, mismatchDescription);
                return false;
            }
        }

        return true;
    }

    public void describeTo(Description description)
    {
        description.appendText("every item is ").appendDescriptionOf(matcher);
    }

    public static Matcher everyItem(Matcher itemMatcher)
    {
        return new Every(itemMatcher);
    }

    public volatile boolean matchesSafely(Object x0, Description x1)
    {
        return matchesSafely((Iterable)x0, x1);
    }

    private final Matcher matcher;
}
