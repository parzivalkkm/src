// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IllConditionedOperatorException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class IllConditionedOperatorException extends MathIllegalArgumentException
{

    public IllConditionedOperatorException(double cond)
    {
        super(LocalizedFormats.ILL_CONDITIONED_OPERATOR, new Object[] {
            Double.valueOf(cond)
        });
    }

    private static final long serialVersionUID = 0x92990535b39d8ce9L;
}
