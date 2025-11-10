// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FractionConversionException.java

package org.apache.commons.math3.fraction;

import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class FractionConversionException extends ConvergenceException
{

    public FractionConversionException(double value, int maxIterations)
    {
        super(LocalizedFormats.FAILED_FRACTION_CONVERSION, new Object[] {
            Double.valueOf(value), Integer.valueOf(maxIterations)
        });
    }

    public FractionConversionException(double value, long p, long q)
    {
        super(LocalizedFormats.FRACTION_CONVERSION_OVERFLOW, new Object[] {
            Double.valueOf(value), Long.valueOf(p), Long.valueOf(q)
        });
    }

    private static final long serialVersionUID = 0xbf4dea1a6778cbf9L;
}
