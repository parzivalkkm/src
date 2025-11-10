// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatrixVisitorException.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathRuntimeException;

public class MatrixVisitorException extends MathRuntimeException
{

    public MatrixVisitorException(String pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    private static final long serialVersionUID = 0x34ef3bafa91c4458L;
}
