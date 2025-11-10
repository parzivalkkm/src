// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TooManyEvaluationsException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MaxCountExceededException

public class TooManyEvaluationsException extends MaxCountExceededException
{

    public TooManyEvaluationsException(Number max)
    {
        super(max);
        getContext().addMessage(LocalizedFormats.EVALUATIONS, new Object[0]);
    }

    private static final long serialVersionUID = 0x3c1742cdad69f2e7L;
}
