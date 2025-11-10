// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxCountExceededException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalStateException

public class MaxCountExceededException extends MathIllegalStateException
{

    public MaxCountExceededException(Number max)
    {
        this(((Localizable) (LocalizedFormats.MAX_COUNT_EXCEEDED)), max, new Object[0]);
    }

    public transient MaxCountExceededException(Localizable specific, Number max, Object args[])
    {
        getContext().addMessage(specific, new Object[] {
            max, args
        });
        this.max = max;
    }

    public Number getMax()
    {
        return max;
    }

    private static final long serialVersionUID = 0x3c1742cdad69f2e7L;
    private final Number max;
}
