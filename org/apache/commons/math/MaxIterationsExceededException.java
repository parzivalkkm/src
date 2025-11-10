// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxIterationsExceededException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            ConvergenceException

public class MaxIterationsExceededException extends ConvergenceException
{

    public MaxIterationsExceededException(int maxIterations)
    {
        super("Maximal number of iterations ({0}) exceeded", new Object[] {
            Integer.valueOf(maxIterations)
        });
        this.maxIterations = maxIterations;
    }

    public transient MaxIterationsExceededException(int maxIterations, String pattern, Object arguments[])
    {
        super(pattern, arguments);
        this.maxIterations = maxIterations;
    }

    public int getMaxIterations()
    {
        return maxIterations;
    }

    private static final long serialVersionUID = 0x93756bc79e4bad1aL;
    private final int maxIterations;
}
