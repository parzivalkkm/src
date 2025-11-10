// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastSineTransformer.java

package org.apache.commons.math3.transform;

import java.io.Serializable;
import org.apache.commons.math3.analysis.FunctionUtils;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.complex.Complex;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.ArithmeticUtils;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.transform:
//            FastFourierTransformer, RealTransformer, DstNormalization, TransformUtils, 
//            TransformType, DftNormalization

public class FastSineTransformer
    implements RealTransformer, Serializable
{

    public FastSineTransformer(DstNormalization normalization)
    {
        this.normalization = normalization;
    }

    public double[] transform(double f[], TransformType type)
    {
        if(normalization == DstNormalization.ORTHOGONAL_DST_I)
        {
            double s = FastMath.sqrt(2D / (double)f.length);
            return TransformUtils.scaleArray(fst(f), s);
        }
        if(type == TransformType.FORWARD)
        {
            return fst(f);
        } else
        {
            double s = 2D / (double)f.length;
            return TransformUtils.scaleArray(fst(f), s);
        }
    }

    public double[] transform(UnivariateFunction f, double min, double max, int n, TransformType type)
    {
        double data[] = FunctionUtils.sample(f, min, max, n);
        data[0] = 0.0D;
        return transform(data, type);
    }

    protected double[] fst(double f[])
        throws MathIllegalArgumentException
    {
        double transformed[] = new double[f.length];
        if(!ArithmeticUtils.isPowerOfTwo(f.length))
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_POWER_OF_TWO_CONSIDER_PADDING, new Object[] {
                Integer.valueOf(f.length)
            });
        if(f[0] != 0.0D)
            throw new MathIllegalArgumentException(LocalizedFormats.FIRST_ELEMENT_NOT_ZERO, new Object[] {
                Double.valueOf(f[0])
            });
        int n = f.length;
        if(n == 1)
        {
            transformed[0] = 0.0D;
            return transformed;
        }
        double x[] = new double[n];
        x[0] = 0.0D;
        x[n >> 1] = 2D * f[n >> 1];
        for(int i = 1; i < n >> 1; i++)
        {
            double a = FastMath.sin(((double)i * 3.1415926535897931D) / (double)n) * (f[i] + f[n - i]);
            double b = 0.5D * (f[i] - f[n - i]);
            x[i] = a + b;
            x[n - i] = a - b;
        }

        FastFourierTransformer transformer = new FastFourierTransformer(DftNormalization.STANDARD);
        Complex y[] = transformer.transform(x, TransformType.FORWARD);
        transformed[0] = 0.0D;
        transformed[1] = 0.5D * y[0].getReal();
        for(int i = 1; i < n >> 1; i++)
        {
            transformed[2 * i] = -y[i].getImaginary();
            transformed[2 * i + 1] = y[i].getReal() + transformed[2 * i - 1];
        }

        return transformed;
    }

    static final long serialVersionUID = 0x1330293L;
    private final DstNormalization normalization;
}
