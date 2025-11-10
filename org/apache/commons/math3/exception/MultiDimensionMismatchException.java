// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiDimensionMismatchException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class MultiDimensionMismatchException extends MathIllegalArgumentException
{

    public MultiDimensionMismatchException(Integer wrong[], Integer expected[])
    {
        this(((Localizable) (LocalizedFormats.DIMENSIONS_MISMATCH)), wrong, expected);
    }

    public MultiDimensionMismatchException(Localizable specific, Integer wrong[], Integer expected[])
    {
        super(specific, new Object[] {
            wrong, expected
        });
        this.wrong = (Integer[])wrong.clone();
        this.expected = (Integer[])expected.clone();
    }

    public Integer[] getWrongDimensions()
    {
        return (Integer[])wrong.clone();
    }

    public Integer[] getExpectedDimensions()
    {
        return (Integer[])expected.clone();
    }

    public int getWrongDimension(int index)
    {
        return wrong[index].intValue();
    }

    public int getExpectedDimension(int index)
    {
        return expected[index].intValue();
    }

    private static final long serialVersionUID = 0x8b36813c9c3efe81L;
    private final Integer wrong[];
    private final Integer expected[];
}
