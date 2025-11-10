// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutOfRangeException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class OutOfRangeException extends MathIllegalNumberException
{

    public OutOfRangeException(Number wrong, Number lo, Number hi)
    {
        this(((Localizable) (LocalizedFormats.OUT_OF_RANGE_SIMPLE)), wrong, lo, hi);
    }

    public OutOfRangeException(Localizable specific, Number wrong, Number lo, Number hi)
    {
        super(specific, wrong, new Object[] {
            lo, hi
        });
        this.lo = lo;
        this.hi = hi;
    }

    public Number getLo()
    {
        return lo;
    }

    public Number getHi()
    {
        return hi;
    }

    private static final long serialVersionUID = 0x18c7d429ab6c919L;
    private final Number lo;
    private final Number hi;
}
