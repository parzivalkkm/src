// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotANumberException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class NotANumberException extends MathIllegalNumberException
{

    public NotANumberException()
    {
        super(LocalizedFormats.NAN_NOT_ALLOWED, Double.valueOf((0.0D / 0.0D)), new Object[0]);
    }

    private static final long serialVersionUID = 0x133054aL;
}
