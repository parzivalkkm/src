// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StableRandomGenerator.java

package org.apache.commons.math3.random;

import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            NormalizedRandomGenerator, RandomGenerator

public class StableRandomGenerator
    implements NormalizedRandomGenerator
{

    public StableRandomGenerator(RandomGenerator generator, double alpha, double beta)
        throws NullArgumentException, OutOfRangeException
    {
        if(generator == null)
            throw new NullArgumentException();
        if(alpha <= 0.0D || alpha > 2D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE_LEFT, Double.valueOf(alpha), Integer.valueOf(0), Integer.valueOf(2));
        if(beta < -1D || beta > 1.0D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE_SIMPLE, Double.valueOf(beta), Integer.valueOf(-1), Integer.valueOf(1));
        this.generator = generator;
        this.alpha = alpha;
        this.beta = beta;
        if(alpha < 2D && beta != 0.0D)
            zeta = beta * FastMath.tan((3.1415926535897931D * alpha) / 2D);
        else
            zeta = 0.0D;
    }

    public double nextNormalizedDouble()
    {
        double omega = -FastMath.log(generator.nextDouble());
        double phi = 3.1415926535897931D * (generator.nextDouble() - 0.5D);
        if(alpha == 2D)
            return FastMath.sqrt(2D * omega) * FastMath.sin(phi);
        double x;
        if(beta == 0.0D)
        {
            if(alpha == 1.0D)
                x = FastMath.tan(phi);
            else
                x = (FastMath.pow(omega * FastMath.cos((1.0D - alpha) * phi), 1.0D / alpha - 1.0D) * FastMath.sin(alpha * phi)) / FastMath.pow(FastMath.cos(phi), 1.0D / alpha);
        } else
        {
            double cosPhi = FastMath.cos(phi);
            if(FastMath.abs(alpha - 1.0D) > 1E-008D)
            {
                double alphaPhi = alpha * phi;
                double invAlphaPhi = phi - alphaPhi;
                x = (((FastMath.sin(alphaPhi) + zeta * FastMath.cos(alphaPhi)) / cosPhi) * (FastMath.cos(invAlphaPhi) + zeta * FastMath.sin(invAlphaPhi))) / FastMath.pow(omega * cosPhi, (1.0D - alpha) / alpha);
            } else
            {
                double betaPhi = 1.5707963267948966D + beta * phi;
                x = 0.63661977236758138D * (betaPhi * FastMath.tan(phi) - beta * FastMath.log((1.5707963267948966D * omega * cosPhi) / betaPhi));
                if(alpha != 1.0D)
                    x += beta * FastMath.tan((3.1415926535897931D * alpha) / 2D);
            }
        }
        return x;
    }

    private final RandomGenerator generator;
    private final double alpha;
    private final double beta;
    private final double zeta;
}
