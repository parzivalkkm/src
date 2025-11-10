// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendedAtomicInteger.java

package soot.jimple.infoflow.util;

import java.util.concurrent.atomic.AtomicInteger;

public class ExtendedAtomicInteger extends AtomicInteger
{

    public ExtendedAtomicInteger()
    {
    }

    public ExtendedAtomicInteger(int initialValue)
    {
        super(initialValue);
    }

    public void subtract(int diff)
    {
        int curValue;
        do
            curValue = get();
        while(!compareAndSet(curValue, curValue - diff));
    }

    private static final long serialVersionUID = 0xfaecf5c4369066e2L;
}
