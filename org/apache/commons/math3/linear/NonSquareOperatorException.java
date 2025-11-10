// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonSquareOperatorException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonSquareOperatorException extends DimensionMismatchException
{

    public NonSquareOperatorException(int wrong, int expected)
    {
        super(LocalizedFormats.NON_SQUARE_OPERATOR, wrong, expected);
    }

    private static final long serialVersionUID = 0xc679f99e33aadcdeL;
}
