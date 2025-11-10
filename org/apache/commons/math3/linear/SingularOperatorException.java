// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularOperatorException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class SingularOperatorException extends MathIllegalArgumentException
{

    public SingularOperatorException()
    {
        super(LocalizedFormats.SINGULAR_OPERATOR, new Object[0]);
    }

    private static final long serialVersionUID = 0xf964bb11127f8417L;
}
