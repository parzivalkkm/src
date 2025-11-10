// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotStrictlyPositiveException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;

// Referenced classes of package org.apache.commons.math3.exception:
//            NumberIsTooSmallException

public class NotStrictlyPositiveException extends NumberIsTooSmallException
{

    public NotStrictlyPositiveException(Number value)
    {
        super(value, INTEGER_ZERO, false);
    }

    public NotStrictlyPositiveException(Localizable specific, Number value)
    {
        super(specific, value, INTEGER_ZERO, false);
    }

    private static final long serialVersionUID = 0x93688da0ca2f59b3L;
}
