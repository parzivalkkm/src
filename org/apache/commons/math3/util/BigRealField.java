// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigRealField.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import org.apache.commons.math3.Field;

// Referenced classes of package org.apache.commons.math3.util:
//            BigReal

public class BigRealField
    implements Field, Serializable
{
    private static class LazyHolder
    {

        private static final BigRealField INSTANCE = new BigRealField();



        private LazyHolder()
        {
        }
    }


    private BigRealField()
    {
    }

    public static BigRealField getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public BigReal getOne()
    {
        return BigReal.ONE;
    }

    public BigReal getZero()
    {
        return BigReal.ZERO;
    }

    public Class getRuntimeClass()
    {
        return org/apache/commons/math3/util/BigReal;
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


    private static final long serialVersionUID = 0x42023cdab7cf97f7L;
}
