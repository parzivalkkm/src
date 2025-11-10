// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SliceInterval.scala

package scala.collection.generic;

import scala.Predef$;
import scala.math.package$;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.generic:
//            SliceInterval$

public class SliceInterval
{

    public static SliceInterval apply(int i, int j)
    {
        return SliceInterval$.MODULE$.apply(i, j);
    }

    public int from()
    {
        return from;
    }

    public int until()
    {
        return until;
    }

    public int width()
    {
        return until() - from();
    }

    public SliceInterval recalculate(int _from, int _until)
    {
        Predef$ predef$ = Predef$.MODULE$;
        int lo = RichInt$.MODULE$.max$extension(_from, 0);
        int elems = package$.MODULE$.min(_until - lo, width());
        int start = from() + lo;
        return elems > 0 ? new SliceInterval(start, start + elems) : new SliceInterval(from(), from());
    }

    public SliceInterval recalculate(SliceInterval interval)
    {
        return recalculate(interval.from(), interval.until());
    }

    public SliceInterval(int from, int until)
    {
        this.from = from;
        this.until = until;
        super();
    }

    private final int from;
    private final int until;
}
