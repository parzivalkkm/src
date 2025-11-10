// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotARotationMatrixException.java

package org.apache.commons.math.geometry;

import org.apache.commons.math.MathException;

public class NotARotationMatrixException extends MathException
{

    public transient NotARotationMatrixException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    private static final long serialVersionUID = 0x4e5ecee803b2632aL;
}
