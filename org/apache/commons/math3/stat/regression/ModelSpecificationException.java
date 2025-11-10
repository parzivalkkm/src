// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelSpecificationException.java

package org.apache.commons.math3.stat.regression;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.Localizable;

public class ModelSpecificationException extends MathIllegalArgumentException
{

    public transient ModelSpecificationException(Localizable pattern, Object args[])
    {
        super(pattern, args);
    }

    private static final long serialVersionUID = 0x3a608a9c5a1ca46eL;
}
