// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomDataGenerator.java

package org.apache.commons.math3.random;

import java.io.Serializable;
import java.security.*;
import java.util.Collection;
import org.apache.commons.math3.distribution.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.random:
//            Well19937c, RandomData, RandomGenerator, RandomGeneratorFactory

public class RandomDataGenerator
    implements RandomData, Serializable
{

    public RandomDataGenerator()
    {
        rand = null;
        secRand = null;
    }

    public RandomDataGenerator(RandomGenerator rand)
    {
        this.rand = null;
        secRand = null;
        this.rand = rand;
    }

    public String nextHexString(int len)
        throws NotStrictlyPositiveException
    {
        if(len <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.LENGTH, Integer.valueOf(len));
        RandomGenerator ran = getRandomGenerator();
        StringBuilder outBuffer = new StringBuilder();
        byte randomBytes[] = new byte[len / 2 + 1];
        ran.nextBytes(randomBytes);
        for(int i = 0; i < randomBytes.length; i++)
        {
            Integer c = Integer.valueOf(randomBytes[i]);
            String hex = Integer.toHexString(c.intValue() + 128);
            if(hex.length() == 1)
                hex = (new StringBuilder()).append("0").append(hex).toString();
            outBuffer.append(hex);
        }

        return outBuffer.toString().substring(0, len);
    }

    public int nextInt(int lower, int upper)
        throws NumberIsTooLargeException
    {
        return (new UniformIntegerDistribution(getRandomGenerator(), lower, upper)).sample();
    }

    public long nextLong(long lower, long upper)
        throws NumberIsTooLargeException
    {
        if(lower >= upper)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Long.valueOf(lower), Long.valueOf(upper), false);
        long max = (upper - lower) + 1L;
        if(max <= 0L)
        {
            RandomGenerator rng = getRandomGenerator();
            long r;
            do
                r = rng.nextLong();
            while(r < lower || r > upper);
            return r;
        }
        if(max < 0x7fffffffL)
            return lower + (long)getRandomGenerator().nextInt((int)max);
        else
            return lower + nextLong(getRandomGenerator(), max);
    }

    private static long nextLong(RandomGenerator rng, long n)
        throws IllegalArgumentException
    {
        if(n > 0L)
        {
            byte byteArray[] = new byte[8];
            long bits;
            long val;
            do
            {
                rng.nextBytes(byteArray);
                bits = 0L;
                byte arr$[] = byteArray;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    byte b = arr$[i$];
                    bits = bits << 8 | (long)b & 255L;
                }

                bits &= 0x7fffffffffffffffL;
                val = bits % n;
            } while((bits - val) + (n - 1L) < 0L);
            return val;
        } else
        {
            throw new NotStrictlyPositiveException(Long.valueOf(n));
        }
    }

    public String nextSecureHexString(int len)
        throws NotStrictlyPositiveException
    {
        if(len <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.LENGTH, Integer.valueOf(len));
        RandomGenerator secRan = getSecRan();
        MessageDigest alg = null;
        try
        {
            alg = MessageDigest.getInstance("SHA-1");
        }
        catch(NoSuchAlgorithmException ex)
        {
            throw new MathInternalError(ex);
        }
        alg.reset();
        int numIter = len / 40 + 1;
        StringBuilder outBuffer = new StringBuilder();
        for(int iter = 1; iter < numIter + 1; iter++)
        {
            byte randomBytes[] = new byte[40];
            secRan.nextBytes(randomBytes);
            alg.update(randomBytes);
            byte hash[] = alg.digest();
            for(int i = 0; i < hash.length; i++)
            {
                Integer c = Integer.valueOf(hash[i]);
                String hex = Integer.toHexString(c.intValue() + 128);
                if(hex.length() == 1)
                    hex = (new StringBuilder()).append("0").append(hex).toString();
                outBuffer.append(hex);
            }

        }

        return outBuffer.toString().substring(0, len);
    }

    public int nextSecureInt(int lower, int upper)
        throws NumberIsTooLargeException
    {
        return (new UniformIntegerDistribution(getSecRan(), lower, upper)).sample();
    }

    public long nextSecureLong(long lower, long upper)
        throws NumberIsTooLargeException
    {
        if(lower >= upper)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Long.valueOf(lower), Long.valueOf(upper), false);
        RandomGenerator rng = getSecRan();
        long max = (upper - lower) + 1L;
        if(max <= 0L)
        {
            long r;
            do
                r = rng.nextLong();
            while(r < lower || r > upper);
            return r;
        }
        if(max < 0x7fffffffL)
            return lower + (long)rng.nextInt((int)max);
        else
            return lower + nextLong(rng, max);
    }

    public long nextPoisson(double mean)
        throws NotStrictlyPositiveException
    {
        return (long)(new PoissonDistribution(getRandomGenerator(), mean, 9.9999999999999998E-013D, 0x989680)).sample();
    }

    public double nextGaussian(double mu, double sigma)
        throws NotStrictlyPositiveException
    {
        if(sigma <= 0.0D)
            throw new NotStrictlyPositiveException(LocalizedFormats.STANDARD_DEVIATION, Double.valueOf(sigma));
        else
            return sigma * getRandomGenerator().nextGaussian() + mu;
    }

    public double nextExponential(double mean)
        throws NotStrictlyPositiveException
    {
        return (new ExponentialDistribution(getRandomGenerator(), mean, 1.0000000000000001E-009D)).sample();
    }

    public double nextGamma(double shape, double scale)
        throws NotStrictlyPositiveException
    {
        return (new GammaDistribution(getRandomGenerator(), shape, scale, 1.0000000000000001E-009D)).sample();
    }

    public int nextHypergeometric(int populationSize, int numberOfSuccesses, int sampleSize)
        throws NotPositiveException, NotStrictlyPositiveException, NumberIsTooLargeException
    {
        return (new HypergeometricDistribution(getRandomGenerator(), populationSize, numberOfSuccesses, sampleSize)).sample();
    }

    public int nextPascal(int r, double p)
        throws NotStrictlyPositiveException, OutOfRangeException
    {
        return (new PascalDistribution(getRandomGenerator(), r, p)).sample();
    }

    public double nextT(double df)
        throws NotStrictlyPositiveException
    {
        return (new TDistribution(getRandomGenerator(), df, 1.0000000000000001E-009D)).sample();
    }

    public double nextWeibull(double shape, double scale)
        throws NotStrictlyPositiveException
    {
        return (new WeibullDistribution(getRandomGenerator(), shape, scale, 1.0000000000000001E-009D)).sample();
    }

    public int nextZipf(int numberOfElements, double exponent)
        throws NotStrictlyPositiveException
    {
        return (new ZipfDistribution(getRandomGenerator(), numberOfElements, exponent)).sample();
    }

    public double nextBeta(double alpha, double beta)
    {
        return (new BetaDistribution(getRandomGenerator(), alpha, beta, 1.0000000000000001E-009D)).sample();
    }

    public int nextBinomial(int numberOfTrials, double probabilityOfSuccess)
    {
        return (new BinomialDistribution(getRandomGenerator(), numberOfTrials, probabilityOfSuccess)).sample();
    }

    public double nextCauchy(double median, double scale)
    {
        return (new CauchyDistribution(getRandomGenerator(), median, scale, 1.0000000000000001E-009D)).sample();
    }

    public double nextChiSquare(double df)
    {
        return (new ChiSquaredDistribution(getRandomGenerator(), df, 1.0000000000000001E-009D)).sample();
    }

    public double nextF(double numeratorDf, double denominatorDf)
        throws NotStrictlyPositiveException
    {
        return (new FDistribution(getRandomGenerator(), numeratorDf, denominatorDf, 1.0000000000000001E-009D)).sample();
    }

    public double nextUniform(double lower, double upper)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException
    {
        return nextUniform(lower, upper, false);
    }

    public double nextUniform(double lower, double upper, boolean lowerInclusive)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException
    {
        if(lower >= upper)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Double.valueOf(lower), Double.valueOf(upper), false);
        if(Double.isInfinite(lower))
            throw new NotFiniteNumberException(LocalizedFormats.INFINITE_BOUND, Double.valueOf(lower), new Object[0]);
        if(Double.isInfinite(upper))
            throw new NotFiniteNumberException(LocalizedFormats.INFINITE_BOUND, Double.valueOf(upper), new Object[0]);
        if(Double.isNaN(lower) || Double.isNaN(upper))
            throw new NotANumberException();
        RandomGenerator generator = getRandomGenerator();
        double u;
        for(u = generator.nextDouble(); !lowerInclusive && u <= 0.0D; u = generator.nextDouble());
        return u * upper + (1.0D - u) * lower;
    }

    public int[] nextPermutation(int n, int k)
        throws NumberIsTooLargeException, NotStrictlyPositiveException
    {
        if(k > n)
            throw new NumberIsTooLargeException(LocalizedFormats.PERMUTATION_EXCEEDS_N, Integer.valueOf(k), Integer.valueOf(n), true);
        if(k <= 0)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.PERMUTATION_SIZE, Integer.valueOf(k));
        } else
        {
            int index[] = MathArrays.natural(n);
            MathArrays.shuffle(index, getRandomGenerator());
            return MathArrays.copyOf(index, k);
        }
    }

    public Object[] nextSample(Collection c, int k)
        throws NumberIsTooLargeException, NotStrictlyPositiveException
    {
        int len = c.size();
        if(k > len)
            throw new NumberIsTooLargeException(LocalizedFormats.SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE, Integer.valueOf(k), Integer.valueOf(len), true);
        if(k <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(k));
        Object objects[] = c.toArray();
        int index[] = nextPermutation(len, k);
        Object result[] = new Object[k];
        for(int i = 0; i < k; i++)
            result[i] = objects[index[i]];

        return result;
    }

    public void reSeed(long seed)
    {
        getRandomGenerator().setSeed(seed);
    }

    public void reSeedSecure()
    {
        getSecRan().setSeed(System.currentTimeMillis());
    }

    public void reSeedSecure(long seed)
    {
        getSecRan().setSeed(seed);
    }

    public void reSeed()
    {
        getRandomGenerator().setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
    }

    public void setSecureAlgorithm(String algorithm, String provider)
        throws NoSuchAlgorithmException, NoSuchProviderException
    {
        secRand = RandomGeneratorFactory.createRandomGenerator(SecureRandom.getInstance(algorithm, provider));
    }

    public RandomGenerator getRandomGenerator()
    {
        if(rand == null)
            initRan();
        return rand;
    }

    private void initRan()
    {
        rand = new Well19937c(System.currentTimeMillis() + (long)System.identityHashCode(this));
    }

    private RandomGenerator getSecRan()
    {
        if(secRand == null)
        {
            secRand = RandomGeneratorFactory.createRandomGenerator(new SecureRandom());
            secRand.setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
        }
        return secRand;
    }

    private static final long serialVersionUID = 0xf74d67a430b7fb0cL;
    private RandomGenerator rand;
    private RandomGenerator secRand;
}
