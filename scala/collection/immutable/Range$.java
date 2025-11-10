// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Range.scala

package scala.collection.immutable;

import scala.Serializable;

// Referenced classes of package scala.collection.immutable:
//            Range

public final class Range$
    implements Serializable
{

    public int MAX_PRINT()
    {
        return MAX_PRINT;
    }

    public int count(int start, int end, int step, boolean isInclusive)
    {
        boolean isEmpty;
        if(step == 0)
            throw new IllegalArgumentException("step cannot be 0.");
        isEmpty = start != end ? start >= end ? step > 0 : step < 0 : !isInclusive;
        if(!isEmpty) goto _L2; else goto _L1
_L1:
        0;
          goto _L3
_L2:
        long result;
        long gap = (long)end - (long)start;
        long jumps = gap / (long)step;
        boolean hasStub = isInclusive || gap % (long)step != 0L;
        result = jumps + (long)(hasStub ? 1 : 0);
        result <= 0x7fffffffL ? (int)result : -1;
_L3:
        return;
    }

    public int count(int start, int end, int step)
    {
        return count(start, end, step, false);
    }

    public Range apply(int start, int end, int step)
    {
        return new Range(start, end, step);
    }

    public Range apply(int start, int end)
    {
        return new Range(start, end, 1);
    }

    public Range.Inclusive inclusive(int start, int end, int step)
    {
        return new Range.Inclusive(start, end, step);
    }

    public Range.Inclusive inclusive(int start, int end)
    {
        return new Range.Inclusive(start, end, 1);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Range$()
    {
    }

    public static final Range$ MODULE$ = this;
    private final int MAX_PRINT = 512;

    static 
    {
        new Range$();
    }
}
