// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SaddlePointExpansion.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

final class SaddlePointExpansion
{

    private SaddlePointExpansion()
    {
    }

    static double getStirlingError(double z)
    {
        double ret;
        if(z < 15D)
        {
            double z2 = 2D * z;
            if(FastMath.floor(z2) == z2)
                ret = EXACT_STIRLING_ERRORS[(int)z2];
            else
                ret = ((Gamma.logGamma(z + 1.0D) - (z + 0.5D) * FastMath.log(z)) + z) - HALF_LOG_2_PI;
        } else
        {
            double z2 = z * z;
            ret = (0.083333333333333329D - (0.0027777777777777779D - (0.00079365079365079365D - (0.00059523809523809529D - 0.00084175084175084171D / z2) / z2) / z2) / z2) / z;
        }
        return ret;
    }

    static double getDeviancePart(double x, double mu)
    {
        double ret;
        if(FastMath.abs(x - mu) < 0.10000000000000001D * (x + mu))
        {
            double d = x - mu;
            double v = d / (x + mu);
            double s1 = v * d;
            double s = (0.0D / 0.0D);
            double ej = 2D * x * v;
            v *= v;
            for(int j = 1; s1 != s; j++)
            {
                s = s1;
                ej *= v;
                s1 = s + ej / (double)(j * 2 + 1);
            }

            ret = s1;
        } else
        {
            ret = (x * FastMath.log(x / mu) + mu) - x;
        }
        return ret;
    }

    static double logBinomialProbability(int x, int n, double p, double q)
    {
        double ret;
        if(x == 0)
        {
            if(p < 0.10000000000000001D)
                ret = -getDeviancePart(n, (double)n * q) - (double)n * p;
            else
                ret = (double)n * FastMath.log(q);
        } else
        if(x == n)
        {
            if(q < 0.10000000000000001D)
                ret = -getDeviancePart(n, (double)n * p) - (double)n * q;
            else
                ret = (double)n * FastMath.log(p);
        } else
        {
            ret = getStirlingError(n) - getStirlingError(x) - getStirlingError(n - x) - getDeviancePart(x, (double)n * p) - getDeviancePart(n - x, (double)n * q);
            double f = (6.2831853071795862D * (double)x * (double)(n - x)) / (double)n;
            ret = -0.5D * FastMath.log(f) + ret;
        }
        return ret;
    }

    private static final double HALF_LOG_2_PI = 0.5D * FastMath.log(6.2831853071795862D);
    private static final double EXACT_STIRLING_ERRORS[] = {
        0.0D, 0.15342640972002736D, 0.081061466795327261D, 0.054814121051917651D, 0.041340695955409297D, 0.033162873519936291D, 0.027677925684998338D, 0.023746163656297496D, 0.020790672103765093D, 0.018488450532673187D, 
        0.016644691189821193D, 0.015134973221917378D, 0.013876128823070748D, 0.012810465242920227D, 0.01189670994589177D, 0.011104559758206917D, 0.010411265261972096D, 0.0097994161261588039D, 0.0092554621827127329D, 0.0087687001341393862D, 
        0.0083305634333628708D, 0.0079341145643140199D, 0.0075736754879518406D, 0.007244554301320383D, 0.0069428401072095299D, 0.0066652470327076821D, 0.0064089941880042071D, 0.0061717122630394576D, 0.0059513701127588475D, 0.0057462165130101155D, 
        0.0055547335519628011D
    };

}
