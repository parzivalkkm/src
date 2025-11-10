// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsCollectionContaining.java

package org.hamcrest.core;

import java.util.*;
import org.hamcrest.*;

// Referenced classes of package org.hamcrest.core:
//            IsEqual, AllOf

public class IsCollectionContaining extends TypeSafeDiagnosingMatcher
{

    public IsCollectionContaining(Matcher elementMatcher)
    {
        this.elementMatcher = elementMatcher;
    }

    protected boolean matchesSafely(Iterable collection, Description mismatchDescription)
    {
        boolean isPastFirst = false;
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object item = i$.next();
            if(elementMatcher.matches(item))
                return true;
            if(isPastFirst)
                mismatchDescription.appendText(", ");
            elementMatcher.describeMismatch(item, mismatchDescription);
            isPastFirst = true;
        }

        return false;
    }

    public void describeTo(Description description)
    {
        description.appendText("a collection containing ").appendDescriptionOf(elementMatcher);
    }

    public static Matcher hasItem(Matcher itemMatcher)
    {
        return new IsCollectionContaining(itemMatcher);
    }

    public static Matcher hasItem(Object item)
    {
        return new IsCollectionContaining(IsEqual.equalTo(item));
    }

    public static transient Matcher hasItems(Matcher itemMatchers[])
    {
        List all = new ArrayList(itemMatchers.length);
        Matcher arr$[] = itemMatchers;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Matcher elementMatcher = arr$[i$];
            all.add(new IsCollectionContaining(elementMatcher));
        }

        return AllOf.allOf(all);
    }

    public static transient Matcher hasItems(Object items[])
    {
        List all = new ArrayList(items.length);
        Object arr$[] = items;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object element = arr$[i$];
            all.add(hasItem(element));
        }

        return AllOf.allOf(all);
    }

    protected volatile boolean matchesSafely(Object x0, Description x1)
    {
        return matchesSafely((Iterable)x0, x1);
    }

    private final Matcher elementMatcher;
}
