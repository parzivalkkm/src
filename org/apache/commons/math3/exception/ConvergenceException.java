// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvergenceException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalStateException

public class ConvergenceException extends MathIllegalStateException
{

    public ConvergenceException()
    {
        this(((Localizable) (LocalizedFormats.CONVERGENCE_FAILED)), new Object[0]);
    }

    public transient ConvergenceException(Localizable pattern, Object args[])
    {
        getContext().addMessage(pattern, args);
    }

    private static final long serialVersionUID = 0x3c1742cdad69f2e7L;
}
