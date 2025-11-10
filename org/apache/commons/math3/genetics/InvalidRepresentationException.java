// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidRepresentationException.java

package org.apache.commons.math3.genetics;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.Localizable;

public class InvalidRepresentationException extends MathIllegalArgumentException
{

    public transient InvalidRepresentationException(Localizable pattern, Object args[])
    {
        super(pattern, args);
    }

    private static final long serialVersionUID = 1L;
}
