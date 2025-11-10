// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MovingAverage.java

package org.jfree.data.time;

import org.jfree.data.xy.*;

// Referenced classes of package org.jfree.data.time:
//            TimeSeriesCollection, TimeSeries, RegularTimePeriod, TimeSeriesDataItem

public class MovingAverage
{

    public MovingAverage()
    {
    }

    public static TimeSeriesCollection createMovingAverage(TimeSeriesCollection source, String suffix, int periodCount, int skip)
    {
        if(source == null)
            throw new IllegalArgumentException("Null 'source' argument.");
        if(periodCount < 1)
            throw new IllegalArgumentException("periodCount must be greater than or equal to 1.");
        TimeSeriesCollection result = new TimeSeriesCollection();
        for(int i = 0; i < source.getSeriesCount(); i++)
        {
            TimeSeries sourceSeries = source.getSeries(i);
            TimeSeries maSeries = createMovingAverage(sourceSeries, sourceSeries.getKey() + suffix, periodCount, skip);
            result.addSeries(maSeries);
        }

        return result;
    }

    public static TimeSeries createMovingAverage(TimeSeries source, String name, int periodCount, int skip)
    {
        if(source == null)
            throw new IllegalArgumentException("Null source.");
        if(periodCount < 1)
            throw new IllegalArgumentException("periodCount must be greater than or equal to 1.");
        TimeSeries result = new TimeSeries(name);
        if(source.getItemCount() > 0)
        {
            long firstSerial = source.getTimePeriod(0).getSerialIndex() + (long)skip;
            for(int i = source.getItemCount() - 1; i >= 0; i--)
            {
                RegularTimePeriod period = source.getTimePeriod(i);
                long serial = period.getSerialIndex();
                if(serial < firstSerial)
                    continue;
                int n = 0;
                double sum = 0.0D;
                long serialLimit = period.getSerialIndex() - (long)periodCount;
                int offset = 0;
                for(boolean finished = false; offset < periodCount && !finished; offset++)
                {
                    if(i - offset < 0)
                        continue;
                    TimeSeriesDataItem item = source.getRawDataItem(i - offset);
                    RegularTimePeriod p = item.getPeriod();
                    Number v = item.getValue();
                    long currentIndex = p.getSerialIndex();
                    if(currentIndex > serialLimit)
                    {
                        if(v != null)
                        {
                            sum += v.doubleValue();
                            n++;
                        }
                    } else
                    {
                        finished = true;
                    }
                }

                if(n > 0)
                    result.add(period, sum / (double)n);
                else
                    result.add(period, null);
            }

        }
        return result;
    }

    public static TimeSeries createPointMovingAverage(TimeSeries source, String name, int pointCount)
    {
        if(source == null)
            throw new IllegalArgumentException("Null 'source'.");
        if(pointCount < 2)
            throw new IllegalArgumentException("periodCount must be greater than or equal to 2.");
        TimeSeries result = new TimeSeries(name);
        double rollingSumForPeriod = 0.0D;
        for(int i = 0; i < source.getItemCount(); i++)
        {
            TimeSeriesDataItem current = source.getRawDataItem(i);
            RegularTimePeriod period = current.getPeriod();
            rollingSumForPeriod += current.getValue().doubleValue();
            if(i > pointCount - 1)
            {
                TimeSeriesDataItem startOfMovingAvg = source.getRawDataItem(i - pointCount);
                rollingSumForPeriod -= startOfMovingAvg.getValue().doubleValue();
                result.add(period, rollingSumForPeriod / (double)pointCount);
                continue;
            }
            if(i == pointCount - 1)
                result.add(period, rollingSumForPeriod / (double)pointCount);
        }

        return result;
    }

    public static XYDataset createMovingAverage(XYDataset source, String suffix, long period, long skip)
    {
        return createMovingAverage(source, suffix, period, skip);
    }

    public static XYDataset createMovingAverage(XYDataset source, String suffix, double period, double skip)
    {
        if(source == null)
            throw new IllegalArgumentException("Null source (XYDataset).");
        XYSeriesCollection result = new XYSeriesCollection();
        for(int i = 0; i < source.getSeriesCount(); i++)
        {
            XYSeries s = createMovingAverage(source, i, source.getSeriesKey(i) + suffix, period, skip);
            result.addSeries(s);
        }

        return result;
    }

    public static XYSeries createMovingAverage(XYDataset source, int series, String name, double period, double skip)
    {
        if(source == null)
            throw new IllegalArgumentException("Null source (XYDataset).");
        if(period < 4.9406564584124654E-324D)
            throw new IllegalArgumentException("period must be positive.");
        if(skip < 0.0D)
            throw new IllegalArgumentException("skip must be >= 0.0.");
        XYSeries result = new XYSeries(name);
        if(source.getItemCount(series) > 0)
        {
            double first = source.getXValue(series, 0) + skip;
            for(int i = source.getItemCount(series) - 1; i >= 0; i--)
            {
                double x = source.getXValue(series, i);
                if(x < first)
                    continue;
                int n = 0;
                double sum = 0.0D;
                double limit = x - period;
                int offset = 0;
                boolean finished = false;
                while(!finished) 
                {
                    if(i - offset >= 0)
                    {
                        double xx = source.getXValue(series, i - offset);
                        Number yy = source.getY(series, i - offset);
                        if(xx > limit)
                        {
                            if(yy != null)
                            {
                                sum += yy.doubleValue();
                                n++;
                            }
                        } else
                        {
                            finished = true;
                        }
                    } else
                    {
                        finished = true;
                    }
                    offset++;
                }
                if(n > 0)
                    result.add(x, sum / (double)n);
                else
                    result.add(x, null);
            }

        }
        return result;
    }
}
