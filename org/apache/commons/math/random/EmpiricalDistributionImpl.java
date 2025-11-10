// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmpiricalDistributionImpl.java

package org.apache.commons.math.random;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.stat.descriptive.StatisticalSummary;
import org.apache.commons.math.stat.descriptive.SummaryStatistics;

// Referenced classes of package org.apache.commons.math.random:
//            RandomDataImpl, EmpiricalDistribution, RandomData

public class EmpiricalDistributionImpl
    implements Serializable, EmpiricalDistribution
{
    private class ArrayDataAdapter extends DataAdapter
    {

        public void computeStats()
            throws IOException
        {
            sampleStats = new SummaryStatistics();
            for(int i = 0; i < inputArray.length; i++)
                sampleStats.addValue(inputArray[i]);

        }

        public void computeBinStats()
            throws IOException
        {
            for(int i = 0; i < inputArray.length; i++)
            {
                SummaryStatistics stats = (SummaryStatistics)binStats.get(findBin(inputArray[i]));
                stats.addValue(inputArray[i]);
            }

        }

        private double inputArray[];
        final EmpiricalDistributionImpl this$0;

        public ArrayDataAdapter(double in[])
        {
            this$0 = EmpiricalDistributionImpl.this;
            super();
            inputArray = in;
        }
    }

    private class StreamDataAdapter extends DataAdapter
    {

        public void computeBinStats()
            throws IOException
        {
            String str = null;
            double val = 0.0D;
            while((str = inputStream.readLine()) != null) 
            {
                val = Double.parseDouble(str);
                SummaryStatistics stats = (SummaryStatistics)binStats.get(findBin(val));
                stats.addValue(val);
            }
            inputStream.close();
            inputStream = null;
        }

        public void computeStats()
            throws IOException
        {
            String str = null;
            double val = 0.0D;
            sampleStats = new SummaryStatistics();
            while((str = inputStream.readLine()) != null) 
            {
                val = Double.valueOf(str).doubleValue();
                sampleStats.addValue(val);
            }
            inputStream.close();
            inputStream = null;
        }

        private BufferedReader inputStream;
        final EmpiricalDistributionImpl this$0;

        public StreamDataAdapter(BufferedReader in)
        {
            this$0 = EmpiricalDistributionImpl.this;
            super();
            inputStream = in;
        }
    }

    private class DataAdapterFactory
    {

        public DataAdapter getAdapter(Object in)
        {
            if(in instanceof BufferedReader)
            {
                BufferedReader inputStream = (BufferedReader)in;
                return new StreamDataAdapter(inputStream);
            }
            if(in instanceof double[])
            {
                double inputArray[] = (double[])(double[])in;
                return new ArrayDataAdapter(inputArray);
            } else
            {
                throw MathRuntimeException.createIllegalArgumentException("input data comes from unsupported datasource: {0}, supported sources: {1}, {2}", new Object[] {
                    in.getClass().getName(), java/io/BufferedReader.getName(), [D.getName()
                });
            }
        }

        final EmpiricalDistributionImpl this$0;

        private DataAdapterFactory()
        {
            this$0 = EmpiricalDistributionImpl.this;
            super();
        }

    }

    private abstract class DataAdapter
    {

        public abstract void computeBinStats()
            throws IOException;

        public abstract void computeStats()
            throws IOException;

        final EmpiricalDistributionImpl this$0;

        private DataAdapter()
        {
            this$0 = EmpiricalDistributionImpl.this;
            super();
        }

    }


    public EmpiricalDistributionImpl()
    {
        binStats = null;
        sampleStats = null;
        max = (-1.0D / 0.0D);
        min = (1.0D / 0.0D);
        delta = 0.0D;
        binCount = 1000;
        loaded = false;
        upperBounds = null;
        randomData = new RandomDataImpl();
        binStats = new ArrayList();
    }

    public EmpiricalDistributionImpl(int binCount)
    {
        binStats = null;
        sampleStats = null;
        max = (-1.0D / 0.0D);
        min = (1.0D / 0.0D);
        delta = 0.0D;
        this.binCount = 1000;
        loaded = false;
        upperBounds = null;
        randomData = new RandomDataImpl();
        this.binCount = binCount;
        binStats = new ArrayList();
    }

    public void load(double in[])
    {
        DataAdapter da = new ArrayDataAdapter(in);
        try
        {
            da.computeStats();
            fillBinStats(in);
        }
        catch(IOException e)
        {
            throw new MathRuntimeException(e);
        }
        loaded = true;
    }

    public void load(URL url)
        throws IOException
    {
        BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
        DataAdapter da = new StreamDataAdapter(in);
        da.computeStats();
        if(sampleStats.getN() == 0L)
            throw MathRuntimeException.createEOFException("URL {0} contains no data", new Object[] {
                url
            });
        in = new BufferedReader(new InputStreamReader(url.openStream()));
        fillBinStats(in);
        loaded = true;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        break MISSING_BLOCK_LABEL_113;
        Exception exception;
        exception;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        throw exception;
    }

    public void load(File file)
        throws IOException
    {
        BufferedReader in = new BufferedReader(new FileReader(file));
        DataAdapter da = new StreamDataAdapter(in);
        da.computeStats();
        in = new BufferedReader(new FileReader(file));
        fillBinStats(in);
        loaded = true;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        break MISSING_BLOCK_LABEL_81;
        Exception exception;
        exception;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        throw exception;
    }

    private void fillBinStats(Object in)
        throws IOException
    {
        min = sampleStats.getMin();
        max = sampleStats.getMax();
        delta = (max - min) / Double.valueOf(binCount).doubleValue();
        if(!binStats.isEmpty())
            binStats.clear();
        for(int i = 0; i < binCount; i++)
        {
            SummaryStatistics stats = new SummaryStatistics();
            binStats.add(i, stats);
        }

        DataAdapterFactory aFactory = new DataAdapterFactory();
        DataAdapter da = aFactory.getAdapter(in);
        da.computeBinStats();
        upperBounds = new double[binCount];
        upperBounds[0] = (double)((SummaryStatistics)binStats.get(0)).getN() / (double)sampleStats.getN();
        for(int i = 1; i < binCount - 1; i++)
            upperBounds[i] = upperBounds[i - 1] + (double)((SummaryStatistics)binStats.get(i)).getN() / (double)sampleStats.getN();

        upperBounds[binCount - 1] = 1.0D;
    }

    private int findBin(double value)
    {
        return Math.min(Math.max((int)Math.ceil((value - min) / delta) - 1, 0), binCount - 1);
    }

    public double getNextValue()
        throws IllegalStateException
    {
        if(!loaded)
            throw MathRuntimeException.createIllegalStateException("distribution not loaded", new Object[0]);
        double x = Math.random();
        for(int i = 0; i < binCount; i++)
        {
            if(x > upperBounds[i])
                continue;
            SummaryStatistics stats = (SummaryStatistics)binStats.get(i);
            if(stats.getN() <= 0L)
                continue;
            if(stats.getStandardDeviation() > 0.0D)
                return randomData.nextGaussian(stats.getMean(), stats.getStandardDeviation());
            else
                return stats.getMean();
        }

        throw new MathRuntimeException("no bin selected", new Object[0]);
    }

    public StatisticalSummary getSampleStats()
    {
        return sampleStats;
    }

    public int getBinCount()
    {
        return binCount;
    }

    public List getBinStats()
    {
        return binStats;
    }

    public double[] getUpperBounds()
    {
        double binUpperBounds[] = new double[binCount];
        binUpperBounds[0] = min + delta;
        for(int i = 1; i < binCount - 1; i++)
            binUpperBounds[i] = binUpperBounds[i - 1] + delta;

        binUpperBounds[binCount - 1] = max;
        return binUpperBounds;
    }

    public double[] getGeneratorUpperBounds()
    {
        int len = upperBounds.length;
        double out[] = new double[len];
        System.arraycopy(upperBounds, 0, out, 0, len);
        return out;
    }

    public boolean isLoaded()
    {
        return loaded;
    }

    private static final long serialVersionUID = 0x4f81c2041f1ef85eL;
    private List binStats;
    private SummaryStatistics sampleStats;
    private double max;
    private double min;
    private double delta;
    private int binCount;
    private boolean loaded;
    private double upperBounds[];
    private RandomData randomData;




}
