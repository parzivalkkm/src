// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultipleFailureException.java

package org.junit.runners.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.internal.Throwables;

public class MultipleFailureException extends Exception
{

    public MultipleFailureException(List errors)
    {
        fErrors = new ArrayList(errors);
    }

    public List getFailures()
    {
        return Collections.unmodifiableList(fErrors);
    }

    public String getMessage()
    {
        StringBuilder sb = new StringBuilder(String.format("There were %d errors:", new Object[] {
            Integer.valueOf(fErrors.size())
        }));
        Throwable e;
        for(Iterator i$ = fErrors.iterator(); i$.hasNext(); sb.append(String.format("\n  %s(%s)", new Object[] {
    e.getClass().getName(), e.getMessage()
})))
            e = (Throwable)i$.next();

        return sb.toString();
    }

    public static void assertEmpty(List errors)
        throws Exception
    {
        if(errors.isEmpty())
            return;
        if(errors.size() == 1)
            throw Throwables.rethrowAsException((Throwable)errors.get(0));
        else
            throw new org.junit.internal.runners.model.MultipleFailureException(errors);
    }

    private static final long serialVersionUID = 1L;
    private final List fErrors;
}
