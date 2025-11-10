// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueServer.java

package org.apache.commons.math3.random;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.StatisticalSummary;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomDataGenerator, EmpiricalDistribution, RandomDataImpl, RandomGenerator

public class ValueServer
{

    public ValueServer()
    {
        mode = 5;
        valuesFileURL = null;
        mu = 0.0D;
        sigma = 0.0D;
        empiricalDistribution = null;
        filePointer = null;
        randomData = new RandomDataGenerator();
    }

    /**
     * @deprecated Method ValueServer is deprecated
     */

    public ValueServer(RandomDataImpl randomData)
    {
        mode = 5;
        valuesFileURL = null;
        mu = 0.0D;
        sigma = 0.0D;
        empiricalDistribution = null;
        filePointer = null;
        this.randomData = randomData.getDelegate();
    }

    public ValueServer(RandomGenerator generator)
    {
        mode = 5;
        valuesFileURL = null;
        mu = 0.0D;
        sigma = 0.0D;
        empiricalDistribution = null;
        filePointer = null;
        randomData = new RandomDataGenerator(generator);
    }

    public double getNext()
        throws IOException, MathIllegalStateException, MathIllegalArgumentException
    {
        switch(mode)
        {
        case 0: // '\0'
            return getNextDigest();

        case 1: // '\001'
            return getNextReplay();

        case 2: // '\002'
            return getNextUniform();

        case 3: // '\003'
            return getNextExponential();

        case 4: // '\004'
            return getNextGaussian();

        case 5: // '\005'
            return mu;
        }
        throw new MathIllegalStateException(LocalizedFormats.UNKNOWN_MODE, new Object[] {
            Integer.valueOf(mode), "DIGEST_MODE", Integer.valueOf(0), "REPLAY_MODE", Integer.valueOf(1), "UNIFORM_MODE", Integer.valueOf(2), "EXPONENTIAL_MODE", Integer.valueOf(3), "GAUSSIAN_MODE", 
            Integer.valueOf(4), "CONSTANT_MODE", Integer.valueOf(5)
        });
    }

    public void fill(double values[])
        throws IOException, MathIllegalStateException, MathIllegalArgumentException
    {
        for(int i = 0; i < values.length; i++)
            values[i] = getNext();

    }

    public double[] fill(int length)
        throws IOException, MathIllegalStateException, MathIllegalArgumentException
    {
        double out[] = new double[length];
        for(int i = 0; i < length; i++)
            out[i] = getNext();

        return out;
    }

    public void computeDistribution()
        throws IOException, ZeroException, NullArgumentException
    {
        computeDistribution(1000);
    }

    public void computeDistribution(int binCount)
        throws NullArgumentException, IOException, ZeroException
    {
        empiricalDistribution = new EmpiricalDistribution(binCount, randomData.getRandomGenerator());
        empiricalDistribution.load(valuesFileURL);
        mu = empiricalDistribution.getSampleStats().getMean();
        sigma = empiricalDistribution.getSampleStats().getStandardDeviation();
    }

    public int getMode()
    {
        return mode;
    }

    public void setMode(int mode)
    {
        this.mode = mode;
    }

    public URL getValuesFileURL()
    {
        return valuesFileURL;
    }

    public void setValuesFileURL(String url)
        throws MalformedURLException
    {
        valuesFileURL = new URL(url);
    }

    public void setValuesFileURL(URL url)
    {
        valuesFileURL = url;
    }

    public EmpiricalDistribution getEmpiricalDistribution()
    {
        return empiricalDistribution;
    }

    public void resetReplayFile()
        throws IOException
    {
        if(filePointer != null)
            try
            {
                filePointer.close();
                filePointer = null;
            }
            catch(IOException ex) { }
        filePointer = new BufferedReader(new InputStreamReader(valuesFileURL.openStream(), "UTF-8"));
    }

    public void closeReplayFile()
        throws IOException
    {
        if(filePointer != null)
        {
            filePointer.close();
            filePointer = null;
        }
    }

    public double getMu()
    {
        return mu;
    }

    public void setMu(double mu)
    {
        this.mu = mu;
    }

    public double getSigma()
    {
        return sigma;
    }

    public void setSigma(double sigma)
    {
        this.sigma = sigma;
    }

    public void reSeed(long seed)
    {
        randomData.reSeed(seed);
    }

    private double getNextDigest()
        throws MathIllegalStateException
    {
        if(empiricalDistribution == null || empiricalDistribution.getBinStats().size() == 0)
            throw new MathIllegalStateException(LocalizedFormats.DIGEST_NOT_INITIALIZED, new Object[0]);
        else
            return empiricalDistribution.getNextValue();
    }

    private double getNextReplay()
        throws IOException, MathIllegalStateException
    {
        String str = null;
        if(filePointer == null)
            resetReplayFile();
        if((str = filePointer.readLine()) == null)
        {
            closeReplayFile();
            resetReplayFile();
            if((str = filePointer.readLine()) == null)
                throw new MathIllegalStateException(LocalizedFormats.URL_CONTAINS_NO_DATA, new Object[] {
                    valuesFileURL
                });
        }
        return Double.parseDouble(str);
    }

    private double getNextUniform()
        throws MathIllegalArgumentException
    {
        return randomData.nextUniform(0.0D, 2D * mu);
    }

    private double getNextExponential()
        throws MathIllegalArgumentException
    {
        return randomData.nextExponential(mu);
    }

    private double getNextGaussian()
        throws MathIllegalArgumentException
    {
        return randomData.nextGaussian(mu, sigma);
    }

    public static final int DIGEST_MODE = 0;
    public static final int REPLAY_MODE = 1;
    public static final int UNIFORM_MODE = 2;
    public static final int EXPONENTIAL_MODE = 3;
    public static final int GAUSSIAN_MODE = 4;
    public static final int CONSTANT_MODE = 5;
    private int mode;
    private URL valuesFileURL;
    private double mu;
    private double sigma;
    private EmpiricalDistribution empiricalDistribution;
    private BufferedReader filePointer;
    private final RandomDataGenerator randomData;
}
