// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonPositiveDefiniteMatrixException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonPositiveDefiniteMatrixException extends NumberIsTooSmallException
{

    public NonPositiveDefiniteMatrixException(double wrong, int index, double threshold)
    {
        super(Double.valueOf(wrong), Double.valueOf(threshold), false);
        this.index = index;
        this.threshold = threshold;
        ExceptionContext context = getContext();
        context.addMessage(LocalizedFormats.NOT_POSITIVE_DEFINITE_MATRIX, new Object[0]);
        context.addMessage(LocalizedFormats.ARRAY_ELEMENT, new Object[] {
            Double.valueOf(wrong), Integer.valueOf(index)
        });
    }

    public int getRow()
    {
        return index;
    }

    public int getColumn()
    {
        return index;
    }

    public double getThreshold()
    {
        return threshold;
    }

    private static final long serialVersionUID = 0x16c82f168f228d4dL;
    private final int index;
    private final double threshold;
}
