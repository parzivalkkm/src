// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunBefores.java

package org.junit.internal.runners.statements;

import java.util.Iterator;
import java.util.List;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

public class RunBefores extends Statement
{

    public RunBefores(Statement next, List befores, Object target)
    {
        this.next = next;
        this.befores = befores;
        this.target = target;
    }

    public void evaluate()
        throws Throwable
    {
        FrameworkMethod before;
        for(Iterator i$ = befores.iterator(); i$.hasNext(); before.invokeExplosively(target, new Object[0]))
            before = (FrameworkMethod)i$.next();

        next.evaluate();
    }

    private final Statement next;
    private final Object target;
    private final List befores;
}
