// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FunctionEvaluationException.java

package org.apache.commons.math;

import org.apache.commons.math.linear.ArrayRealVector;

// Referenced classes of package org.apache.commons.math:
//            MathException

public class FunctionEvaluationException extends MathException
{

    public FunctionEvaluationException(double argument)
    {
        super("evaluation failed for argument = {0}", new Object[] {
            Double.valueOf(argument)
        });
        this.argument = (new double[] {
            argument
        });
    }

    public FunctionEvaluationException(double argument[])
    {
        super("evaluation failed for argument = {0}", new Object[] {
            new ArrayRealVector(argument)
        });
        this.argument = (double[])argument.clone();
    }

    public transient FunctionEvaluationException(double argument, String pattern, Object arguments[])
    {
        super(pattern, arguments);
        this.argument = (new double[] {
            argument
        });
    }

    public transient FunctionEvaluationException(double argument[], String pattern, Object arguments[])
    {
        super(pattern, arguments);
        this.argument = (double[])argument.clone();
    }

    public FunctionEvaluationException(Throwable cause, double argument)
    {
        super(cause);
        this.argument = (new double[] {
            argument
        });
    }

    public FunctionEvaluationException(Throwable cause, double argument[])
    {
        super(cause);
        this.argument = (double[])argument.clone();
    }

    public transient FunctionEvaluationException(Throwable cause, double argument, String pattern, Object arguments[])
    {
        super(cause, pattern, arguments);
        this.argument = (new double[] {
            argument
        });
    }

    public transient FunctionEvaluationException(Throwable cause, double argument[], String pattern, Object arguments[])
    {
        super(cause, pattern, arguments);
        this.argument = (double[])argument.clone();
    }

    public double[] getArgument()
    {
        return (double[])argument.clone();
    }

    private static final long serialVersionUID = 0xc4417eac937e56a3L;
    private static final String FAILED_EVALUATION_MESSAGE = "evaluation failed for argument = {0}";
    private double argument[];
}
