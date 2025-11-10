// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberIsTooLargeException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class NumberIsTooLargeException extends MathIllegalNumberException
{

    public NumberIsTooLargeException(Number wrong, Number max, boolean boundIsAllowed)
    {
        this(((Localizable) (boundIsAllowed ? ((Localizable) (LocalizedFormats.NUMBER_TOO_LARGE)) : ((Localizable) (LocalizedFormats.NUMBER_TOO_LARGE_BOUND_EXCLUDED)))), wrong, max, boundIsAllowed);
    }

    public NumberIsTooLargeException(Localizable specific, Number wrong, Number max, boolean boundIsAllowed)
    {
        super(specific, wrong, new Object[] {
            max
        });
        this.max = max;
        this.boundIsAllowed = boundIsAllowed;
    }

    public boolean getBoundIsAllowed()
    {
        return boundIsAllowed;
    }

    public Number getMax()
    {
        return max;
    }

    private static final long serialVersionUID = 0x3c1742cdad69f2e7L;
    private final Number max;
    private final boolean boundIsAllowed;
}
