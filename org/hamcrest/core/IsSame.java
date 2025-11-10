// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsSame.java

package org.hamcrest.core;

import org.hamcrest.*;

public class IsSame extends BaseMatcher
{

    public IsSame(Object object)
    {
        this.object = object;
    }

    public boolean matches(Object arg)
    {
        return arg == object;
    }

    public void describeTo(Description description)
    {
        description.appendText("sameInstance(").appendValue(object).appendText(")");
    }

    public static Matcher sameInstance(Object target)
    {
        return new IsSame(target);
    }

    public static Matcher theInstance(Object target)
    {
        return new IsSame(target);
    }

    private final Object object;
}
