// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Two.java

package fj.data.fingertrees;

import fj.F;
import fj.data.Stream;
import fj.data.vector.V2;

// Referenced classes of package fj.data.fingertrees:
//            Digit, Measured

public final class Two extends Digit
{

    Two(Measured m, V2 as)
    {
        super(m);
        this.as = as;
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(as._1())).f(((F)aff.f(as._2())).f(z));
    }

    public Object foldLeft(F bff, Object z)
    {
        return as.toStream().foldLeft(bff, z);
    }

    public Object match(F one, F two, F three, F four)
    {
        return two.f(this);
    }

    public V2 values()
    {
        return as;
    }

    private final V2 as;
}
