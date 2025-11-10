// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoDataException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class NoDataException extends MathIllegalArgumentException
{

    public NoDataException()
    {
        this(((Localizable) (LocalizedFormats.NO_DATA)));
    }

    public NoDataException(Localizable specific)
    {
        super(specific, new Object[0]);
    }

    private static final long serialVersionUID = 0xcda20c9f44e68f35L;
}
