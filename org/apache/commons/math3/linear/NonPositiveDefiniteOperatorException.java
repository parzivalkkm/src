// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonPositiveDefiniteOperatorException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonPositiveDefiniteOperatorException extends MathIllegalArgumentException
{

    public NonPositiveDefiniteOperatorException()
    {
        super(LocalizedFormats.NON_POSITIVE_DEFINITE_OPERATOR, new Object[0]);
    }

    private static final long serialVersionUID = 0xcb9f6026cb18ed7L;
}
