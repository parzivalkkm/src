// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Statement.java

package org.junit.runners.model;


public abstract class Statement
{

    public Statement()
    {
    }

    public abstract void evaluate()
        throws Throwable;
}
