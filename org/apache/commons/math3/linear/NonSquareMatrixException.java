// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonSquareMatrixException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonSquareMatrixException extends DimensionMismatchException
{

    public NonSquareMatrixException(int wrong, int expected)
    {
        super(LocalizedFormats.NON_SQUARE_MATRIX, wrong, expected);
    }

    private static final long serialVersionUID = 0xf6d6f66188e115f4L;
}
