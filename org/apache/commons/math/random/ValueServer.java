// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueServer.java

package org.apache.commons.math.random;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.stat.descriptive.StatisticalSummary;

// Referenced classes of package org.apache.commons.math.random:
//            RandomDataImpl, EmpiricalDistributionImpl, EmpiricalDistribution, RandomData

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
        randomData = new RandomDataImpl();
    }

    public ValueServer(RandomData randomData)
    {
        mode = 5;
        valuesFileURL = null;
        mu = 0.0D;
        sigma = 0.0D;
        empiricalDistribution = null;
        filePointer = null;
        this.randomData = new RandomDataImpl();
        this.randomData = randomData;
    }

    public double getNext()
        throws IOException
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
        throw MathRuntimeException.createIllegalStateException("unknown mode {0}, known modes: {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}) and {11} ({12})", new Object[] {
            Integer.valueOf(mode), "DIGEST_MODE", Integer.valueOf(0), "REPLAY_MODE", Integer.valueOf(1), "UNIFORM_MODE", Integer.valueOf(2), "EXPONENTIAL_MODE", Integer.valueOf(3), "GAUSSIAN_MODE", 
            Integer.valueOf(4), "CONSTANT_MODE", Integer.valueOf(5)
        });
    }

    public void fill(double values[])
        throws IOException
    {
        for(int i = 0; i < values.length; i++)
            values[i] = getNext();

    }

    public double[] fill(int length)
        throws IOException
    {
        double out[] = new double[length];
        for(int i = 0; i < length; i++)
            out[i] = getNext();

        return out;
    }

    public void computeDistribution()
        throws IOException
    {
        empiricalDistribution = new EmpiricalDistributionImpl();
        empiricalDistribution.load(valuesFileURL);
    }

    public void computeDistribution(int binCount)
        throws IOException
    {
        empiricalDistribution = new EmpiricalDistributionImpl(binCount);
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
        filePointer = new BufferedReader(new InputStreamReader(valuesFileURL.openStream()));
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

    private double getNextDigest()
    {
        if(empiricalDistribution == null || empiricalDistribution.getBinStats().size() == 0)
            throw MathRuntimeException.createIllegalStateException("digest not initialized", new Object[0]);
        else
            return empiricalDistribution.getNextValue();
    }

    private double getNextReplay()
        throws IOException
    {
        String str = null;
        if(filePointer == null)
            resetReplayFile();
        if((str = filePointer.readLine()) == null)
        {
            closeReplayFile();
            resetReplayFile();
            if((str = filePointer.readLine()) == null)
                throw MathRuntimeException.createEOFException("URL {0} contains no data", new Object[] {
                    valuesFileURL
                });
        }
        return Double.valueOf(str).doubleValue();
    }

    private double getNextUniform()
    {
        return randomData.nextUniform(0.0D, 2D * mu);
    }

    private double getNextExponential()
    {
        return randomData.nextExponential(mu);
    }

    private double getNextGaussian()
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
    private RandomData randomData;
}
