// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotARotationMatrixException.java

package org.apache.commons.math3.geometry.euclidean.threed;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.Localizable;

public class NotARotationMatrixException extends MathIllegalArgumentException
{

    public transient NotARotationMatrixException(Localizable specifier, Object parts[])
    {
        super(specifier, parts);
    }

    private static final long serialVersionUID = 0x4e5ecee803b2632aL;
}
