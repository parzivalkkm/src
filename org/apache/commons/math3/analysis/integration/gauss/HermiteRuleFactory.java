// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HermiteRuleFactory.java

package org.apache.commons.math3.analysis.integration.gauss;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.analysis.integration.gauss:
//            BaseRuleFactory

public class HermiteRuleFactory extends BaseRuleFactory
{

    public HermiteRuleFactory()
    {
    }

    protected Pair computeRule(int numberOfPoints)
        throws DimensionMismatchException
    {
        if(numberOfPoints == 1)
            return new Pair(new Double[] {
                Double.valueOf(0.0D)
            }, new Double[] {
                Double.valueOf(1.7724538509055161D)
            });
        int lastNumPoints = numberOfPoints - 1;
        Double previousPoints[] = (Double[])getRuleInternal(lastNumPoints).getFirst();
        Double points[] = new Double[numberOfPoints];
        Double weights[] = new Double[numberOfPoints];
        double sqrtTwoTimesLastNumPoints = FastMath.sqrt(2 * lastNumPoints);
        double sqrtTwoTimesNumPoints = FastMath.sqrt(2 * numberOfPoints);
        int iMax = numberOfPoints / 2;
        for(int i = 0; i < iMax; i++)
        {
            double a = i != 0 ? previousPoints[i - 1].doubleValue() : -sqrtTwoTimesLastNumPoints;
            double b = iMax != 1 ? previousPoints[i].doubleValue() : -0.5D;
            double hma = 0.75112554446494251D;
            double ha = 1.0622519320271968D * a;
            double hmb = 0.75112554446494251D;
            double hb = 1.0622519320271968D * b;
            for(int j = 1; j < numberOfPoints; j++)
            {
                double jp1 = j + 1;
                double s = FastMath.sqrt(2D / jp1);
                double sm = FastMath.sqrt((double)j / jp1);
                double hpa = s * a * ha - sm * hma;
                double hpb = s * b * hb - sm * hmb;
                hma = ha;
                ha = hpa;
                hmb = hb;
                hb = hpb;
            }

            double c = 0.5D * (a + b);
            double hmc = 0.75112554446494251D;
            double hc = 1.0622519320271968D * c;
            boolean done = false;
            do
            {
                if(done)
                    break;
                done = b - a <= Math.ulp(c);
                hmc = 0.75112554446494251D;
                hc = 1.0622519320271968D * c;
                for(int j = 1; j < numberOfPoints; j++)
                {
                    double jp1 = j + 1;
                    double s = FastMath.sqrt(2D / jp1);
                    double sm = FastMath.sqrt((double)j / jp1);
                    double hpc = s * c * hc - sm * hmc;
                    hmc = hc;
                    hc = hpc;
                }

                if(!done)
                {
                    if(ha * hc < 0.0D)
                    {
                        b = c;
                        hmb = hmc;
                        hb = hc;
                    } else
                    {
                        a = c;
                        hma = hmc;
                        ha = hc;
                    }
                    c = 0.5D * (a + b);
                }
            } while(true);
            double d = sqrtTwoTimesNumPoints * hmc;
            double w = 2D / (d * d);
            points[i] = Double.valueOf(c);
            weights[i] = Double.valueOf(w);
            int idx = lastNumPoints - i;
            points[idx] = Double.valueOf(-c);
            weights[idx] = Double.valueOf(w);
        }

        if(numberOfPoints % 2 != 0)
        {
            double hm = 0.75112554446494251D;
            for(int j = 1; j < numberOfPoints; j += 2)
            {
                double jp1 = j + 1;
                hm = -FastMath.sqrt((double)j / jp1) * hm;
            }

            double d = sqrtTwoTimesNumPoints * hm;
            double w = 2D / (d * d);
            points[iMax] = Double.valueOf(0.0D);
            weights[iMax] = Double.valueOf(w);
        }
        return new Pair(points, weights);
    }

    private static final double SQRT_PI = 1.7724538509055161D;
    private static final double H0 = 0.75112554446494251D;
    private static final double H1 = 1.0622519320271968D;
}
