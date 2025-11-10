// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Prop.scala

package scala.sys;

import scala.Predef$;

// Referenced classes of package scala.sys:
//            Prop

public final class Prop$
{

    public Prop apply(String key, Prop.Creator evidence$1)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return ((Prop.Creator)evidence$1).apply(key);
    }

    private Prop$()
    {
    }

    public static final Prop$ MODULE$ = this;

    static 
    {
        new Prop$();
    }
}
