// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayComparisonFailure.java

package org.junit.internal;

import java.util.*;

public class ArrayComparisonFailure extends AssertionError
{

    public ArrayComparisonFailure(String message, AssertionError cause, int index)
    {
        fMessage = message;
        initCause(cause);
        addDimension(index);
    }

    public void addDimension(int index)
    {
        fIndices.add(0, Integer.valueOf(index));
    }

    public String getMessage()
    {
        StringBuilder sb = new StringBuilder();
        if(fMessage != null)
            sb.append(fMessage);
        sb.append("arrays first differed at element ");
        for(Iterator i$ = fIndices.iterator(); i$.hasNext(); sb.append("]"))
        {
            int each = ((Integer)i$.next()).intValue();
            sb.append("[");
            sb.append(each);
        }

        sb.append("; ");
        sb.append(getCause().getMessage());
        return sb.toString();
    }

    public String toString()
    {
        return getMessage();
    }

    private static final long serialVersionUID = 1L;
    private final List fIndices = new ArrayList();
    private final String fMessage;
}
