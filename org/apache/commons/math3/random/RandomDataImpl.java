// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomDataImpl.java

package org.apache.commons.math3.random;

import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Collection;
import org.apache.commons.math3.distribution.IntegerDistribution;
import org.apache.commons.math3.distribution.RealDistribution;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomDataGenerator, RandomData, RandomGenerator

/**
 * @deprecated Class RandomDataImpl is deprecated
 */

public class RandomDataImpl
    implements RandomData, Serializable
{

    public RandomDataImpl()
    {
        _flddelegate = new RandomDataGenerator();
    }

    public RandomDataImpl(RandomGenerator rand)
    {
        _flddelegate = new RandomDataGenerator(rand);
    }

    /**
     * @deprecated Method getDelegate is deprecated
     */

    RandomDataGenerator getDelegate()
    {
        return _flddelegate;
    }

    public String nextHexString(int len)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextHexString(len);
    }

    public int nextInt(int lower, int upper)
        throws NumberIsTooLargeException
    {
        return _flddelegate.nextInt(lower, upper);
    }

    public long nextLong(long lower, long upper)
        throws NumberIsTooLargeException
    {
        return _flddelegate.nextLong(lower, upper);
    }

    public String nextSecureHexString(int len)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextSecureHexString(len);
    }

    public int nextSecureInt(int lower, int upper)
        throws NumberIsTooLargeException
    {
        return _flddelegate.nextSecureInt(lower, upper);
    }

    public long nextSecureLong(long lower, long upper)
        throws NumberIsTooLargeException
    {
        return _flddelegate.nextSecureLong(lower, upper);
    }

    public long nextPoisson(double mean)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextPoisson(mean);
    }

    public double nextGaussian(double mu, double sigma)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextGaussian(mu, sigma);
    }

    public double nextExponential(double mean)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextExponential(mean);
    }

    public double nextUniform(double lower, double upper)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException
    {
        return _flddelegate.nextUniform(lower, upper);
    }

    public double nextUniform(double lower, double upper, boolean lowerInclusive)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException
    {
        return _flddelegate.nextUniform(lower, upper, lowerInclusive);
    }

    public double nextBeta(double alpha, double beta)
    {
        return _flddelegate.nextBeta(alpha, beta);
    }

    public int nextBinomial(int numberOfTrials, double probabilityOfSuccess)
    {
        return _flddelegate.nextBinomial(numberOfTrials, probabilityOfSuccess);
    }

    public double nextCauchy(double median, double scale)
    {
        return _flddelegate.nextCauchy(median, scale);
    }

    public double nextChiSquare(double df)
    {
        return _flddelegate.nextChiSquare(df);
    }

    public double nextF(double numeratorDf, double denominatorDf)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextF(numeratorDf, denominatorDf);
    }

    public double nextGamma(double shape, double scale)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextGamma(shape, scale);
    }

    public int nextHypergeometric(int populationSize, int numberOfSuccesses, int sampleSize)
        throws NotPositiveException, NotStrictlyPositiveException, NumberIsTooLargeException
    {
        return _flddelegate.nextHypergeometric(populationSize, numberOfSuccesses, sampleSize);
    }

    public int nextPascal(int r, double p)
        throws NotStrictlyPositiveException, OutOfRangeException
    {
        return _flddelegate.nextPascal(r, p);
    }

    public double nextT(double df)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextT(df);
    }

    public double nextWeibull(double shape, double scale)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextWeibull(shape, scale);
    }

    public int nextZipf(int numberOfElements, double exponent)
        throws NotStrictlyPositiveException
    {
        return _flddelegate.nextZipf(numberOfElements, exponent);
    }

    public void reSeed(long seed)
    {
        _flddelegate.reSeed(seed);
    }

    public void reSeedSecure()
    {
        _flddelegate.reSeedSecure();
    }

    public void reSeedSecure(long seed)
    {
        _flddelegate.reSeedSecure(seed);
    }

    public void reSeed()
    {
        _flddelegate.reSeed();
    }

    public void setSecureAlgorithm(String algorithm, String provider)
        throws NoSuchAlgorithmException, NoSuchProviderException
    {
        _flddelegate.setSecureAlgorithm(algorithm, provider);
    }

    public int[] nextPermutation(int n, int k)
        throws NotStrictlyPositiveException, NumberIsTooLargeException
    {
        return _flddelegate.nextPermutation(n, k);
    }

    public Object[] nextSample(Collection c, int k)
        throws NotStrictlyPositiveException, NumberIsTooLargeException
    {
        return _flddelegate.nextSample(c, k);
    }

    /**
     * @deprecated Method nextInversionDeviate is deprecated
     */

    public double nextInversionDeviate(RealDistribution distribution)
        throws MathIllegalArgumentException
    {
        return distribution.inverseCumulativeProbability(nextUniform(0.0D, 1.0D));
    }

    /**
     * @deprecated Method nextInversionDeviate is deprecated
     */

    public int nextInversionDeviate(IntegerDistribution distribution)
        throws MathIllegalArgumentException
    {
        return distribution.inverseCumulativeProbability(nextUniform(0.0D, 1.0D));
    }

    private static final long serialVersionUID = 0xf74d67a430b7fb0cL;
    private final RandomDataGenerator _flddelegate;
}
