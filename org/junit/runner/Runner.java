// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Runner.java

package org.junit.runner;

import org.junit.runner.notification.RunNotifier;

// Referenced classes of package org.junit.runner:
//            Describable, Description

public abstract class Runner
    implements Describable
{

    public Runner()
    {
    }

    public abstract Description getDescription();

    public abstract void run(RunNotifier runnotifier);

    public int testCount()
    {
        return getDescription().testCount();
    }
}
