// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsEqual.java

package org.hamcrest.core;

import java.lang.reflect.Array;
import org.hamcrest.*;

public class IsEqual extends BaseMatcher
{

    public IsEqual(Object equalArg)
    {
        expectedValue = equalArg;
    }

    public boolean matches(Object actualValue)
    {
        return areEqual(actualValue, expectedValue);
    }

    public void describeTo(Description description)
    {
        description.appendValue(expectedValue);
    }

    private static boolean areEqual(Object actual, Object expected)
    {
        if(actual == null)
            return expected == null;
        if(expected != null && isArray(actual))
            return isArray(expected) && areArraysEqual(actual, expected);
        else
            return actual.equals(expected);
    }

    private static boolean areArraysEqual(Object actualArray, Object expectedArray)
    {
        return areArrayLengthsEqual(actualArray, expectedArray) && areArrayElementsEqual(actualArray, expectedArray);
    }

    private static boolean areArrayLengthsEqual(Object actualArray, Object expectedArray)
    {
        return Array.getLength(actualArray) == Array.getLength(expectedArray);
    }

    private static boolean areArrayElementsEqual(Object actualArray, Object expectedArray)
    {
        for(int i = 0; i < Array.getLength(actualArray); i++)
            if(!areEqual(Array.get(actualArray, i), Array.get(expectedArray, i)))
                return false;

        return true;
    }

    private static boolean isArray(Object o)
    {
        return o.getClass().isArray();
    }

    public static Matcher equalTo(Object operand)
    {
        return new IsEqual(operand);
    }

    private final Object expectedValue;
}
