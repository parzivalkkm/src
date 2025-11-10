// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeMethod.java

package org.junit.internal.runners.statements;

import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

public class InvokeMethod extends Statement
{

    public InvokeMethod(FrameworkMethod testMethod, Object target)
    {
        this.testMethod = testMethod;
        this.target = target;
    }

    public void evaluate()
        throws Throwable
    {
        testMethod.invokeExplosively(target, new Object[0]);
    }

    private final FrameworkMethod testMethod;
    private final Object target;
}
