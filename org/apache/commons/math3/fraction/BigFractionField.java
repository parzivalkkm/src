// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigFractionField.java

package org.apache.commons.math3.fraction;

import java.io.Serializable;
import org.apache.commons.math3.Field;

// Referenced classes of package org.apache.commons.math3.fraction:
//            BigFraction

public class BigFractionField
    implements Field, Serializable
{
    private static class LazyHolder
    {

        private static final BigFractionField INSTANCE = new BigFractionField();



        private LazyHolder()
        {
        }
    }


    private BigFractionField()
    {
    }

    public static BigFractionField getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public BigFraction getOne()
    {
        return BigFraction.ONE;
    }

    public BigFraction getZero()
    {
        return BigFraction.ZERO;
    }

    public Class getRuntimeClass()
    {
        return org/apache/commons/math3/fraction/BigFraction;
    }

    private Object readResolve()
    {
        return LazyHolder.INSTANCE;
    }

    public volatile Object getOne()
    {
        return getOne();
    }

    public volatile Object getZero()
    {
        return getZero();
    }


    private static final long serialVersionUID = 0xe86ae49a7df36379L;
}
