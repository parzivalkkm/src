// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FractionField.java

package org.apache.commons.math.fraction;

import java.io.Serializable;
import org.apache.commons.math.Field;

// Referenced classes of package org.apache.commons.math.fraction:
//            Fraction

public class FractionField
    implements Field, Serializable
{
    private static class LazyHolder
    {

        private static final FractionField INSTANCE = new FractionField();



        private LazyHolder()
        {
        }
    }


    private FractionField()
    {
    }

    public static FractionField getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public Fraction getOne()
    {
        return Fraction.ONE;
    }

    public Fraction getZero()
    {
        return Fraction.ZERO;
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


    private static final long serialVersionUID = 0xee8b82397cef452fL;
}
