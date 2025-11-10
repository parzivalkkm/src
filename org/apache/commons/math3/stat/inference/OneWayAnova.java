// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneWayAnova.java

package org.apache.commons.math3.stat.inference;

import java.util.*;
import org.apache.commons.math3.distribution.FDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.SummaryStatistics;
import org.apache.commons.math3.util.MathUtils;

public class OneWayAnova
{
    private static class AnovaStats
    {

        private final int dfbg;
        private final int dfwg;
        private final double F;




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


    public OneWayAnova()
    {
    }

    public double anovaFValue(Collection categoryData)
        throws NullArgumentException, DimensionMismatchException
    {
        AnovaStats a = anovaStats(categoryData);
        return a.F;
    }

    public double anovaPValue(Collection categoryData)
        throws NullArgumentException, DimensionMismatchException, ConvergenceException, MaxCountExceededException
    {
        AnovaStats a = anovaStats(categoryData);
        FDistribution fdist = new FDistribution(null, a.dfbg, a.dfwg);
        return 1.0D - fdist.cumulativeProbability(a.F);
    }

    public double anovaPValue(Collection categoryData, boolean allowOneElementData)
        throws NullArgumentException, DimensionMismatchException, ConvergenceException, MaxCountExceededException
    {
        AnovaStats a = anovaStats(categoryData, allowOneElementData);
        FDistribution fdist = new FDistribution(null, a.dfbg, a.dfwg);
        return 1.0D - fdist.cumulativeProbability(a.F);
    }

    private AnovaStats anovaStats(Collection categoryData)
        throws NullArgumentException, DimensionMismatchException
    {
        MathUtils.checkNotNull(categoryData);
        Collection categoryDataSummaryStatistics = new ArrayList(categoryData.size());
        for(Iterator i$ = categoryData.iterator(); i$.hasNext();)
        {
            double data[] = (double[])i$.next();
            SummaryStatistics dataSummaryStatistics = new SummaryStatistics();
            categoryDataSummaryStatistics.add(dataSummaryStatistics);
            double arr$[] = data;
            int len$ = arr$.length;
            int i$ = 0;
            while(i$ < len$) 
            {
                double val = arr$[i$];
                dataSummaryStatistics.addValue(val);
                i$++;
            }
        }

        return anovaStats(categoryDataSummaryStatistics, false);
    }

    public boolean anovaTest(Collection categoryData, double alpha)
        throws NullArgumentException, DimensionMismatchException, OutOfRangeException, ConvergenceException, MaxCountExceededException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUND_SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D));
        else
            return anovaPValue(categoryData) < alpha;
    }

    private AnovaStats anovaStats(Collection categoryData, boolean allowOneElementData)
        throws NullArgumentException, DimensionMismatchException
    {
label0:
        {
            MathUtils.checkNotNull(categoryData);
            if(allowOneElementData)
                break label0;
            if(categoryData.size() < 2)
                throw new DimensionMismatchException(LocalizedFormats.TWO_OR_MORE_CATEGORIES_REQUIRED, categoryData.size(), 2);
            Iterator i$ = categoryData.iterator();
            SummaryStatistics array;
            do
            {
                if(!i$.hasNext())
                    break label0;
                array = (SummaryStatistics)i$.next();
            } while(array.getN() > 1L);
            throw new DimensionMismatchException(LocalizedFormats.TWO_OR_MORE_VALUES_IN_CATEGORY_REQUIRED, (int)array.getN(), 2);
        }
        int dfwg = 0;
        double sswg = 0.0D;
        double totsum = 0.0D;
        double totsumsq = 0.0D;
        int totnum = 0;
        for(Iterator i$ = categoryData.iterator(); i$.hasNext();)
        {
            SummaryStatistics data = (SummaryStatistics)i$.next();
            double sum = data.getSum();
            double sumsq = data.getSumsq();
            int num = (int)data.getN();
            totnum += num;
            totsum += sum;
            totsumsq += sumsq;
            dfwg += num - 1;
            double ss = sumsq - (sum * sum) / (double)num;
            sswg += ss;
        }

        double sst = totsumsq - (totsum * totsum) / (double)totnum;
        double ssbg = sst - sswg;
        int dfbg = categoryData.size() - 1;
        double msbg = ssbg / (double)dfbg;
        double mswg = sswg / (double)dfwg;
        double F = msbg / mswg;
        return new AnovaStats(dfbg, dfwg, F);
    }
}
