// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Boolean.scala

package scala;


// Referenced classes of package scala:
//            Boolean$

public abstract class Boolean
{

    public static String toString()
    {
        return Boolean$.MODULE$.toString();
    }

    public static boolean unbox(Object obj)
    {
        return Boolean$.MODULE$.unbox(obj);
    }

    public static Boolean box(boolean flag)
    {
        return Boolean$.MODULE$.box(flag);
    }

    public Boolean()
    {
    }

    public abstract boolean unary_$bang();

    public abstract boolean $eq$eq(boolean flag);

    public abstract boolean $bang$eq(boolean flag);

    public abstract boolean $bar$bar(boolean flag);

    public abstract boolean $amp$amp(boolean flag);

    public abstract boolean $bar(boolean flag);

    public abstract boolean $amp(boolean flag);

    public abstract boolean $up(boolean flag);
}
