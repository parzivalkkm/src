// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AggregateSummaryStatistics.java

package org.apache.commons.math3.stat.descriptive;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math3.exception.NullArgumentException;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            SummaryStatistics, StatisticalSummaryValues, StatisticalSummary

public class AggregateSummaryStatistics
    implements StatisticalSummary, Serializable
{
    private static class AggregatingSummaryStatistics extends SummaryStatistics
    {

        public void addValue(double value)
        {
            super.addValue(value);
            synchronized(aggregateStatistics)
            {
                aggregateStatistics.addValue(value);
            }
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(!(object instanceof AggregatingSummaryStatistics))
            {
                return false;
            } else
            {
                AggregatingSummaryStatistics stat = (AggregatingSummaryStatistics)object;
                return super.equals(stat) && aggregateStatistics.equals(stat.aggregateStatistics);
            }
        }

        public int hashCode()
        {
            return 123 + super.hashCode() + aggregateStatistics.hashCode();
        }

        private static final long serialVersionUID = 1L;
        private final SummaryStatistics aggregateStatistics;

        public AggregatingSummaryStatistics(SummaryStatistics aggregateStatistics)
        {
            this.aggregateStatistics = aggregateStatistics;
        }
    }


    public AggregateSummaryStatistics()
    {
        this(new SummaryStatistics());
    }

    public AggregateSummaryStatistics(SummaryStatistics prototypeStatistics)
        throws NullArgumentException
    {
        this(prototypeStatistics, prototypeStatistics != null ? new SummaryStatistics(prototypeStatistics) : null);
    }

    public AggregateSummaryStatistics(SummaryStatistics prototypeStatistics, SummaryStatistics initialStatistics)
    {
        statisticsPrototype = prototypeStatistics != null ? prototypeStatistics : new SummaryStatistics();
        statistics = initialStatistics != null ? initialStatistics : new SummaryStatistics();
    }

    public double getMax()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getMax();
        Exception exception;
        exception;
        throw exception;
    }

    public double getMean()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getMean();
        Exception exception;
        exception;
        throw exception;
    }

    public double getMin()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getMin();
        Exception exception;
        exception;
        throw exception;
    }

    public long getN()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getN();
        Exception exception;
        exception;
        throw exception;
    }

    public double getStandardDeviation()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getStandardDeviation();
        Exception exception;
        exception;
        throw exception;
    }

    public double getSum()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getSum();
        Exception exception;
        exception;
        throw exception;
    }

    public double getVariance()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getVariance();
        Exception exception;
        exception;
        throw exception;
    }

    public double getSumOfLogs()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getSumOfLogs();
        Exception exception;
        exception;
        throw exception;
    }

    public double getGeometricMean()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getGeometricMean();
        Exception exception;
        exception;
        throw exception;
    }

    public double getSumsq()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getSumsq();
        Exception exception;
        exception;
        throw exception;
    }

    public double getSecondMoment()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return statistics.getSecondMoment();
        Exception exception;
        exception;
        throw exception;
    }

    public StatisticalSummary getSummary()
    {
        SummaryStatistics summarystatistics = statistics;
        JVM INSTR monitorenter ;
        return new StatisticalSummaryValues(getMean(), getVariance(), getN(), getMax(), getMin(), getSum());
        Exception exception;
        exception;
        throw exception;
    }

    public SummaryStatistics createContributingStatistics()
    {
        SummaryStatistics contributingStatistics = new AggregatingSummaryStatistics(statistics);
        SummaryStatistics.copy(statisticsPrototype, contributingStatistics);
        return contributingStatistics;
    }

    public static StatisticalSummaryValues aggregate(Collection statistics)
    {
        if(statistics == null)
            return null;
        Iterator iterator = statistics.iterator();
        if(!iterator.hasNext())
            return null;
        SummaryStatistics current = (SummaryStatistics)iterator.next();
        long n = current.getN();
        double min = current.getMin();
        double sum = current.getSum();
        double max = current.getMax();
        double m2 = current.getSecondMoment();
        double mean = current.getMean();
        while(iterator.hasNext()) 
        {
            current = (SummaryStatistics)iterator.next();
            if(current.getMin() < min || Double.isNaN(min))
                min = current.getMin();
            if(current.getMax() > max || Double.isNaN(max))
                max = current.getMax();
            sum += current.getSum();
            double oldN = n;
            double curN = current.getN();
            n = (long)((double)n + curN);
            double meanDiff = current.getMean() - mean;
            mean = sum / (double)n;
            m2 = m2 + current.getSecondMoment() + (meanDiff * meanDiff * oldN * curN) / (double)n;
        }
        double variance;
        if(n == 0L)
            variance = (0.0D / 0.0D);
        else
        if(n == 1L)
            variance = 0.0D;
        else
            variance = m2 / (double)(n - 1L);
        return new StatisticalSummaryValues(mean, variance, n, max, min, sum);
    }

    private static final long serialVersionUID = 0x8e1a7ab71eb71ca6L;
    private final SummaryStatistics statisticsPrototype;
    private final SummaryStatistics statistics;
}
