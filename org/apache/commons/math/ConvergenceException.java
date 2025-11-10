// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvergenceException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            MathException

public class ConvergenceException extends MathException
{

    public ConvergenceException()
    {
        super("Convergence failed", new Object[0]);
    }

    public transient ConvergenceException(String pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    public ConvergenceException(Throwable cause)
    {
        super(cause);
    }

    public transient ConvergenceException(Throwable cause, String pattern, Object arguments[])
    {
        super(cause, pattern, arguments);
    }

    private static final long serialVersionUID = 0x43c6663a9237f6e5L;
}
