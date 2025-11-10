// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssumptionViolatedException.java

package org.junit.internal;

import org.hamcrest.*;

public class AssumptionViolatedException extends RuntimeException
    implements SelfDescribing
{

    /**
     * @deprecated Method AssumptionViolatedException is deprecated
     */

    public AssumptionViolatedException(String assumption, boolean hasValue, Object value, Matcher matcher)
    {
        fAssumption = assumption;
        fValue = value;
        fMatcher = matcher;
        fValueMatcher = hasValue;
        if(value instanceof Throwable)
            initCause((Throwable)value);
    }

    /**
     * @deprecated Method AssumptionViolatedException is deprecated
     */

    public AssumptionViolatedException(Object value, Matcher matcher)
    {
        this(null, true, value, matcher);
    }

    /**
     * @deprecated Method AssumptionViolatedException is deprecated
     */

    public AssumptionViolatedException(String assumption, Object value, Matcher matcher)
    {
        this(assumption, true, value, matcher);
    }

    /**
     * @deprecated Method AssumptionViolatedException is deprecated
     */

    public AssumptionViolatedException(String assumption)
    {
        this(assumption, false, null, null);
    }

    /**
     * @deprecated Method AssumptionViolatedException is deprecated
     */

    public AssumptionViolatedException(String assumption, Throwable e)
    {
        this(assumption, false, null, null);
        initCause(e);
    }

    public String getMessage()
    {
        return StringDescription.asString(this);
    }

    public void describeTo(Description description)
    {
        if(fAssumption != null)
            description.appendText(fAssumption);
        if(fValueMatcher)
        {
            if(fAssumption != null)
                description.appendText(": ");
            description.appendText("got: ");
            description.appendValue(fValue);
            if(fMatcher != null)
            {
                description.appendText(", expected: ");
                description.appendDescriptionOf(fMatcher);
            }
        }
    }

    private static final long serialVersionUID = 2L;
    private final String fAssumption;
    private final boolean fValueMatcher;
    private final Object fValue;
    private final Matcher fMatcher;
}
