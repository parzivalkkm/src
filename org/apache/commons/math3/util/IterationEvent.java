// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterationEvent.java

package org.apache.commons.math3.util;

import java.util.EventObject;

public class IterationEvent extends EventObject
{

    public IterationEvent(Object source, int iterations)
    {
        super(source);
        this.iterations = iterations;
    }

    public int getIterations()
    {
        return iterations;
    }

    private static final long serialVersionUID = 0x1330240L;
    private final int iterations;
}
