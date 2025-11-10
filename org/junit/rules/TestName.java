// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestName.java

package org.junit.rules;

import org.junit.runner.Description;

// Referenced classes of package org.junit.rules:
//            TestWatcher

public class TestName extends TestWatcher
{

    public TestName()
    {
    }

    protected void starting(Description d)
    {
        name = d.getMethodName();
    }

    public String getMethodName()
    {
        return name;
    }

    private String name;
}
