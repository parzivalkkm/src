// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendreRuleFactory.java

package org.apache.commons.math3.analysis.integration.gauss;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.analysis.integration.gauss:
//            BaseRuleFactory

public class LegendreRuleFactory extends BaseRuleFactory
{

    public LegendreRuleFactory()
    {
    }

    protected Pair computeRule(int numberOfPoints)
        throws DimensionMismatchException
    {
        if(numberOfPoints == 1)
            return new Pair(new Double[] {
                Double.valueOf(0.0D)
            }, new Double[] {
                Double.valueOf(2D)
            });
        Double previousPoints[] = (Double[])getRuleInternal(numberOfPoints - 1).getFirst();
        Double points[] = new Double[numberOfPoints];
        Double weights[] = new Double[numberOfPoints];
        int iMax = numberOfPoints / 2;
        for(int i = 0; i < iMax; i++)
        {
            double a = i != 0 ? previousPoints[i - 1].doubleValue() : -1D;
            double b = iMax != 1 ? previousPoints[i].doubleValue() : 1.0D;
            double pma = 1.0D;
            double pa = a;
            double pmb = 1.0D;
            double pb = b;
            for(int j = 1; j < numberOfPoints; j++)
            {
                int two_j_p_1 = 2 * j + 1;
                int j_p_1 = j + 1;
                double ppa = ((double)two_j_p_1 * a * pa - (double)j * pma) / (double)j_p_1;
                double ppb = ((double)two_j_p_1 * b * pb - (double)j * pmb) / (double)j_p_1;
                pma = pa;
                pa = ppa;
                pmb = pb;
                pb = ppb;
            }

            double c = 0.5D * (a + b);
            double pmc = 1.0D;
            double pc = c;
            boolean done = false;
            do
            {
                if(done)
                    break;
                done = b - a <= Math.ulp(c);
                pmc = 1.0D;
                pc = c;
                for(int j = 1; j < numberOfPoints; j++)
                {
                    double ppc = ((double)(2 * j + 1) * c * pc - (double)j * pmc) / (double)(j + 1);
                    pmc = pc;
                    pc = ppc;
                }

                if(!done)
                {
                    if(pa * pc <= 0.0D)
                    {
                        b = c;
                        pmb = pmc;
                        pb = pc;
                    } else
                    {
                        a = c;
                        pma = pmc;
                        pa = pc;
                    }
                    c = 0.5D * (a + b);
                }
            } while(true);
            double d = (double)numberOfPoints * (pmc - c * pc);
            double w = (2D * (1.0D - c * c)) / (d * d);
            points[i] = Double.valueOf(c);
            weights[i] = Double.valueOf(w);
            int idx = numberOfPoints - i - 1;
            points[idx] = Double.valueOf(-c);
            weights[idx] = Double.valueOf(w);
        }

        if(numberOfPoints % 2 != 0)
        {
            double pmc = 1.0D;
            for(int j = 1; j < numberOfPoints; j += 2)
                pmc = ((double)(-j) * pmc) / (double)(j + 1);

            double d = (double)numberOfPoints * pmc;
            double w = 2D / (d * d);
            points[iMax] = Double.valueOf(0.0D);
            weights[iMax] = Double.valueOf(w);
        }
        return new Pair(points, weights);
    }
}
