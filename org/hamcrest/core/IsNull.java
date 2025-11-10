// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsNull.java

package org.hamcrest.core;

import org.hamcrest.*;

// Referenced classes of package org.hamcrest.core:
//            IsNot

public class IsNull extends BaseMatcher
{

    public IsNull()
    {
    }

    public boolean matches(Object o)
    {
        return o == null;
    }

    public void describeTo(Description description)
    {
        description.appendText("null");
    }

    public static Matcher nullValue()
    {
        return new IsNull();
    }

    public static Matcher notNullValue()
    {
        return IsNot.not(nullValue());
    }

    public static Matcher nullValue(Class type)
    {
        return new IsNull();
    }

    public static Matcher notNullValue(Class type)
    {
        return IsNot.not(nullValue(type));
    }
}
