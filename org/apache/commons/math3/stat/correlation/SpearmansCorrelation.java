// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpearmansCorrelation.java

package org.apache.commons.math3.stat.correlation;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.BlockRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.ranking.*;

// Referenced classes of package org.apache.commons.math3.stat.correlation:
//            PearsonsCorrelation

public class SpearmansCorrelation
{

    public SpearmansCorrelation()
    {
        this(((RankingAlgorithm) (new NaturalRanking())));
    }

    public SpearmansCorrelation(RankingAlgorithm rankingAlgorithm)
    {
        data = null;
        this.rankingAlgorithm = rankingAlgorithm;
        rankCorrelation = null;
    }

    public SpearmansCorrelation(RealMatrix dataMatrix)
    {
        this(dataMatrix, ((RankingAlgorithm) (new NaturalRanking())));
    }

    public SpearmansCorrelation(RealMatrix dataMatrix, RankingAlgorithm rankingAlgorithm)
    {
        this.rankingAlgorithm = rankingAlgorithm;
        data = rankTransform(dataMatrix);
        rankCorrelation = new PearsonsCorrelation(data);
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
        RealMatrix matrixCopy = rankTransform(matrix);
        return (new PearsonsCorrelation()).computeCorrelationMatrix(matrixCopy);
    }

    public RealMatrix computeCorrelationMatrix(double matrix[][])
    {
        return computeCorrelationMatrix(((RealMatrix) (new BlockRealMatrix(matrix))));
    }

    public double correlation(double xArray[], double yArray[])
    {
        if(xArray.length != yArray.length)
            throw new DimensionMismatchException(xArray.length, yArray.length);
        if(xArray.length < 2)
            throw new MathIllegalArgumentException(LocalizedFormats.INSUFFICIENT_DIMENSION, new Object[] {
                Integer.valueOf(xArray.length), Integer.valueOf(2)
            });
        double x[] = xArray;
        double y[] = yArray;
        if((rankingAlgorithm instanceof NaturalRanking) && NaNStrategy.REMOVED == ((NaturalRanking)rankingAlgorithm).getNanStrategy())
        {
            Set nanPositions = new HashSet();
            nanPositions.addAll(getNaNPositions(xArray));
            nanPositions.addAll(getNaNPositions(yArray));
            x = removeValues(xArray, nanPositions);
            y = removeValues(yArray, nanPositions);
        }
        return (new PearsonsCorrelation()).correlation(rankingAlgorithm.rank(x), rankingAlgorithm.rank(y));
    }

    private RealMatrix rankTransform(RealMatrix matrix)
    {
        RealMatrix transformed = null;
        if((rankingAlgorithm instanceof NaturalRanking) && ((NaturalRanking)rankingAlgorithm).getNanStrategy() == NaNStrategy.REMOVED)
        {
            Set nanPositions = new HashSet();
            for(int i = 0; i < matrix.getColumnDimension(); i++)
                nanPositions.addAll(getNaNPositions(matrix.getColumn(i)));

            if(!nanPositions.isEmpty())
            {
                transformed = new BlockRealMatrix(matrix.getRowDimension() - nanPositions.size(), matrix.getColumnDimension());
                for(int i = 0; i < transformed.getColumnDimension(); i++)
                    transformed.setColumn(i, removeValues(matrix.getColumn(i), nanPositions));

            }
        }
        if(transformed == null)
            transformed = matrix.copy();
        for(int i = 0; i < transformed.getColumnDimension(); i++)
            transformed.setColumn(i, rankingAlgorithm.rank(transformed.getColumn(i)));

        return transformed;
    }

    private List getNaNPositions(double input[])
    {
        List positions = new ArrayList();
        for(int i = 0; i < input.length; i++)
            if(Double.isNaN(input[i]))
                positions.add(Integer.valueOf(i));

        return positions;
    }

    private double[] removeValues(double input[], Set indices)
    {
        if(indices.isEmpty())
            return input;
        double result[] = new double[input.length - indices.size()];
        int i = 0;
        int j = 0;
        for(; i < input.length; i++)
            if(!indices.contains(Integer.valueOf(i)))
                result[j++] = input[i];

        return result;
    }

    private final RealMatrix data;
    private final RankingAlgorithm rankingAlgorithm;
    private final PearsonsCorrelation rankCorrelation;
}
