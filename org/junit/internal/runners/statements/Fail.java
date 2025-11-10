// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Fail.java

package org.junit.internal.runners.statements;

import org.junit.runners.model.Statement;

public class Fail extends Statement
{

    public Fail(Throwable e)
    {
        error = e;
    }

    public void evaluate()
        throws Throwable
    {
        throw error;
    }

    private final Throwable error;
}
