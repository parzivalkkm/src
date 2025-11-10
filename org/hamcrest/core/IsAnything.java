// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsAnything.java

package org.hamcrest.core;

import org.hamcrest.*;

public class IsAnything extends BaseMatcher
{

    public IsAnything()
    {
        this("ANYTHING");
    }

    public IsAnything(String message)
    {
        this.message = message;
    }

    public boolean matches(Object o)
    {
        return true;
    }

    public void describeTo(Description description)
    {
        description.appendText(message);
    }

    public static Matcher anything()
    {
        return new IsAnything();
    }

    public static Matcher anything(String description)
    {
        return new IsAnything(description);
    }

    private final String message;
}
