// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxEvaluationsExceededException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            ConvergenceException

public class MaxEvaluationsExceededException extends ConvergenceException
{

    public MaxEvaluationsExceededException(int maxEvaluations)
    {
        super("Maximal number of evaluations ({0}) exceeded", new Object[] {
            Integer.valueOf(maxEvaluations)
        });
        this.maxEvaluations = maxEvaluations;
    }

    public transient MaxEvaluationsExceededException(int maxEvaluations, String pattern, Object arguments[])
    {
        super(pattern, arguments);
        this.maxEvaluations = maxEvaluations;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    private static final long serialVersionUID = 0xadd36afdb1c7f2a2L;
    private final int maxEvaluations;
}
