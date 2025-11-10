// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsInstanceOf.java

package org.hamcrest.core;

import org.hamcrest.*;

public class IsInstanceOf extends DiagnosingMatcher
{

    public IsInstanceOf(Class expectedClass)
    {
        this.expectedClass = expectedClass;
        matchableClass = matchableClass(expectedClass);
    }

    private static Class matchableClass(Class expectedClass)
    {
        if(Boolean.TYPE.equals(expectedClass))
            return java/lang/Boolean;
        if(Byte.TYPE.equals(expectedClass))
            return java/lang/Byte;
        if(Character.TYPE.equals(expectedClass))
            return java/lang/Character;
        if(Double.TYPE.equals(expectedClass))
            return java/lang/Double;
        if(Float.TYPE.equals(expectedClass))
            return java/lang/Float;
        if(Integer.TYPE.equals(expectedClass))
            return java/lang/Integer;
        if(Long.TYPE.equals(expectedClass))
            return java/lang/Long;
        if(Short.TYPE.equals(expectedClass))
            return java/lang/Short;
        else
            return expectedClass;
    }

    protected boolean matches(Object item, Description mismatch)
    {
        if(null == item)
        {
            mismatch.appendText("null");
            return false;
        }
        if(!matchableClass.isInstance(item))
        {
            mismatch.appendValue(item).appendText((new StringBuilder()).append(" is a ").append(item.getClass().getName()).toString());
            return false;
        } else
        {
            return true;
        }
    }

    public void describeTo(Description description)
    {
        description.appendText("an instance of ").appendText(expectedClass.getName());
    }

    public static Matcher instanceOf(Class type)
    {
        return new IsInstanceOf(type);
    }

    public static Matcher any(Class type)
    {
        return new IsInstanceOf(type);
    }

    private final Class expectedClass;
    private final Class matchableClass;
}
