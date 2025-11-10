// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JDKRandomGenerator.java

package org.apache.commons.math3.random;

import java.util.Random;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomGenerator, RandomGeneratorFactory

public class JDKRandomGenerator extends Random
    implements RandomGenerator
{

    public JDKRandomGenerator()
    {
    }

    public void setSeed(int seed)
    {
        setSeed(seed);
    }

    public void setSeed(int seed[])
    {
        setSeed(RandomGeneratorFactory.convertToLong(seed));
    }

    private static final long serialVersionUID = 0x94833f2bcd744382L;
}
