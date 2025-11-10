// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   One.java

package fj.data.fingertrees;

import fj.F;

// Referenced classes of package fj.data.fingertrees:
//            Digit, Measured

public final class One extends Digit
{

    One(Measured m, Object a)
    {
        super(m);
        this.a = a;
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(a)).f(z);
    }

    public Object foldLeft(F bff, Object z)
    {
        return ((F)bff.f(z)).f(a);
    }

    public Object match(F one, F two, F three, F four)
    {
        return one.f(this);
    }

    public Object value()
    {
        return a;
    }

    private final Object a;
}
