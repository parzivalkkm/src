// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MannWhitneyUTest.java

package org.apache.commons.math3.stat.inference;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.stat.ranking.*;
import org.apache.commons.math3.util.FastMath;

public class MannWhitneyUTest
{

    public MannWhitneyUTest()
    {
        naturalRanking = new NaturalRanking(NaNStrategy.FIXED, TiesStrategy.AVERAGE);
    }

    public MannWhitneyUTest(NaNStrategy nanStrategy, TiesStrategy tiesStrategy)
    {
        naturalRanking = new NaturalRanking(nanStrategy, tiesStrategy);
    }

    private void ensureDataConformance(double x[], double y[])
        throws NullArgumentException, NoDataException
    {
        if(x == null || y == null)
            throw new NullArgumentException();
        if(x.length == 0 || y.length == 0)
            throw new NoDataException();
        else
            return;
    }

    private double[] concatenateSamples(double x[], double y[])
    {
        double z[] = new double[x.length + y.length];
        System.arraycopy(x, 0, z, 0, x.length);
        System.arraycopy(y, 0, z, x.length, y.length);
        return z;
    }

    public double mannWhitneyU(double x[], double y[])
        throws NullArgumentException, NoDataException
    {
        ensureDataConformance(x, y);
        double z[] = concatenateSamples(x, y);
        double ranks[] = naturalRanking.rank(z);
        double sumRankX = 0.0D;
        for(int i = 0; i < x.length; i++)
            sumRankX += ranks[i];

        double U1 = sumRankX - (double)(((long)x.length * (long)(x.length + 1)) / 2L);
        double U2 = (double)((long)x.length * (long)y.length) - U1;
        return FastMath.max(U1, U2);
    }

    private double calculateAsymptoticPValue(double Umin, int n1, int n2)
        throws ConvergenceException, MaxCountExceededException
    {
        long n1n2prod = (long)n1 * (long)n2;
        double EU = (double)n1n2prod / 2D;
        double VarU = (double)(n1n2prod * (long)(n1 + n2 + 1)) / 12D;
        double z = (Umin - EU) / FastMath.sqrt(VarU);
        NormalDistribution standardNormal = new NormalDistribution(null, 0.0D, 1.0D);
        return 2D * standardNormal.cumulativeProbability(z);
    }

    public double mannWhitneyUTest(double x[], double y[])
        throws NullArgumentException, NoDataException, ConvergenceException, MaxCountExceededException
    {
        ensureDataConformance(x, y);
        double Umax = mannWhitneyU(x, y);
        double Umin = (double)((long)x.length * (long)y.length) - Umax;
        return calculateAsymptoticPValue(Umin, x.length, y.length);
    }

    private NaturalRanking naturalRanking;
}
