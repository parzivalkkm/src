// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Arg.java

package fj.test;

import fj.F;
import fj.Show;
import java.io.Serializable;

public final class Arg
{

    private Arg(Object value, int shrinks)
    {
        this.value = value;
        this.shrinks = shrinks;
    }

    public static Arg arg(Object value, int shrinks)
    {
        return new Arg(value, shrinks);
    }

    public Object value()
    {
        return value;
    }

    public int shrinks()
    {
        return shrinks;
    }

    private final Object value;
    private final int shrinks;
    public static final Show argShow = Show.showS(new F() {

        public String f(Arg arg)
        {
            return (new StringBuilder()).append(Show.anyShow().showS(arg.value)).append(arg.shrinks <= 0 ? "" : (new StringBuilder()).append(" (").append(arg.shrinks).append(" shrink").append(arg.shrinks != 1 ? ((Object) (Character.valueOf('s'))) : "").append(')').toString()).toString();
        }

        public volatile Object f(Object obj)
        {
            return f((Arg)obj);
        }

    }
);



}
