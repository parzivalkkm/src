// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmpiricalDistribution.java

package org.apache.commons.math3.random;

import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.distribution.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.StatisticalSummary;
import org.apache.commons.math3.stat.descriptive.SummaryStatistics;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomDataGenerator, RandomDataImpl, RandomGenerator

public class EmpiricalDistribution extends AbstractRealDistribution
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
        final EmpiricalDistribution this$0;

        public ArrayDataAdapter(double in[])
            throws NullArgumentException
        {
            this$0 = EmpiricalDistribution.this;
            super();
            MathUtils.checkNotNull(in);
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
                val = Double.parseDouble(str);
                sampleStats.addValue(val);
            }
            inputStream.close();
            inputStream = null;
        }

        private BufferedReader inputStream;
        final EmpiricalDistribution this$0;

        public StreamDataAdapter(BufferedReader in)
        {
            this$0 = EmpiricalDistribution.this;
            super();
            inputStream = in;
        }
    }

    private abstract class DataAdapter
    {

        public abstract void computeBinStats()
            throws IOException;

        public abstract void computeStats()
            throws IOException;

        final EmpiricalDistribution this$0;

        private DataAdapter()
        {
            this$0 = EmpiricalDistribution.this;
            super();
        }

    }


    public EmpiricalDistribution()
    {
        this(1000);
    }

    public EmpiricalDistribution(int binCount)
    {
        this(binCount, new RandomDataGenerator());
    }

    public EmpiricalDistribution(int binCount, RandomGenerator generator)
    {
        this(binCount, new RandomDataGenerator(generator));
    }

    public EmpiricalDistribution(RandomGenerator generator)
    {
        this(1000, generator);
    }

    /**
     * @deprecated Method EmpiricalDistribution is deprecated
     */

    public EmpiricalDistribution(int binCount, RandomDataImpl randomData)
    {
        this(binCount, randomData.getDelegate());
    }

    /**
     * @deprecated Method EmpiricalDistribution is deprecated
     */

    public EmpiricalDistribution(RandomDataImpl randomData)
    {
        this(1000, randomData);
    }

    private EmpiricalDistribution(int binCount, RandomDataGenerator randomData)
    {
        super(randomData.getRandomGenerator());
        sampleStats = null;
        max = (-1.0D / 0.0D);
        min = (1.0D / 0.0D);
        delta = 0.0D;
        loaded = false;
        upperBounds = null;
        this.binCount = binCount;
        this.randomData = randomData;
        binStats = new ArrayList();
    }

    public void load(double in[])
        throws NullArgumentException
    {
        DataAdapter da = new ArrayDataAdapter(in);
        try
        {
            da.computeStats();
            fillBinStats(new ArrayDataAdapter(in));
        }
        catch(IOException ex)
        {
            throw new MathInternalError();
        }
        loaded = true;
    }

    public void load(URL url)
        throws IOException, NullArgumentException, ZeroException
    {
        Charset charset;
        BufferedReader in;
        MathUtils.checkNotNull(url);
        charset = Charset.forName("US-ASCII");
        in = new BufferedReader(new InputStreamReader(url.openStream(), charset));
        DataAdapter da = new StreamDataAdapter(in);
        da.computeStats();
        if(sampleStats.getN() == 0L)
            throw new ZeroException(LocalizedFormats.URL_CONTAINS_NO_DATA, new Object[] {
                url
            });
        in = new BufferedReader(new InputStreamReader(url.openStream(), charset));
        fillBinStats(new StreamDataAdapter(in));
        loaded = true;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        break MISSING_BLOCK_LABEL_141;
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
        throws IOException, NullArgumentException
    {
        Charset charset;
        BufferedReader in;
        MathUtils.checkNotNull(file);
        charset = Charset.forName("US-ASCII");
        java.io.InputStream is = new FileInputStream(file);
        in = new BufferedReader(new InputStreamReader(is, charset));
        DataAdapter da = new StreamDataAdapter(in);
        da.computeStats();
        java.io.InputStream is = new FileInputStream(file);
        in = new BufferedReader(new InputStreamReader(is, charset));
        fillBinStats(new StreamDataAdapter(in));
        loaded = true;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        break MISSING_BLOCK_LABEL_128;
        Exception exception;
        exception;
        try
        {
            in.close();
        }
        catch(IOException ex) { }
        throw exception;
    }

    private void fillBinStats(DataAdapter da)
        throws IOException
    {
        min = sampleStats.getMin();
        max = sampleStats.getMax();
        delta = (max - min) / (double)binCount;
        if(!binStats.isEmpty())
            binStats.clear();
        for(int i = 0; i < binCount; i++)
        {
            SummaryStatistics stats = new SummaryStatistics();
            binStats.add(i, stats);
        }

        da.computeBinStats();
        upperBounds = new double[binCount];
        upperBounds[0] = (double)((SummaryStatistics)binStats.get(0)).getN() / (double)sampleStats.getN();
        for(int i = 1; i < binCount - 1; i++)
            upperBounds[i] = upperBounds[i - 1] + (double)((SummaryStatistics)binStats.get(i)).getN() / (double)sampleStats.getN();

        upperBounds[binCount - 1] = 1.0D;
    }

    private int findBin(double value)
    {
        return FastMath.min(FastMath.max((int)FastMath.ceil((value - min) / delta) - 1, 0), binCount - 1);
    }

    public double getNextValue()
        throws MathIllegalStateException
    {
        if(!loaded)
            throw new MathIllegalStateException(LocalizedFormats.DISTRIBUTION_NOT_LOADED, new Object[0]);
        else
            return sample();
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
        for(int i = 0; i < binCount - 1; i++)
            binUpperBounds[i] = min + delta * (double)(i + 1);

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

    public void reSeed(long seed)
    {
        randomData.reSeed(seed);
    }

    public double probability(double x)
    {
        return 0.0D;
    }

    public double density(double x)
    {
        if(x < min || x > max)
        {
            return 0.0D;
        } else
        {
            int binIndex = findBin(x);
            RealDistribution kernel = getKernel((SummaryStatistics)binStats.get(binIndex));
            return (kernel.density(x) * pB(binIndex)) / kB(binIndex);
        }
    }

    public double cumulativeProbability(double x)
    {
        if(x < min)
            return 0.0D;
        if(x >= max)
        {
            return 1.0D;
        } else
        {
            int binIndex = findBin(x);
            double pBminus = pBminus(binIndex);
            double pB = pB(binIndex);
            double binBounds[] = getUpperBounds();
            double kB = kB(binIndex);
            double lower = binIndex != 0 ? binBounds[binIndex - 1] : min;
            RealDistribution kernel = k(x);
            double withinBinCum = (kernel.cumulativeProbability(x) - kernel.cumulativeProbability(lower)) / kB;
            return pBminus + pB * withinBinCum;
        }
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        if(p == 0.0D)
            return getSupportLowerBound();
        if(p == 1.0D)
            return getSupportUpperBound();
        int i;
        for(i = 0; cumBinP(i) < p; i++);
        RealDistribution kernel = getKernel((SummaryStatistics)binStats.get(i));
        double kB = kB(i);
        double binBounds[] = getUpperBounds();
        double lower = i != 0 ? binBounds[i - 1] : min;
        double kBminus = kernel.cumulativeProbability(lower);
        double pB = pB(i);
        double pBminus = pBminus(i);
        double pCrit = p - pBminus;
        if(pCrit <= 0.0D)
            return lower;
        else
            return kernel.inverseCumulativeProbability(kBminus + (pCrit * kB) / pB);
    }

    public double getNumericalMean()
    {
        return sampleStats.getMean();
    }

    public double getNumericalVariance()
    {
        return sampleStats.getVariance();
    }

    public double getSupportLowerBound()
    {
        return min;
    }

    public double getSupportUpperBound()
    {
        return max;
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return true;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return true;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public void reseedRandomGenerator(long seed)
    {
        randomData.reSeed(seed);
    }

    private double pB(int i)
    {
        return i != 0 ? upperBounds[i] - upperBounds[i - 1] : upperBounds[0];
    }

    private double pBminus(int i)
    {
        return i != 0 ? upperBounds[i - 1] : 0.0D;
    }

    private double kB(int i)
    {
        double binBounds[] = getUpperBounds();
        RealDistribution kernel = getKernel((SummaryStatistics)binStats.get(i));
        return i != 0 ? kernel.cumulativeProbability(binBounds[i - 1], binBounds[i]) : kernel.cumulativeProbability(min, binBounds[0]);
    }

    private RealDistribution k(double x)
    {
        int binIndex = findBin(x);
        return getKernel((SummaryStatistics)binStats.get(binIndex));
    }

    private double cumBinP(int binIndex)
    {
        return upperBounds[binIndex];
    }

    protected RealDistribution getKernel(SummaryStatistics bStats)
    {
        if(bStats.getN() == 1L)
            return new ConstantRealDistribution(bStats.getMean());
        else
            return new NormalDistribution(randomData.getRandomGenerator(), bStats.getMean(), bStats.getStandardDeviation(), 1.0000000000000001E-009D);
    }

    public static final int DEFAULT_BIN_COUNT = 1000;
    private static final String FILE_CHARSET = "US-ASCII";
    private static final long serialVersionUID = 0x4f81c2041f1ef85eL;
    protected final RandomDataGenerator randomData;
    private final List binStats;
    private SummaryStatistics sampleStats;
    private double max;
    private double min;
    private double delta;
    private final int binCount;
    private boolean loaded;
    private double upperBounds[];




}
