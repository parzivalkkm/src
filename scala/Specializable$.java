// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Specializable.scala

package scala;


// Referenced classes of package scala:
//            Tuple9, Byte$, Short$, Int$, 
//            Long$, Char$, Float$, Double$, 
//            Boolean$, Unit$, Tuple10, package$, 
//            Tuple4, Tuple5, Tuple7, Specializable

public final class Specializable$
{

    public final Specializable.Group Primitives()
    {
        return Primitives;
    }

    public final Specializable.Group Everything()
    {
        return Everything;
    }

    public final Specializable.Group Bits32AndUp()
    {
        return Bits32AndUp;
    }

    public final Specializable.Group Integral()
    {
        return Integral;
    }

    public final Specializable.Group AllNumeric()
    {
        return AllNumeric;
    }

    public final Specializable.Group BestOfBreed()
    {
        return BestOfBreed;
    }

    private Specializable$()
    {
        Primitives = new Specializable.Group(new Tuple9(Byte$.MODULE$, Short$.MODULE$, Int$.MODULE$, Long$.MODULE$, Char$.MODULE$, Float$.MODULE$, Double$.MODULE$, Boolean$.MODULE$, Unit$.MODULE$));
        Everything = new Specializable.Group(new Tuple10(Byte$.MODULE$, Short$.MODULE$, Int$.MODULE$, Long$.MODULE$, Char$.MODULE$, Float$.MODULE$, Double$.MODULE$, Boolean$.MODULE$, Unit$.MODULE$, package$.MODULE$.AnyRef()));
        Bits32AndUp = new Specializable.Group(new Tuple4(Int$.MODULE$, Long$.MODULE$, Float$.MODULE$, Double$.MODULE$));
        Integral = new Specializable.Group(new Tuple5(Byte$.MODULE$, Short$.MODULE$, Int$.MODULE$, Long$.MODULE$, Char$.MODULE$));
        AllNumeric = new Specializable.Group(new Tuple7(Byte$.MODULE$, Short$.MODULE$, Int$.MODULE$, Long$.MODULE$, Char$.MODULE$, Float$.MODULE$, Double$.MODULE$));
        BestOfBreed = new Specializable.Group(new Tuple5(Int$.MODULE$, Double$.MODULE$, Boolean$.MODULE$, Unit$.MODULE$, package$.MODULE$.AnyRef()));
    }

    public static final Specializable$ MODULE$ = this;
    private final Specializable.Group Primitives;
    private final Specializable.Group Everything;
    private final Specializable.Group Bits32AndUp;
    private final Specializable.Group Integral;
    private final Specializable.Group AllNumeric;
    private final Specializable.Group BestOfBreed;

    static 
    {
        new Specializable$();
    }
}
