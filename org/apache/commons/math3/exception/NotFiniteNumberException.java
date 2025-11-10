// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotFiniteNumberException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class NotFiniteNumberException extends MathIllegalNumberException
{

    public transient NotFiniteNumberException(Number wrong, Object args[])
    {
        this(((Localizable) (LocalizedFormats.NOT_FINITE_NUMBER)), wrong, args);
    }

    public transient NotFiniteNumberException(Localizable specific, Number wrong, Object args[])
    {
        super(specific, wrong, args);
    }

    private static final long serialVersionUID = 0xab54e7762fed6e5eL;
}
