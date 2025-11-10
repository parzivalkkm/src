// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberIsTooSmallException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class NumberIsTooSmallException extends MathIllegalNumberException
{

    public NumberIsTooSmallException(Number wrong, Number min, boolean boundIsAllowed)
    {
        this(((Localizable) (boundIsAllowed ? ((Localizable) (LocalizedFormats.NUMBER_TOO_SMALL)) : ((Localizable) (LocalizedFormats.NUMBER_TOO_SMALL_BOUND_EXCLUDED)))), wrong, min, boundIsAllowed);
    }

    public NumberIsTooSmallException(Localizable specific, Number wrong, Number min, boolean boundIsAllowed)
    {
        super(specific, wrong, new Object[] {
            min
        });
        this.min = min;
        this.boundIsAllowed = boundIsAllowed;
    }

    public boolean getBoundIsAllowed()
    {
        return boundIsAllowed;
    }

    public Number getMin()
    {
        return min;
    }

    private static final long serialVersionUID = 0xab54e7762fed6e5eL;
    private final Number min;
    private final boolean boundIsAllowed;
}
