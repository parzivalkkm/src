// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularMatrixException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class SingularMatrixException extends MathIllegalArgumentException
{

    public SingularMatrixException()
    {
        super(LocalizedFormats.SINGULAR_MATRIX, new Object[0]);
    }

    private static final long serialVersionUID = 0xc59f750929239392L;
}
