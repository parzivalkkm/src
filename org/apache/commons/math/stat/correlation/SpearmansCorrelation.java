// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpearmansCorrelation.java

package org.apache.commons.math.stat.correlation;

import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.linear.BlockRealMatrix;
import org.apache.commons.math.linear.RealMatrix;
import org.apache.commons.math.stat.ranking.NaturalRanking;
import org.apache.commons.math.stat.ranking.RankingAlgorithm;

// Referenced classes of package org.apache.commons.math.stat.correlation:
//            PearsonsCorrelation

public class SpearmansCorrelation
{

    public SpearmansCorrelation(RealMatrix dataMatrix, RankingAlgorithm rankingAlgorithm)
    {
        data = dataMatrix.copy();
        this.rankingAlgorithm = rankingAlgorithm;
        rankTransform(data);
        rankCorrelation = new PearsonsCorrelation(data);
    }

    public SpearmansCorrelation(RealMatrix dataMatrix)
    {
        this(dataMatrix, ((RankingAlgorithm) (new NaturalRanking())));
    }

    public SpearmansCorrelation()
    {
        data = null;
        rankingAlgorithm = new NaturalRanking();
        rankCorrelation = null;
    }

    public RealMatrix getCorrelationMatrix()
    {
        return rankCorrelation.getCorrelationMatrix();
    }

    public PearsonsCorrelation getRankCorrelation()
    {
        return rankCorrelation;
    }

    public RealMatrix computeCorrelationMatrix(RealMatrix matrix)
    {
        RealMatrix matrixCopy = matrix.copy();
        rankTransform(matrixCopy);
        return (new PearsonsCorrelation()).computeCorrelationMatrix(matrixCopy);
    }

    public RealMatrix computeCorrelationMatrix(double matrix[][])
    {
        return computeCorrelationMatrix(((RealMatrix) (new BlockRealMatrix(matrix))));
    }

    public double correlation(double xArray[], double yArray[])
        throws IllegalArgumentException
    {
        if(xArray.length == yArray.length && xArray.length > 1)
            return (new PearsonsCorrelation()).correlation(rankingAlgorithm.rank(xArray), rankingAlgorithm.rank(yArray));
        else
            throw MathRuntimeException.createIllegalArgumentException("invalid array dimensions. xArray has size {0}; yArray has {1} elements", new Object[] {
                Integer.valueOf(xArray.length), Integer.valueOf(yArray.length)
            });
    }

    private void rankTransform(RealMatrix matrix)
    {
        for(int i = 0; i < matrix.getColumnDimension(); i++)
            matrix.setColumn(i, rankingAlgorithm.rank(matrix.getColumn(i)));

    }

    private final RealMatrix data;
    private final RankingAlgorithm rankingAlgorithm;
    private final PearsonsCorrelation rankCorrelation;
}
