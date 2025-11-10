// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneWayAnovaImpl.java

package org.apache.commons.math.stat.inference;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.distribution.FDistribution;
import org.apache.commons.math.distribution.FDistributionImpl;
import org.apache.commons.math.stat.descriptive.summary.Sum;
import org.apache.commons.math.stat.descriptive.summary.SumOfSquares;

// Referenced classes of package org.apache.commons.math.stat.inference:
//            OneWayAnova

public class OneWayAnovaImpl
    implements OneWayAnova
{
    private static class AnovaStats
    {

        private int dfbg;
        private int dfwg;
        private double F;




        private AnovaStats(int dfbg, int dfwg, double F)
        {
            this.dfbg = dfbg;
            this.dfwg = dfwg;
            this.F = F;
        }

        AnovaStats(int x0, int x1, double x2, _cls1 x3)
        {
            this(x0, x1, x2);
        }
    }


    public OneWayAnovaImpl()
    {
    }

    public double anovaFValue(Collection categoryData)
        throws IllegalArgumentException, MathException
    {
        AnovaStats a = anovaStats(categoryData);
        return a.F;
    }

    public double anovaPValue(Collection categoryData)
        throws IllegalArgumentException, MathException
    {
        AnovaStats a = anovaStats(categoryData);
        FDistribution fdist = new FDistributionImpl(a.dfbg, a.dfwg);
        return 1.0D - fdist.cumulativeProbability(a.F);
    }

    public boolean anovaTest(Collection categoryData, double alpha)
        throws IllegalArgumentException, MathException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw MathRuntimeException.createIllegalArgumentException("out of bounds significance level {0}, must be between {1} and {2}", new Object[] {
                Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D)
            });
        else
            return anovaPValue(categoryData) < alpha;
    }

    private AnovaStats anovaStats(Collection categoryData)
        throws IllegalArgumentException, MathException
    {
        if(categoryData.size() < 2)
            throw MathRuntimeException.createIllegalArgumentException("two or more categories required, got {0}", new Object[] {
                Integer.valueOf(categoryData.size())
            });
        for(Iterator i$ = categoryData.iterator(); i$.hasNext();)
        {
            double array[] = (double[])i$.next();
            if(array.length <= 1)
                throw MathRuntimeException.createIllegalArgumentException("two or more values required in each category, one has {0}", new Object[] {
                    Integer.valueOf(array.length)
                });
        }

        int dfwg = 0;
        double sswg = 0.0D;
        Sum totsum = new Sum();
        SumOfSquares totsumsq = new SumOfSquares();
        int totnum = 0;
        for(Iterator i$ = categoryData.iterator(); i$.hasNext();)
        {
            double data[] = (double[])i$.next();
            Sum sum = new Sum();
            SumOfSquares sumsq = new SumOfSquares();
            int num = 0;
            for(int i = 0; i < data.length; i++)
            {
                double val = data[i];
                num++;
                sum.increment(val);
                sumsq.increment(val);
                totnum++;
                totsum.increment(val);
                totsumsq.increment(val);
            }

            dfwg += num - 1;
            double ss = sumsq.getResult() - (sum.getResult() * sum.getResult()) / (double)num;
            sswg += ss;
        }

        double sst = totsumsq.getResult() - (totsum.getResult() * totsum.getResult()) / (double)totnum;
        double ssbg = sst - sswg;
        int dfbg = categoryData.size() - 1;
        double msbg = ssbg / (double)dfbg;
        double mswg = sswg / (double)dfwg;
        double F = msbg / mswg;
        return new AnovaStats(dfbg, dfwg, F);
    }
}
