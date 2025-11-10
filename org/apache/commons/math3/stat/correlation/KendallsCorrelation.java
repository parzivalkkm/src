// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KendallsCorrelation.java

package org.apache.commons.math3.stat.correlation;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Pair;

public class KendallsCorrelation
{

    public KendallsCorrelation()
    {
        correlationMatrix = null;
    }

    public KendallsCorrelation(double data[][])
    {
        this(MatrixUtils.createRealMatrix(data));
    }

    public KendallsCorrelation(RealMatrix matrix)
    {
        correlationMatrix = computeCorrelationMatrix(matrix);
    }

    public RealMatrix getCorrelationMatrix()
    {
        return correlationMatrix;
    }

    public RealMatrix computeCorrelationMatrix(RealMatrix matrix)
    {
        int nVars = matrix.getColumnDimension();
        RealMatrix outMatrix = new BlockRealMatrix(nVars, nVars);
        for(int i = 0; i < nVars; i++)
        {
            for(int j = 0; j < i; j++)
            {
                double corr = correlation(matrix.getColumn(i), matrix.getColumn(j));
                outMatrix.setEntry(i, j, corr);
                outMatrix.setEntry(j, i, corr);
            }

            outMatrix.setEntry(i, i, 1.0D);
        }

        return outMatrix;
    }

    public RealMatrix computeCorrelationMatrix(double matrix[][])
    {
        return computeCorrelationMatrix(((RealMatrix) (new BlockRealMatrix(matrix))));
    }

    public double correlation(double xArray[], double yArray[])
        throws DimensionMismatchException
    {
        if(xArray.length != yArray.length)
            throw new DimensionMismatchException(xArray.length, yArray.length);
        int n = xArray.length;
        long numPairs = sum(n - 1);
        Pair pairs[] = new Pair[n];
        for(int i = 0; i < n; i++)
            pairs[i] = new Pair(Double.valueOf(xArray[i]), Double.valueOf(yArray[i]));

        Arrays.sort(pairs, new Comparator() {

            public int compare(Pair pair1, Pair pair2)
            {
                int compareFirst = ((Double)pair1.getFirst()).compareTo((Double)pair2.getFirst());
                return compareFirst == 0 ? ((Double)pair1.getSecond()).compareTo((Double)pair2.getSecond()) : compareFirst;
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Pair)x0, (Pair)x1);
            }

            final KendallsCorrelation this$0;

            
            {
                this$0 = KendallsCorrelation.this;
                super();
            }
        }
);
        long tiedXPairs = 0L;
        long tiedXYPairs = 0L;
        long consecutiveXTies = 1L;
        long consecutiveXYTies = 1L;
        Pair prev = pairs[0];
        for(int i = 1; i < n; i++)
        {
            Pair curr = pairs[i];
            if(((Double)curr.getFirst()).equals(prev.getFirst()))
            {
                consecutiveXTies++;
                if(((Double)curr.getSecond()).equals(prev.getSecond()))
                {
                    consecutiveXYTies++;
                } else
                {
                    tiedXYPairs += sum(consecutiveXYTies - 1L);
                    consecutiveXYTies = 1L;
                }
            } else
            {
                tiedXPairs += sum(consecutiveXTies - 1L);
                consecutiveXTies = 1L;
                tiedXYPairs += sum(consecutiveXYTies - 1L);
                consecutiveXYTies = 1L;
            }
            prev = curr;
        }

        tiedXPairs += sum(consecutiveXTies - 1L);
        tiedXYPairs += sum(consecutiveXYTies - 1L);
        int swaps = 0;
        Pair pairsDestination[] = new Pair[n];
        for(int segmentSize = 1; segmentSize < n; segmentSize <<= 1)
        {
            for(int offset = 0; offset < n; offset += 2 * segmentSize)
            {
                int i = offset;
                int iEnd = FastMath.min(i + segmentSize, n);
                int j = iEnd;
                int jEnd = FastMath.min(j + segmentSize, n);
                for(int copyLocation = offset; i < iEnd || j < jEnd; copyLocation++)
                    if(i < iEnd)
                    {
                        if(j < jEnd)
                        {
                            if(((Double)pairs[i].getSecond()).compareTo((Double)pairs[j].getSecond()) <= 0)
                            {
                                pairsDestination[copyLocation] = pairs[i];
                                i++;
                            } else
                            {
                                pairsDestination[copyLocation] = pairs[j];
                                j++;
                                swaps += iEnd - i;
                            }
                        } else
                        {
                            pairsDestination[copyLocation] = pairs[i];
                            i++;
                        }
                    } else
                    {
                        pairsDestination[copyLocation] = pairs[j];
                        j++;
                    }

            }

            Pair pairsTemp[] = pairs;
            pairs = pairsDestination;
            pairsDestination = pairsTemp;
        }

        long tiedYPairs = 0L;
        long consecutiveYTies = 1L;
        prev = pairs[0];
        for(int i = 1; i < n; i++)
        {
            Pair curr = pairs[i];
            if(((Double)curr.getSecond()).equals(prev.getSecond()))
            {
                consecutiveYTies++;
            } else
            {
                tiedYPairs += sum(consecutiveYTies - 1L);
                consecutiveYTies = 1L;
            }
            prev = curr;
        }

        tiedYPairs += sum(consecutiveYTies - 1L);
        long concordantMinusDiscordant = ((numPairs - tiedXPairs - tiedYPairs) + tiedXYPairs) - (long)(2 * swaps);
        double nonTiedPairsMultiplied = (double)(numPairs - tiedXPairs) * (double)(numPairs - tiedYPairs);
        return (double)concordantMinusDiscordant / FastMath.sqrt(nonTiedPairsMultiplied);
    }

    private static long sum(long n)
    {
        return (n * (n + 1L)) / 2L;
    }

    private final RealMatrix correlationMatrix;
}
