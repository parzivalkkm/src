// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsufficientDataException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class InsufficientDataException extends MathIllegalArgumentException
{

    public InsufficientDataException()
    {
        this(((Localizable) (LocalizedFormats.INSUFFICIENT_DATA)), new Object[0]);
    }

    public transient InsufficientDataException(Localizable pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    private static final long serialVersionUID = 0xdb82c352ec4a9381L;
}
