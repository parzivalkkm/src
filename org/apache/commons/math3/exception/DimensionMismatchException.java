// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DimensionMismatchException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class DimensionMismatchException extends MathIllegalNumberException
{

    public DimensionMismatchException(Localizable specific, int wrong, int expected)
    {
        super(specific, Integer.valueOf(wrong), new Object[] {
            Integer.valueOf(expected)
        });
        dimension = expected;
    }

    public DimensionMismatchException(int wrong, int expected)
    {
        this(((Localizable) (LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE)), wrong, expected);
    }

    public int getDimension()
    {
        return dimension;
    }

    private static final long serialVersionUID = 0x8b36813c9c3efe81L;
    private final int dimension;
}
