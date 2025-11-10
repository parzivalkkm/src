// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decimal64Field.java

package org.apache.commons.math3.util;

import org.apache.commons.math3.Field;

// Referenced classes of package org.apache.commons.math3.util:
//            Decimal64

public class Decimal64Field
    implements Field
{

    private Decimal64Field()
    {
    }

    public static final Decimal64Field getInstance()
    {
        return INSTANCE;
    }

    public Decimal64 getZero()
    {
        return Decimal64.ZERO;
    }

    public Decimal64 getOne()
    {
        return Decimal64.ONE;
    }

    public Class getRuntimeClass()
    {
        return org/apache/commons/math3/util/Decimal64;
    }

    public volatile Object getOne()
    {
        return getOne();
    }

    public volatile Object getZero()
    {
        return getZero();
    }

    private static final Decimal64Field INSTANCE = new Decimal64Field();

}
