// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastCosineTransformer.java

package org.apache.commons.math.transform;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.complex.Complex;

// Referenced classes of package org.apache.commons.math.transform:
//            FastFourierTransformer, RealTransformer

public class FastCosineTransformer
    implements RealTransformer
{

    public FastCosineTransformer()
    {
    }

    public double[] transform(double f[])
        throws IllegalArgumentException
    {
        return fct(f);
    }

    public double[] transform(UnivariateRealFunction f, double min, double max, int n)
        throws FunctionEvaluationException, IllegalArgumentException
    {
        double data[] = FastFourierTransformer.sample(f, min, max, n);
        return fct(data);
    }

    public double[] transform2(double f[])
        throws IllegalArgumentException
    {
        double scaling_coefficient = Math.sqrt(2D / (double)(f.length - 1));
        return FastFourierTransformer.scaleArray(fct(f), scaling_coefficient);
    }

    public double[] transform2(UnivariateRealFunction f, double min, double max, int n)
        throws FunctionEvaluationException, IllegalArgumentException
    {
        double data[] = FastFourierTransformer.sample(f, min, max, n);
        double scaling_coefficient = Math.sqrt(2D / (double)(n - 1));
        return FastFourierTransformer.scaleArray(fct(data), scaling_coefficient);
    }

    public double[] inversetransform(double f[])
        throws IllegalArgumentException
    {
        double scaling_coefficient = 2D / (double)(f.length - 1);
        return FastFourierTransformer.scaleArray(fct(f), scaling_coefficient);
    }

    public double[] inversetransform(UnivariateRealFunction f, double min, double max, int n)
        throws FunctionEvaluationException, IllegalArgumentException
    {
        double data[] = FastFourierTransformer.sample(f, min, max, n);
        double scaling_coefficient = 2D / (double)(n - 1);
        return FastFourierTransformer.scaleArray(fct(data), scaling_coefficient);
    }

    public double[] inversetransform2(double f[])
        throws IllegalArgumentException
    {
        return transform2(f);
    }

    public double[] inversetransform2(UnivariateRealFunction f, double min, double max, int n)
        throws FunctionEvaluationException, IllegalArgumentException
    {
        return transform2(f, min, max, n);
    }

    protected double[] fct(double f[])
        throws IllegalArgumentException
    {
        double transformed[] = new double[f.length];
        int n = f.length - 1;
        if(!FastFourierTransformer.isPowerOf2(n))
            throw MathRuntimeException.createIllegalArgumentException("{0} is not a power of 2 plus one", new Object[] {
                Integer.valueOf(f.length)
            });
        if(n == 1)
        {
            transformed[0] = 0.5D * (f[0] + f[1]);
            transformed[1] = 0.5D * (f[0] - f[1]);
            return transformed;
        }
        double x[] = new double[n];
        x[0] = 0.5D * (f[0] + f[n]);
        x[n >> 1] = f[n >> 1];
        double t1 = 0.5D * (f[0] - f[n]);
        for(int i = 1; i < n >> 1; i++)
        {
            double a = 0.5D * (f[i] + f[n - i]);
            double b = Math.sin(((double)i * 3.1415926535897931D) / (double)n) * (f[i] - f[n - i]);
            double c = Math.cos(((double)i * 3.1415926535897931D) / (double)n) * (f[i] - f[n - i]);
            x[i] = a - b;
            x[n - i] = a + b;
            t1 += c;
        }

        FastFourierTransformer transformer = new FastFourierTransformer();
        Complex y[] = transformer.transform(x);
        transformed[0] = y[0].getReal();
        transformed[1] = t1;
        for(int i = 1; i < n >> 1; i++)
        {
            transformed[2 * i] = y[i].getReal();
            transformed[2 * i + 1] = transformed[2 * i - 1] - y[i].getImaginary();
        }

        transformed[n] = y[n >> 1].getReal();
        return transformed;
    }
}
