// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidMatrixException.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathRuntimeException;

public class InvalidMatrixException extends MathRuntimeException
{

    public transient InvalidMatrixException(String pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    public InvalidMatrixException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xfc239f1686d35a7L;
}
