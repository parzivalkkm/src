// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathInternalError.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalStateException

public class MathInternalError extends MathIllegalStateException
{

    public MathInternalError()
    {
        getContext().addMessage(LocalizedFormats.INTERNAL_ERROR, new Object[] {
            "https://issues.apache.org/jira/browse/MATH"
        });
    }

    public MathInternalError(Throwable cause)
    {
        super(cause, LocalizedFormats.INTERNAL_ERROR, new Object[] {
            "https://issues.apache.org/jira/browse/MATH"
        });
    }

    public transient MathInternalError(Localizable pattern, Object args[])
    {
        super(pattern, args);
    }

    private static final long serialVersionUID = 0xa8e469042e7c74c2L;
    private static final String REPORT_URL = "https://issues.apache.org/jira/browse/MATH";
}
