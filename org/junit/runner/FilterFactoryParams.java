// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterFactoryParams.java

package org.junit.runner;


// Referenced classes of package org.junit.runner:
//            Description

public final class FilterFactoryParams
{

    public FilterFactoryParams(Description topLevelDescription, String args)
    {
        if(args == null || topLevelDescription == null)
        {
            throw new NullPointerException();
        } else
        {
            this.topLevelDescription = topLevelDescription;
            this.args = args;
            return;
        }
    }

    public String getArgs()
    {
        return args;
    }

    public Description getTopLevelDescription()
    {
        return topLevelDescription;
    }

    private final Description topLevelDescription;
    private final String args;
}
