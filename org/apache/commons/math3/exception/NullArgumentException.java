// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullArgumentException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class NullArgumentException extends MathIllegalArgumentException
{

    public NullArgumentException()
    {
        this(((Localizable) (LocalizedFormats.NULL_NOT_ALLOWED)), new Object[0]);
    }

    public transient NullArgumentException(Localizable pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    private static final long serialVersionUID = 0xac633757fcbb3b02L;
}
