// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SliceInterval.scala

package scala.collection.generic;

import scala.Predef$;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.generic:
//            SliceInterval

public final class SliceInterval$
{

    public SliceInterval apply(int from, int until)
    {
        Predef$ predef$ = Predef$.MODULE$;
        int lo = RichInt$.MODULE$.max$extension(from, 0);
        Predef$ predef$1 = Predef$.MODULE$;
        int hi = RichInt$.MODULE$.max$extension(until, 0);
        return hi > lo ? new SliceInterval(lo, hi) : new SliceInterval(lo, lo);
    }

    private SliceInterval$()
    {
    }

    public static final SliceInterval$ MODULE$ = this;

    static 
    {
        new SliceInterval$();
    }
}
