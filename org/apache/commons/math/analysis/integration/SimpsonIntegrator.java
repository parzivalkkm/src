// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpsonIntegrator.java

package org.apache.commons.math.analysis.integration;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.integration:
//            UnivariateRealIntegratorImpl, TrapezoidIntegrator

public class SimpsonIntegrator extends UnivariateRealIntegratorImpl
{

    /**
     * @deprecated Method SimpsonIntegrator is deprecated
     */

    public SimpsonIntegrator(UnivariateRealFunction f)
    {
        super(f, 64);
    }

    public SimpsonIntegrator()
    {
        super(64);
    }

    /**
     * @deprecated Method integrate is deprecated
     */

    public double integrate(double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException, IllegalArgumentException
    {
        return integrate(f, min, max);
    }

    public double integrate(UnivariateRealFunction f, double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException, IllegalArgumentException
    {
        clearResult();
        verifyInterval(min, max);
        verifyIterationCount();
        TrapezoidIntegrator qtrap = new TrapezoidIntegrator();
        if(minimalIterationCount == 1)
        {
            double s = (4D * qtrap.stage(f, min, max, 1) - qtrap.stage(f, min, max, 0)) / 3D;
            setResult(s, 1);
            return result;
        }
        double olds = 0.0D;
        double oldt = qtrap.stage(f, min, max, 0);
        for(int i = 1; i <= maximalIterationCount; i++)
        {
            double t = qtrap.stage(f, min, max, i);
            double s = (4D * t - oldt) / 3D;
            if(i >= minimalIterationCount)
            {
                double delta = Math.abs(s - olds);
                double rLimit = relativeAccuracy * (Math.abs(olds) + Math.abs(s)) * 0.5D;
                if(delta <= rLimit || delta <= absoluteAccuracy)
                {
                    setResult(s, i);
                    return result;
                }
            }
            olds = s;
            oldt = t;
        }

        throw new MaxIterationsExceededException(maximalIterationCount);
    }

    protected void verifyIterationCount()
        throws IllegalArgumentException
    {
        super.verifyIterationCount();
        if(maximalIterationCount > 64)
            throw MathRuntimeException.createIllegalArgumentException("invalid iteration limits: min={0}, max={1}", new Object[] {
                Integer.valueOf(0), Integer.valueOf(64)
            });
        else
            return;
    }
}
