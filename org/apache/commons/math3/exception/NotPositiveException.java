// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotPositiveException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;

// Referenced classes of package org.apache.commons.math3.exception:
//            NumberIsTooSmallException

public class NotPositiveException extends NumberIsTooSmallException
{

    public NotPositiveException(Number value)
    {
        super(value, INTEGER_ZERO, true);
    }

    public NotPositiveException(Localizable specific, Number value)
    {
        super(specific, value, INTEGER_ZERO, true);
    }

    private static final long serialVersionUID = 0xe0c46a6e3bf24159L;
}
