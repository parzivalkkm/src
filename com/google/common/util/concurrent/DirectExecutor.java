// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectExecutor.java

package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

final class DirectExecutor extends Enum
    implements Executor
{

    public static DirectExecutor[] values()
    {
        return (DirectExecutor[])$VALUES.clone();
    }

    public static DirectExecutor valueOf(String name)
    {
        return (DirectExecutor)Enum.valueOf(com/google/common/util/concurrent/DirectExecutor, name);
    }

    private DirectExecutor(String s, int i)
    {
        super(s, i);
    }

    public void execute(Runnable command)
    {
        command.run();
    }

    public String toString()
    {
        return "MoreExecutors.directExecutor()";
    }

    public static final DirectExecutor INSTANCE;
    private static final DirectExecutor $VALUES[];

    static 
    {
        INSTANCE = new DirectExecutor("INSTANCE", 0);
        $VALUES = (new DirectExecutor[] {
            INSTANCE
        });
    }
}
