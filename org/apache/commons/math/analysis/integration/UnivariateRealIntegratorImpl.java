// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealIntegratorImpl.java

package org.apache.commons.math.analysis.integration;

import org.apache.commons.math.ConvergingAlgorithmImpl;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.integration:
//            UnivariateRealIntegrator

public abstract class UnivariateRealIntegratorImpl extends ConvergingAlgorithmImpl
    implements UnivariateRealIntegrator
{

    /**
     * @deprecated Method UnivariateRealIntegratorImpl is deprecated
     */

    protected UnivariateRealIntegratorImpl(UnivariateRealFunction f, int defaultMaximalIterationCount)
        throws IllegalArgumentException
    {
        super(defaultMaximalIterationCount, 1.0000000000000001E-015D);
        resultComputed = false;
        if(f == null)
        {
            throw MathRuntimeException.createIllegalArgumentException("function is null", new Object[0]);
        } else
        {
            this.f = f;
            setRelativeAccuracy(9.9999999999999995E-007D);
            defaultMinimalIterationCount = 3;
            minimalIterationCount = defaultMinimalIterationCount;
            verifyIterationCount();
            return;
        }
    }

    protected UnivariateRealIntegratorImpl(int defaultMaximalIterationCount)
        throws IllegalArgumentException
    {
        super(defaultMaximalIterationCount, 1.0000000000000001E-015D);
        resultComputed = false;
        setRelativeAccuracy(9.9999999999999995E-007D);
        defaultMinimalIterationCount = 3;
        minimalIterationCount = defaultMinimalIterationCount;
        verifyIterationCount();
    }

    public double getResult()
        throws IllegalStateException
    {
        if(resultComputed)
            return result;
        else
            throw MathRuntimeException.createIllegalStateException("no result available", new Object[0]);
    }

    protected final void setResult(double newResult, int iterationCount)
    {
        result = newResult;
        this.iterationCount = iterationCount;
        resultComputed = true;
    }

    protected final void clearResult()
    {
        iterationCount = 0;
        resultComputed = false;
    }

    public void setMinimalIterationCount(int count)
    {
        minimalIterationCount = count;
    }

    public int getMinimalIterationCount()
    {
        return minimalIterationCount;
    }

    public void resetMinimalIterationCount()
    {
        minimalIterationCount = defaultMinimalIterationCount;
    }

    protected void verifyInterval(double lower, double upper)
        throws IllegalArgumentException
    {
        if(lower >= upper)
            throw MathRuntimeException.createIllegalArgumentException("endpoints do not specify an interval: [{0}, {1}]", new Object[] {
                Double.valueOf(lower), Double.valueOf(upper)
            });
        else
            return;
    }

    protected void verifyIterationCount()
        throws IllegalArgumentException
    {
        if(minimalIterationCount <= 0 || maximalIterationCount <= minimalIterationCount)
            throw MathRuntimeException.createIllegalArgumentException("invalid iteration limits: min={0}, max={1}", new Object[] {
                Integer.valueOf(minimalIterationCount), Integer.valueOf(maximalIterationCount)
            });
        else
            return;
    }

    private static final long serialVersionUID = 0x56b83a2f0754e5fdL;
    protected int minimalIterationCount;
    protected int defaultMinimalIterationCount;
    protected boolean resultComputed;
    protected double result;
    /**
     * @deprecated Field f is deprecated
     */
    protected UnivariateRealFunction f;
}
