// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllOf.java

package org.hamcrest.core;

import java.util.*;
import org.hamcrest.*;

public class AllOf extends DiagnosingMatcher
{

    public AllOf(Iterable matchers)
    {
        this.matchers = matchers;
    }

    public boolean matches(Object o, Description mismatch)
    {
        for(Iterator i$ = matchers.iterator(); i$.hasNext();)
        {
            Matcher matcher = (Matcher)i$.next();
            if(!matcher.matches(o))
            {
                mismatch.appendDescriptionOf(matcher).appendText(" ");
                matcher.describeMismatch(o, mismatch);
                return false;
            }
        }

        return true;
    }

    public void describeTo(Description description)
    {
        description.appendList("(", " and ", ")", matchers);
    }

    public static Matcher allOf(Iterable matchers)
    {
        return new AllOf(matchers);
    }

    public static transient Matcher allOf(Matcher matchers[])
    {
        return allOf(((Iterable) (Arrays.asList(matchers))));
    }

    public static Matcher allOf(Matcher first, Matcher second)
    {
        List matchers = new ArrayList(2);
        matchers.add(first);
        matchers.add(second);
        return allOf(((Iterable) (matchers)));
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third)
    {
        List matchers = new ArrayList(3);
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        return allOf(((Iterable) (matchers)));
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth)
    {
        List matchers = new ArrayList(4);
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        return allOf(((Iterable) (matchers)));
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth)
    {
        List matchers = new ArrayList(5);
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        matchers.add(fifth);
        return allOf(((Iterable) (matchers)));
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth, Matcher sixth)
    {
        List matchers = new ArrayList(6);
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        matchers.add(fifth);
        matchers.add(sixth);
        return allOf(((Iterable) (matchers)));
    }

    private final Iterable matchers;
}
