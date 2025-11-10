// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RombergIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator, TrapezoidIntegrator

public class RombergIntegrator extends BaseAbstractUnivariateIntegrator
{

    public RombergIntegrator(double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 32)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(32), false);
        else
            return;
    }

    public RombergIntegrator(int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 32)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(32), false);
        else
            return;
    }

    public RombergIntegrator()
    {
        super(3, 32);
    }

    protected double doIntegrate()
        throws TooManyEvaluationsException, MaxCountExceededException
    {
        int m = iterations.getMaximalCount() + 1;
        double previousRow[] = new double[m];
        double currentRow[] = new double[m];
        TrapezoidIntegrator qtrap = new TrapezoidIntegrator();
        currentRow[0] = qtrap.stage(this, 0);
        iterations.incrementCount();
        double olds = currentRow[0];
        do
        {
            int i = iterations.getCount();
            double tmpRow[] = previousRow;
            previousRow = currentRow;
            currentRow = tmpRow;
            currentRow[0] = qtrap.stage(this, i);
            iterations.incrementCount();
            for(int j = 1; j <= i; j++)
            {
                double r = (1L << 2 * j) - 1L;
                double tIJm1 = currentRow[j - 1];
                currentRow[j] = tIJm1 + (tIJm1 - previousRow[j - 1]) / r;
            }

            double s = currentRow[i];
            if(i >= getMinimalIterationCount())
            {
                double delta = FastMath.abs(s - olds);
                double rLimit = getRelativeAccuracy() * (FastMath.abs(olds) + FastMath.abs(s)) * 0.5D;
                if(delta <= rLimit || delta <= getAbsoluteAccuracy())
                    return s;
            }
            olds = s;
        } while(true);
    }

    public static final int ROMBERG_MAX_ITERATIONS_COUNT = 32;
}
