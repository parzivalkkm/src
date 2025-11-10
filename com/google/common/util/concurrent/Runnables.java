// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Runnables.java

package com.google.common.util.concurrent;


public final class Runnables
{

    public static Runnable doNothing()
    {
        return EMPTY_RUNNABLE;
    }

    private Runnables()
    {
    }

    private static final Runnable EMPTY_RUNNABLE = new Runnable() {

        public void run()
        {
        }

    }
;

}
