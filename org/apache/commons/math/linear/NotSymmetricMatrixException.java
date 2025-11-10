// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotSymmetricMatrixException.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathException;

public class NotSymmetricMatrixException extends MathException
{

    public NotSymmetricMatrixException()
    {
        super("not symmetric matrix", new Object[0]);
    }

    private static final long serialVersionUID = 0x9ead83f744e7e20fL;
}
