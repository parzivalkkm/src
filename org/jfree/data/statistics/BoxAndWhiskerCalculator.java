// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoxAndWhiskerCalculator.java

package org.jfree.data.statistics;

import java.util.*;

// Referenced classes of package org.jfree.data.statistics:
//            BoxAndWhiskerItem, Statistics

public abstract class BoxAndWhiskerCalculator
{

    public BoxAndWhiskerCalculator()
    {
    }

    public static BoxAndWhiskerItem calculateBoxAndWhiskerStatistics(List values)
    {
        return calculateBoxAndWhiskerStatistics(values, true);
    }

    public static BoxAndWhiskerItem calculateBoxAndWhiskerStatistics(List values, boolean stripNullAndNaNItems)
    {
        if(values == null)
            throw new IllegalArgumentException("Null 'values' argument.");
        List vlist;
        if(stripNullAndNaNItems)
        {
            vlist = new ArrayList(values.size());
            Iterator iterator = values.listIterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj = iterator.next();
                if(obj instanceof Number)
                {
                    Number n = (Number)obj;
                    double v = n.doubleValue();
                    if(!Double.isNaN(v))
                        vlist.add(n);
                }
            } while(true);
        } else
        {
            vlist = values;
        }
        Collections.sort(vlist);
        double mean = Statistics.calculateMean(vlist, false);
        double median = Statistics.calculateMedian(vlist, false);
        double q1 = calculateQ1(vlist);
        double q3 = calculateQ3(vlist);
        double interQuartileRange = q3 - q1;
        double upperOutlierThreshold = q3 + interQuartileRange * 1.5D;
        double lowerOutlierThreshold = q1 - interQuartileRange * 1.5D;
        double upperFaroutThreshold = q3 + interQuartileRange * 2D;
        double lowerFaroutThreshold = q1 - interQuartileRange * 2D;
        double minRegularValue = (1.0D / 0.0D);
        double maxRegularValue = (-1.0D / 0.0D);
        double minOutlier = (1.0D / 0.0D);
        double maxOutlier = (-1.0D / 0.0D);
        List outliers = new ArrayList();
        for(Iterator iterator = vlist.iterator(); iterator.hasNext();)
        {
            Number number = (Number)iterator.next();
            double value = number.doubleValue();
            if(value > upperOutlierThreshold)
            {
                outliers.add(number);
                if(value > maxOutlier && value <= upperFaroutThreshold)
                    maxOutlier = value;
            } else
            if(value < lowerOutlierThreshold)
            {
                outliers.add(number);
                if(value < minOutlier && value >= lowerFaroutThreshold)
                    minOutlier = value;
            } else
            {
                minRegularValue = Math.min(minRegularValue, value);
                maxRegularValue = Math.max(maxRegularValue, value);
            }
            minOutlier = Math.min(minOutlier, minRegularValue);
            maxOutlier = Math.max(maxOutlier, maxRegularValue);
        }

        return new BoxAndWhiskerItem(new Double(mean), new Double(median), new Double(q1), new Double(q3), new Double(minRegularValue), new Double(maxRegularValue), new Double(minOutlier), new Double(maxOutlier), outliers);
    }

    public static double calculateQ1(List values)
    {
        if(values == null)
            throw new IllegalArgumentException("Null 'values' argument.");
        double result = (0.0D / 0.0D);
        int count = values.size();
        if(count > 0)
            if(count % 2 == 1)
            {
                if(count > 1)
                    result = Statistics.calculateMedian(values, 0, count / 2);
                else
                    result = Statistics.calculateMedian(values, 0, 0);
            } else
            {
                result = Statistics.calculateMedian(values, 0, count / 2 - 1);
            }
        return result;
    }

    public static double calculateQ3(List values)
    {
        if(values == null)
            throw new IllegalArgumentException("Null 'values' argument.");
        double result = (0.0D / 0.0D);
        int count = values.size();
        if(count > 0)
            if(count % 2 == 1)
            {
                if(count > 1)
                    result = Statistics.calculateMedian(values, count / 2, count - 1);
                else
                    result = Statistics.calculateMedian(values, 0, 0);
            } else
            {
                result = Statistics.calculateMedian(values, count / 2, count - 1);
            }
        return result;
    }
}
