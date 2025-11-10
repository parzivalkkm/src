// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CycleRecoverable.java

package com.sun.xml.bind;

import javax.xml.bind.Marshaller;

public interface CycleRecoverable
{
    public static interface Context
    {

        public abstract Marshaller getMarshaller();
    }


    public abstract Object onCycleDetected(Context context);
}
