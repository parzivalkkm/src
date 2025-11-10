// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnyOf.java

package org.hamcrest.core;

import java.util.*;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

// Referenced classes of package org.hamcrest.core:
//            ShortcutCombination

public class AnyOf extends ShortcutCombination
{

    public AnyOf(Iterable matchers)
    {
        super(matchers);
    }

    public boolean matches(Object o)
    {
        return matches(o, true);
    }

    public void describeTo(Description description)
    {
        describeTo(description, "or");
    }

    public static AnyOf anyOf(Iterable matchers)
    {
        return new AnyOf(matchers);
    }

    public static transient AnyOf anyOf(Matcher matchers[])
    {
        return anyOf(((Iterable) (Arrays.asList(matchers))));
    }

    public static AnyOf anyOf(Matcher first, Matcher second)
    {
        List matchers = new ArrayList();
        matchers.add(first);
        matchers.add(second);
        return anyOf(((Iterable) (matchers)));
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third)
    {
        List matchers = new ArrayList();
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        return anyOf(((Iterable) (matchers)));
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth)
    {
        List matchers = new ArrayList();
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        return anyOf(((Iterable) (matchers)));
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth)
    {
        List matchers = new ArrayList();
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        matchers.add(fifth);
        return anyOf(((Iterable) (matchers)));
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth, Matcher sixth)
    {
        List matchers = new ArrayList();
        matchers.add(first);
        matchers.add(second);
        matchers.add(third);
        matchers.add(fourth);
        matchers.add(fifth);
        matchers.add(sixth);
        return anyOf(((Iterable) (matchers)));
    }

    public volatile void describeTo(Description x0, String x1)
    {
        super.describeTo(x0, x1);
    }
}
