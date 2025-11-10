// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TooManyIterationsException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MaxCountExceededException

public class TooManyIterationsException extends MaxCountExceededException
{

    public TooManyIterationsException(Number max)
    {
        super(max);
        getContext().addMessage(LocalizedFormats.ITERATIONS, new Object[0]);
    }

    private static final long serialVersionUID = 0x133067bL;
}
