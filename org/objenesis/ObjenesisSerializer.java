// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjenesisSerializer.java

package org.objenesis;

import org.objenesis.strategy.SerializingInstantiatorStrategy;

// Referenced classes of package org.objenesis:
//            ObjenesisBase

public class ObjenesisSerializer extends ObjenesisBase
{

    public ObjenesisSerializer()
    {
        super(new SerializingInstantiatorStrategy());
    }

    public ObjenesisSerializer(boolean useCache)
    {
        super(new SerializingInstantiatorStrategy(), useCache);
    }
}
