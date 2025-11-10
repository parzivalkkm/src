// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotPositiveDefiniteMatrixException.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathException;

public class NotPositiveDefiniteMatrixException extends MathException
{

    public NotPositiveDefiniteMatrixException()
    {
        super("not positive definite matrix", new Object[0]);
    }

    private static final long serialVersionUID = 0x3937963203e19388L;
}
