// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssumptionViolatedException.java

package org.junit;

import org.hamcrest.Matcher;

public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException
{

    public AssumptionViolatedException(Object actual, Matcher matcher)
    {
        super(actual, matcher);
    }

    public AssumptionViolatedException(String message, Object expected, Matcher matcher)
    {
        super(message, expected, matcher);
    }

    public AssumptionViolatedException(String message)
    {
        super(message);
    }

    public AssumptionViolatedException(String assumption, Throwable t)
    {
        super(assumption, t);
    }

    private static final long serialVersionUID = 1L;
}
