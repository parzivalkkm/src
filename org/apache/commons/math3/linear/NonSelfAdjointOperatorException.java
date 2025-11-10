// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonSelfAdjointOperatorException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonSelfAdjointOperatorException extends MathIllegalArgumentException
{

    public NonSelfAdjointOperatorException()
    {
        super(LocalizedFormats.NON_SELF_ADJOINT_OPERATOR, new Object[0]);
    }

    private static final long serialVersionUID = 0x18c597691ca5ce47L;
}
