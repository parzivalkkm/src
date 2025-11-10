// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Three.java

package fj.data.fingertrees;

import fj.F;
import fj.data.Stream;
import fj.data.vector.V3;

// Referenced classes of package fj.data.fingertrees:
//            Digit, Measured

public final class Three extends Digit
{

    Three(Measured m, V3 as)
    {
        super(m);
        this.as = as;
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(as._1())).f(((F)aff.f(as._2())).f(((F)aff.f(as._3())).f(z)));
    }

    public Object foldLeft(F bff, Object z)
    {
        return as.toStream().foldLeft(bff, z);
    }

    public Object match(F one, F two, F three, F four)
    {
        return three.f(this);
    }

    public V3 values()
    {
        return as;
    }

    private final V3 as;
}
