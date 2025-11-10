// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariatePeriodicInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            UnivariateInterpolator

public class UnivariatePeriodicInterpolator
    implements UnivariateInterpolator
{

    public UnivariatePeriodicInterpolator(UnivariateInterpolator interpolator, double period, int extend)
    {
        this.interpolator = interpolator;
        this.period = period;
        this.extend = extend;
    }

    public UnivariatePeriodicInterpolator(UnivariateInterpolator interpolator, double period)
    {
        this(interpolator, period, 5);
    }

    public UnivariateFunction interpolate(double xval[], double yval[])
        throws NumberIsTooSmallException, NonMonotonicSequenceException
    {
        if(xval.length < extend)
            throw new NumberIsTooSmallException(Integer.valueOf(xval.length), Integer.valueOf(extend), true);
        MathArrays.checkOrder(xval);
        final double offset = xval[0];
        int len = xval.length + extend * 2;
        double x[] = new double[len];
        double y[] = new double[len];
        for(int i = 0; i < xval.length; i++)
        {
            int index = i + extend;
            x[index] = MathUtils.reduce(xval[i], period, offset);
            y[index] = yval[i];
        }

        for(int i = 0; i < extend; i++)
        {
            int index = (xval.length - extend) + i;
            x[i] = MathUtils.reduce(xval[index], period, offset) - period;
            y[i] = yval[index];
            index = (len - extend) + i;
            x[index] = MathUtils.reduce(xval[i], period, offset) + period;
            y[index] = yval[i];
        }

        MathArrays.sortInPlace(x, new double[][] {
            y
        });
        final UnivariateFunction f = interpolator.interpolate(x, y);
        return new UnivariateFunction() {

            public double value(double x)
                throws MathIllegalArgumentException
            {
                return f.value(MathUtils.reduce(x, period, offset));
            }

            final UnivariateFunction val$f;
            final double val$offset;
            final UnivariatePeriodicInterpolator this$0;

            
            {
                this$0 = UnivariatePeriodicInterpolator.this;
                f = univariatefunction;
                offset = d;
                super();
            }
        }
;
    }

    public static final int DEFAULT_EXTEND = 5;
    private final UnivariateInterpolator interpolator;
    private final double period;
    private final int extend;

}
