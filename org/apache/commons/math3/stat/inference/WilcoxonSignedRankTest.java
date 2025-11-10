// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WilcoxonSignedRankTest.java

package org.apache.commons.math3.stat.inference;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.stat.ranking.*;
import org.apache.commons.math3.util.FastMath;

public class WilcoxonSignedRankTest
{

    public WilcoxonSignedRankTest()
    {
        naturalRanking = new NaturalRanking(NaNStrategy.FIXED, TiesStrategy.AVERAGE);
    }

    public WilcoxonSignedRankTest(NaNStrategy nanStrategy, TiesStrategy tiesStrategy)
    {
        naturalRanking = new NaturalRanking(nanStrategy, tiesStrategy);
    }

    private void ensureDataConformance(double x[], double y[])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        if(x == null || y == null)
            throw new NullArgumentException();
        if(x.length == 0 || y.length == 0)
            throw new NoDataException();
        if(y.length != x.length)
            throw new DimensionMismatchException(y.length, x.length);
        else
            return;
    }

    private double[] calculateDifferences(double x[], double y[])
    {
        double z[] = new double[x.length];
        for(int i = 0; i < x.length; i++)
            z[i] = y[i] - x[i];

        return z;
    }

    private double[] calculateAbsoluteDifferences(double z[])
        throws NullArgumentException, NoDataException
    {
        if(z == null)
            throw new NullArgumentException();
        if(z.length == 0)
            throw new NoDataException();
        double zAbs[] = new double[z.length];
        for(int i = 0; i < z.length; i++)
            zAbs[i] = FastMath.abs(z[i]);

        return zAbs;
    }

    public double wilcoxonSignedRank(double x[], double y[])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        ensureDataConformance(x, y);
        double z[] = calculateDifferences(x, y);
        double zAbs[] = calculateAbsoluteDifferences(z);
        double ranks[] = naturalRanking.rank(zAbs);
        double Wplus = 0.0D;
        for(int i = 0; i < z.length; i++)
            if(z[i] > 0.0D)
                Wplus += ranks[i];

        int N = x.length;
        double Wminus = (double)(N * (N + 1)) / 2D - Wplus;
        return FastMath.max(Wplus, Wminus);
    }

    private double calculateExactPValue(double Wmax, int N)
    {
        int m = 1 << N;
        int largerRankSums = 0;
        for(int i = 0; i < m; i++)
        {
            int rankSum = 0;
            for(int j = 0; j < N; j++)
                if((i >> j & 1) == 1)
                    rankSum += j + 1;

            if((double)rankSum >= Wmax)
                largerRankSums++;
        }

        return (2D * (double)largerRankSums) / (double)m;
    }

    private double calculateAsymptoticPValue(double Wmin, int N)
    {
        double ES = (double)(N * (N + 1)) / 4D;
        double VarS = ES * ((double)(2 * N + 1) / 6D);
        double z = (Wmin - ES - 0.5D) / FastMath.sqrt(VarS);
        NormalDistribution standardNormal = new NormalDistribution(null, 0.0D, 1.0D);
        return 2D * standardNormal.cumulativeProbability(z);
    }

    public double wilcoxonSignedRankTest(double x[], double y[], boolean exactPValue)
        throws NullArgumentException, NoDataException, DimensionMismatchException, NumberIsTooLargeException, ConvergenceException, MaxCountExceededException
    {
        ensureDataConformance(x, y);
        int N = x.length;
        double Wmax = wilcoxonSignedRank(x, y);
        if(exactPValue && N > 30)
            throw new NumberIsTooLargeException(Integer.valueOf(N), Integer.valueOf(30), true);
        if(exactPValue)
        {
            return calculateExactPValue(Wmax, N);
        } else
        {
            double Wmin = (double)(N * (N + 1)) / 2D - Wmax;
            return calculateAsymptoticPValue(Wmin, N);
        }
    }

    private NaturalRanking naturalRanking;
}
