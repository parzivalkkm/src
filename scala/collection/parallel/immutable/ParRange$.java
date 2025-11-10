// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParRange.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.immutable.Range;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParRange

public final class ParRange$
    implements Serializable
{

    public ParRange apply(int start, int end, int step, boolean inclusive)
    {
        return new ParRange(((Range) (inclusive ? ((Range) (new scala.collection.immutable.Range.Inclusive(start, end, step))) : new Range(start, end, step))));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ParRange$()
    {
    }

    public static final ParRange$ MODULE$ = this;

    static 
    {
        new ParRange$();
    }
}
