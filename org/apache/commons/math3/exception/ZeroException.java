// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZeroException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class ZeroException extends MathIllegalNumberException
{

    public ZeroException()
    {
        this(((Localizable) (LocalizedFormats.ZERO_NOT_ALLOWED)), new Object[0]);
    }

    public transient ZeroException(Localizable specific, Object arguments[])
    {
        super(specific, INTEGER_ZERO, arguments);
    }

    private static final long serialVersionUID = 0xe4c992b4ef55b5f1L;
}
