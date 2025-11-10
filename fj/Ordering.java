// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordering.java

package fj;


public final class Ordering extends Enum
{

    public static Ordering[] values()
    {
        return (Ordering[])$VALUES.clone();
    }

    public static Ordering valueOf(String name)
    {
        return (Ordering)Enum.valueOf(fj/Ordering, name);
    }

    private Ordering(String s, int i)
    {
        super(s, i);
    }

    public static final Ordering LT;
    public static final Ordering EQ;
    public static final Ordering GT;
    private static final Ordering $VALUES[];

    static 
    {
        LT = new Ordering("LT", 0);
        EQ = new Ordering("EQ", 1);
        GT = new Ordering("GT", 2);
        $VALUES = (new Ordering[] {
            LT, EQ, GT
        });
    }
}
