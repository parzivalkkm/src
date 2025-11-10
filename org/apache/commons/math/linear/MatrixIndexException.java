// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatrixIndexException.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathRuntimeException;

public class MatrixIndexException extends MathRuntimeException
{

    public transient MatrixIndexException(String pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    private static final long serialVersionUID = 0xdef0487c50db446fL;
}
