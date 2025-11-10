// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexField.java

package org.apache.commons.math3.complex;

import java.io.Serializable;
import org.apache.commons.math3.Field;

// Referenced classes of package org.apache.commons.math3.complex:
//            Complex

public class ComplexField
    implements Field, Serializable
{
    private static class LazyHolder
    {

        private static final ComplexField INSTANCE = new ComplexField();



        private LazyHolder()
        {
        }
    }


    private ComplexField()
    {
    }

    public static ComplexField getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public Complex getOne()
    {
        return Complex.ONE;
    }

    public Complex getZero()
    {
        return Complex.ZERO;
    }

    public Class getRuntimeClass()
    {
        return org/apache/commons/math3/complex/Complex;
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


    private static final long serialVersionUID = 0xaaec939d5bae4fc2L;
}
