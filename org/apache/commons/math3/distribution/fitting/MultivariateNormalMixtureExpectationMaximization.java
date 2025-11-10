// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateNormalMixtureExpectationMaximization.java

package org.apache.commons.math3.distribution.fitting;

import java.util.*;
import org.apache.commons.math3.distribution.MixtureMultivariateNormalDistribution;
import org.apache.commons.math3.distribution.MultivariateNormalDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.stat.correlation.Covariance;
import org.apache.commons.math3.util.*;

public class MultivariateNormalMixtureExpectationMaximization
{
    private static class DataRow
        implements Comparable
    {

        public int compareTo(DataRow other)
        {
            return mean.compareTo(other.mean);
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other instanceof DataRow)
                return MathArrays.equals(row, ((DataRow)other).row);
            else
                return false;
        }

        public int hashCode()
        {
            return Arrays.hashCode(row);
        }

        public double[] getRow()
        {
            return row;
        }

        public volatile int compareTo(Object x0)
        {
            return compareTo((DataRow)x0);
        }

        private final double row[];
        private Double mean;

        DataRow(double data[])
        {
            row = data;
            mean = Double.valueOf(0.0D);
            for(int i = 0; i < data.length; i++)
                mean = Double.valueOf(mean.doubleValue() + data[i]);

            mean = Double.valueOf(mean.doubleValue() / (double)data.length);
        }
    }


    public MultivariateNormalMixtureExpectationMaximization(double data[][])
        throws NotStrictlyPositiveException, DimensionMismatchException, NumberIsTooSmallException
    {
        logLikelihood = 0.0D;
        if(data.length < 1)
            throw new NotStrictlyPositiveException(Integer.valueOf(data.length));
        this.data = new double[data.length][data[0].length];
        for(int i = 0; i < data.length; i++)
        {
            if(data[i].length != data[0].length)
                throw new DimensionMismatchException(data[i].length, data[0].length);
            if(data[i].length < 2)
                throw new NumberIsTooSmallException(LocalizedFormats.NUMBER_TOO_SMALL, Integer.valueOf(data[i].length), Integer.valueOf(2), true);
            this.data[i] = MathArrays.copyOf(data[i], data[i].length);
        }

    }

    public void fit(MixtureMultivariateNormalDistribution initialMixture, int maxIterations, double threshold)
        throws SingularMatrixException, NotStrictlyPositiveException, DimensionMismatchException
    {
        if(maxIterations < 1)
            throw new NotStrictlyPositiveException(Integer.valueOf(maxIterations));
        if(threshold < 4.9406564584124654E-324D)
            throw new NotStrictlyPositiveException(Double.valueOf(threshold));
        int n = data.length;
        int numCols = data[0].length;
        int k = initialMixture.getComponents().size();
        int numMeanColumns = ((MultivariateNormalDistribution)((Pair)initialMixture.getComponents().get(0)).getSecond()).getMeans().length;
        if(numMeanColumns != numCols)
            throw new DimensionMismatchException(numMeanColumns, numCols);
        int numIterations = 0;
        double previousLogLikelihood = 0.0D;
        logLikelihood = (-1.0D / 0.0D);
        double newWeights[];
        double newMeans[][];
        double newCovMatArrays[][][];
        for(fittedModel = new MixtureMultivariateNormalDistribution(initialMixture.getComponents()); numIterations++ <= maxIterations && FastMath.abs(previousLogLikelihood - logLikelihood) > threshold; fittedModel = new MixtureMultivariateNormalDistribution(newWeights, newMeans, newCovMatArrays))
        {
            previousLogLikelihood = logLikelihood;
            double sumLogLikelihood = 0.0D;
            List components = fittedModel.getComponents();
            double weights[] = new double[k];
            MultivariateNormalDistribution mvns[] = new MultivariateNormalDistribution[k];
            for(int j = 0; j < k; j++)
            {
                weights[j] = ((Double)((Pair)components.get(j)).getFirst()).doubleValue();
                mvns[j] = (MultivariateNormalDistribution)((Pair)components.get(j)).getSecond();
            }

            double gamma[][] = new double[n][k];
            double gammaSums[] = new double[k];
            double gammaDataProdSums[][] = new double[k][numCols];
            for(int i = 0; i < n; i++)
            {
                double rowDensity = fittedModel.density(data[i]);
                sumLogLikelihood += FastMath.log(rowDensity);
                for(int j = 0; j < k; j++)
                {
                    gamma[i][j] = (weights[j] * mvns[j].density(data[i])) / rowDensity;
                    gammaSums[j] += gamma[i][j];
                    for(int col = 0; col < numCols; col++)
                        gammaDataProdSums[j][col] += gamma[i][j] * data[i][col];

                }

            }

            logLikelihood = sumLogLikelihood / (double)n;
            newWeights = new double[k];
            newMeans = new double[k][numCols];
            for(int j = 0; j < k; j++)
            {
                newWeights[j] = gammaSums[j] / (double)n;
                for(int col = 0; col < numCols; col++)
                    newMeans[j][col] = gammaDataProdSums[j][col] / gammaSums[j];

            }

            RealMatrix newCovMats[] = new RealMatrix[k];
            for(int j = 0; j < k; j++)
                newCovMats[j] = new Array2DRowRealMatrix(numCols, numCols);

            for(int i = 0; i < n; i++)
            {
                for(int j = 0; j < k; j++)
                {
                    RealMatrix vec = new Array2DRowRealMatrix(MathArrays.ebeSubtract(data[i], newMeans[j]));
                    RealMatrix dataCov = vec.multiply(vec.transpose()).scalarMultiply(gamma[i][j]);
                    newCovMats[j] = newCovMats[j].add(dataCov);
                }

            }

            newCovMatArrays = new double[k][numCols][numCols];
            for(int j = 0; j < k; j++)
            {
                newCovMats[j] = newCovMats[j].scalarMultiply(1.0D / gammaSums[j]);
                newCovMatArrays[j] = newCovMats[j].getData();
            }

        }

        if(FastMath.abs(previousLogLikelihood - logLikelihood) > threshold)
            throw new ConvergenceException();
        else
            return;
    }

    public void fit(MixtureMultivariateNormalDistribution initialMixture)
        throws SingularMatrixException, NotStrictlyPositiveException
    {
        fit(initialMixture, 1000, 1.0000000000000001E-005D);
    }

    public static MixtureMultivariateNormalDistribution estimate(double data[][], int numComponents)
        throws NotStrictlyPositiveException, DimensionMismatchException
    {
        if(data.length < 2)
            throw new NotStrictlyPositiveException(Integer.valueOf(data.length));
        if(numComponents < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(numComponents), Integer.valueOf(2), true);
        if(numComponents > data.length)
            throw new NumberIsTooLargeException(Integer.valueOf(numComponents), Integer.valueOf(data.length), true);
        int numRows = data.length;
        int numCols = data[0].length;
        DataRow sortedData[] = new DataRow[numRows];
        for(int i = 0; i < numRows; i++)
            sortedData[i] = new DataRow(data[i]);

        Arrays.sort(sortedData);
        double weight = 1.0D / (double)numComponents;
        List components = new ArrayList(numComponents);
        for(int binIndex = 0; binIndex < numComponents; binIndex++)
        {
            int minIndex = (binIndex * numRows) / numComponents;
            int maxIndex = ((binIndex + 1) * numRows) / numComponents;
            int numBinRows = maxIndex - minIndex;
            double binData[][] = new double[numBinRows][numCols];
            double columnMeans[] = new double[numCols];
            int i = minIndex;
            for(int iBin = 0; i < maxIndex; iBin++)
            {
                for(int j = 0; j < numCols; j++)
                {
                    double val = sortedData[i].getRow()[j];
                    columnMeans[j] += val;
                    binData[iBin][j] = val;
                }

                i++;
            }

            MathArrays.scaleInPlace(1.0D / (double)numBinRows, columnMeans);
            double covMat[][] = (new Covariance(binData)).getCovarianceMatrix().getData();
            MultivariateNormalDistribution mvn = new MultivariateNormalDistribution(columnMeans, covMat);
            components.add(new Pair(Double.valueOf(weight), mvn));
        }

        return new MixtureMultivariateNormalDistribution(components);
    }

    public double getLogLikelihood()
    {
        return logLikelihood;
    }

    public MixtureMultivariateNormalDistribution getFittedModel()
    {
        return new MixtureMultivariateNormalDistribution(fittedModel.getComponents());
    }

    private static final int DEFAULT_MAX_ITERATIONS = 1000;
    private static final double DEFAULT_THRESHOLD = 1.0000000000000001E-005D;
    private final double data[][];
    private MixtureMultivariateNormalDistribution fittedModel;
    private double logLikelihood;
}
