// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterizedAssertionError.java

package org.junit.experimental.theories.internal;

import java.util.*;

public class ParameterizedAssertionError extends AssertionError
{

    public transient ParameterizedAssertionError(Throwable targetException, String methodName, Object params[])
    {
        super(String.format("%s(%s)", new Object[] {
            methodName, join(", ", params)
        }));
        initCause(targetException);
    }

    public boolean equals(Object obj)
    {
        return (obj instanceof ParameterizedAssertionError) && toString().equals(obj.toString());
    }

    public int hashCode()
    {
        return toString().hashCode();
    }

    public static transient String join(String delimiter, Object params[])
    {
        return join(delimiter, ((Collection) (Arrays.asList(params))));
    }

    public static String join(String delimiter, Collection values)
    {
        StringBuilder sb = new StringBuilder();
        Iterator iter = values.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object next = iter.next();
            sb.append(stringValueOf(next));
            if(iter.hasNext())
                sb.append(delimiter);
        } while(true);
        return sb.toString();
    }

    private static String stringValueOf(Object next)
    {
        try
        {
            return String.valueOf(next);
        }
        catch(Throwable e)
        {
            return "[toString failed]";
        }
    }

    private static final long serialVersionUID = 1L;
}
