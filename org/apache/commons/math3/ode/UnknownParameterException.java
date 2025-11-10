// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownParameterException.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class UnknownParameterException extends MathIllegalArgumentException
{

    public UnknownParameterException(String name)
    {
        super(LocalizedFormats.UNKNOWN_PARAMETER, new Object[0]);
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    private static final long serialVersionUID = 0x1330546L;
    private final String name;
}
