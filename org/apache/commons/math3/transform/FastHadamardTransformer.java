// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastHadamardTransformer.java

package org.apache.commons.math3.transform;

import java.io.Serializable;
import org.apache.commons.math3.analysis.FunctionUtils;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.ArithmeticUtils;

// Referenced classes of package org.apache.commons.math3.transform:
//            RealTransformer, TransformType, TransformUtils

public class FastHadamardTransformer
    implements RealTransformer, Serializable
{

    public FastHadamardTransformer()
    {
    }

    public double[] transform(double f[], TransformType type)
    {
        if(type == TransformType.FORWARD)
            return fht(f);
        else
            return TransformUtils.scaleArray(fht(f), 1.0D / (double)f.length);
    }

    public double[] transform(UnivariateFunction f, double min, double max, int n, TransformType type)
    {
        return transform(FunctionUtils.sample(f, min, max, n), type);
    }

    public int[] transform(int f[])
    {
        return fht(f);
    }

    protected double[] fht(double x[])
        throws MathIllegalArgumentException
    {
        int n = x.length;
        int halfN = n / 2;
        if(!ArithmeticUtils.isPowerOfTwo(n))
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_POWER_OF_TWO, new Object[] {
                Integer.valueOf(n)
            });
        double yPrevious[] = new double[n];
        double yCurrent[] = (double[])x.clone();
        for(int j = 1; j < n; j <<= 1)
        {
            double yTmp[] = yCurrent;
            yCurrent = yPrevious;
            yPrevious = yTmp;
            for(int i = 0; i < halfN; i++)
            {
                int twoI = 2 * i;
                yCurrent[i] = yPrevious[twoI] + yPrevious[twoI + 1];
            }

            for(int i = halfN; i < n; i++)
            {
                int twoI = 2 * i;
                yCurrent[i] = yPrevious[twoI - n] - yPrevious[(twoI - n) + 1];
            }

        }

        return yCurrent;
    }

    protected int[] fht(int x[])
        throws MathIllegalArgumentException
    {
        int n = x.length;
        int halfN = n / 2;
        if(!ArithmeticUtils.isPowerOfTwo(n))
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_POWER_OF_TWO, new Object[] {
                Integer.valueOf(n)
            });
        int yPrevious[] = new int[n];
        int yCurrent[] = (int[])x.clone();
        for(int j = 1; j < n; j <<= 1)
        {
            int yTmp[] = yCurrent;
            yCurrent = yPrevious;
            yPrevious = yTmp;
            for(int i = 0; i < halfN; i++)
            {
                int twoI = 2 * i;
                yCurrent[i] = yPrevious[twoI] + yPrevious[twoI + 1];
            }

            for(int i = halfN; i < n; i++)
            {
                int twoI = 2 * i;
                yCurrent[i] = yPrevious[twoI - n] - yPrevious[(twoI - n) + 1];
            }

        }

        return yCurrent;
    }

    static final long serialVersionUID = 0x1330293L;
}
