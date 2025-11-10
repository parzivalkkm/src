// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathIllegalNumberException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class MathIllegalNumberException extends MathIllegalArgumentException
{

    protected transient MathIllegalNumberException(Localizable pattern, Number wrong, Object arguments[])
    {
        super(pattern, new Object[] {
            wrong, arguments
        });
        argument = wrong;
    }

    public Number getArgument()
    {
        return argument;
    }

    protected static final Integer INTEGER_ZERO = Integer.valueOf(0);
    private static final long serialVersionUID = 0x98a6a2d60c4452faL;
    private final Number argument;

}
