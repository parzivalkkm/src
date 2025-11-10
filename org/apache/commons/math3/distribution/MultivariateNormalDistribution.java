// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateNormalDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractMultivariateRealDistribution

public class MultivariateNormalDistribution extends AbstractMultivariateRealDistribution
{

    public MultivariateNormalDistribution(double means[], double covariances[][])
        throws SingularMatrixException, DimensionMismatchException, NonPositiveDefiniteMatrixException
    {
        this(((RandomGenerator) (new Well19937c())), means, covariances);
    }

    public MultivariateNormalDistribution(RandomGenerator rng, double means[], double covariances[][])
        throws SingularMatrixException, DimensionMismatchException, NonPositiveDefiniteMatrixException
    {
        super(rng, means.length);
        int dim = means.length;
        if(covariances.length != dim)
            throw new DimensionMismatchException(covariances.length, dim);
        for(int i = 0; i < dim; i++)
            if(dim != covariances[i].length)
                throw new DimensionMismatchException(covariances[i].length, dim);

        this.means = MathArrays.copyOf(means);
        covarianceMatrix = new Array2DRowRealMatrix(covariances);
        EigenDecomposition covMatDec = new EigenDecomposition(covarianceMatrix);
        covarianceMatrixInverse = covMatDec.getSolver().getInverse();
        covarianceMatrixDeterminant = covMatDec.getDeterminant();
        double covMatEigenvalues[] = covMatDec.getRealEigenvalues();
        for(int i = 0; i < covMatEigenvalues.length; i++)
            if(covMatEigenvalues[i] < 0.0D)
                throw new NonPositiveDefiniteMatrixException(covMatEigenvalues[i], i, 0.0D);

        Array2DRowRealMatrix covMatEigenvectors = new Array2DRowRealMatrix(dim, dim);
        for(int v = 0; v < dim; v++)
        {
            double evec[] = covMatDec.getEigenvector(v).toArray();
            covMatEigenvectors.setColumn(v, evec);
        }

        RealMatrix tmpMatrix = covMatEigenvectors.transpose();
        for(int row = 0; row < dim; row++)
        {
            double factor = FastMath.sqrt(covMatEigenvalues[row]);
            for(int col = 0; col < dim; col++)
                tmpMatrix.multiplyEntry(row, col, factor);

        }

        samplingMatrix = covMatEigenvectors.multiply(tmpMatrix);
    }

    public double[] getMeans()
    {
        return MathArrays.copyOf(means);
    }

    public RealMatrix getCovariances()
    {
        return covarianceMatrix.copy();
    }

    public double density(double vals[])
        throws DimensionMismatchException
    {
        int dim = getDimension();
        if(vals.length != dim)
            throw new DimensionMismatchException(vals.length, dim);
        else
            return FastMath.pow(6.2831853071795862D, -0.5D * (double)dim) * FastMath.pow(covarianceMatrixDeterminant, -0.5D) * getExponentTerm(vals);
    }

    public double[] getStandardDeviations()
    {
        int dim = getDimension();
        double std[] = new double[dim];
        double s[][] = covarianceMatrix.getData();
        for(int i = 0; i < dim; i++)
            std[i] = FastMath.sqrt(s[i][i]);

        return std;
    }

    public double[] sample()
    {
        int dim = getDimension();
        double normalVals[] = new double[dim];
        for(int i = 0; i < dim; i++)
            normalVals[i] = random.nextGaussian();

        double vals[] = samplingMatrix.operate(normalVals);
        for(int i = 0; i < dim; i++)
            vals[i] += means[i];

        return vals;
    }

    private double getExponentTerm(double values[])
    {
        double centered[] = new double[values.length];
        for(int i = 0; i < centered.length; i++)
            centered[i] = values[i] - getMeans()[i];

        double preMultiplied[] = covarianceMatrixInverse.preMultiply(centered);
        double sum = 0.0D;
        for(int i = 0; i < preMultiplied.length; i++)
            sum += preMultiplied[i] * centered[i];

        return FastMath.exp(-0.5D * sum);
    }

    private final double means[];
    private final RealMatrix covarianceMatrix;
    private final RealMatrix covarianceMatrixInverse;
    private final double covarianceMatrixDeterminant;
    private final RealMatrix samplingMatrix;
}
