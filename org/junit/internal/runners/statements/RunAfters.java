// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunAfters.java

package org.junit.internal.runners.statements;

import java.util.*;
import org.junit.runners.model.*;

public class RunAfters extends Statement
{

    public RunAfters(Statement next, List afters, Object target)
    {
        this.next = next;
        this.afters = afters;
        this.target = target;
    }

    public void evaluate()
        throws Throwable
    {
        List errors = new ArrayList();
        next.evaluate();
        for(Iterator i$ = afters.iterator(); i$.hasNext();)
        {
            FrameworkMethod each = (FrameworkMethod)i$.next();
            try
            {
                each.invokeExplosively(target, new Object[0]);
            }
            catch(Throwable e)
            {
                errors.add(e);
            }
        }

        break MISSING_BLOCK_LABEL_217;
        Throwable e;
        e;
        errors.add(e);
        for(Iterator i$ = afters.iterator(); i$.hasNext();)
        {
            FrameworkMethod each = (FrameworkMethod)i$.next();
            try
            {
                each.invokeExplosively(target, new Object[0]);
            }
            catch(Throwable e)
            {
                errors.add(e);
            }
        }

        break MISSING_BLOCK_LABEL_217;
        Exception exception;
        exception;
        for(Iterator i$ = afters.iterator(); i$.hasNext();)
        {
            FrameworkMethod each = (FrameworkMethod)i$.next();
            try
            {
                each.invokeExplosively(target, new Object[0]);
            }
            catch(Throwable e)
            {
                errors.add(e);
            }
        }

        throw exception;
        MultipleFailureException.assertEmpty(errors);
        return;
    }

    private final Statement next;
    private final Object target;
    private final List afters;
}
