// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjenesisStd.java

package org.objenesis;

import org.objenesis.strategy.StdInstantiatorStrategy;

// Referenced classes of package org.objenesis:
//            ObjenesisBase

public class ObjenesisStd extends ObjenesisBase
{

    public ObjenesisStd()
    {
        super(new StdInstantiatorStrategy());
    }

    public ObjenesisStd(boolean useCache)
    {
        super(new StdInstantiatorStrategy(), useCache);
    }
}
