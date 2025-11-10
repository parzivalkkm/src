// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularValueDecompositionImpl.java

package org.apache.commons.math.linear;

import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.linear:
//            EigenDecompositionImpl, Array2DRowRealMatrix, SingularValueDecomposition, InvalidMatrixException, 
//            RealMatrix, EigenDecomposition, RealVector, MatrixUtils, 
//            DecompositionSolver, DefaultRealMatrixPreservingVisitor

public class SingularValueDecompositionImpl
    implements SingularValueDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public double[] solve(double b[])
            throws IllegalArgumentException
        {
            return pseudoInverse.operate(b);
        }

        public RealVector solve(RealVector b)
            throws IllegalArgumentException
        {
            return pseudoInverse.operate(b);
        }

        public RealMatrix solve(RealMatrix b)
            throws IllegalArgumentException
        {
            return pseudoInverse.multiply(b);
        }

        public boolean isNonSingular()
        {
            return nonSingular;
        }

        public RealMatrix getInverse()
        {
            return pseudoInverse;
        }

        private final RealMatrix pseudoInverse;
        private boolean nonSingular;

        private Solver(double singularValues[], RealMatrix uT, RealMatrix v, boolean nonSingular)
        {
            double suT[][] = uT.getData();
            for(int i = 0; i < singularValues.length; i++)
            {
                double a;
                if(singularValues[i] > 0.0D)
                    a = 1.0D / singularValues[i];
                else
                    a = 0.0D;
                double suTi[] = suT[i];
                for(int j = 0; j < suTi.length; j++)
                    suTi[j] *= a;

            }

            pseudoInverse = v.multiply(new Array2DRowRealMatrix(suT, false));
            this.nonSingular = nonSingular;
        }

    }


    public SingularValueDecompositionImpl(RealMatrix matrix)
        throws InvalidMatrixException
    {
        m = matrix.getRowDimension();
        n = matrix.getColumnDimension();
        cachedU = null;
        cachedS = null;
        cachedV = null;
        cachedVt = null;
        double localcopy[][] = matrix.getData();
        double matATA[][] = new double[n][n];
        for(int i = 0; i < n; i++)
        {
            for(int j = i; j < n; j++)
            {
                matATA[i][j] = 0.0D;
                for(int k = 0; k < m; k++)
                    matATA[i][j] += localcopy[k][i] * localcopy[k][j];

                matATA[j][i] = matATA[i][j];
            }

        }

        double matAAT[][] = new double[m][m];
        for(int i = 0; i < m; i++)
        {
            for(int j = i; j < m; j++)
            {
                matAAT[i][j] = 0.0D;
                for(int k = 0; k < n; k++)
                    matAAT[i][j] += localcopy[i][k] * localcopy[j][k];

                matAAT[j][i] = matAAT[i][j];
            }

        }

        int p;
        if(m >= n)
        {
            p = n;
            eigenDecomposition = new EigenDecompositionImpl(new Array2DRowRealMatrix(matATA), 1.0D);
            singularValues = eigenDecomposition.getRealEigenvalues();
            cachedV = eigenDecomposition.getV();
            eigenDecomposition = new EigenDecompositionImpl(new Array2DRowRealMatrix(matAAT), 1.0D);
            cachedU = eigenDecomposition.getV().getSubMatrix(0, m - 1, 0, p - 1);
        } else
        {
            p = m;
            eigenDecomposition = new EigenDecompositionImpl(new Array2DRowRealMatrix(matAAT), 1.0D);
            singularValues = eigenDecomposition.getRealEigenvalues();
            cachedU = eigenDecomposition.getV();
            eigenDecomposition = new EigenDecompositionImpl(new Array2DRowRealMatrix(matATA), 1.0D);
            cachedV = eigenDecomposition.getV().getSubMatrix(0, n - 1, 0, p - 1);
        }
        for(int i = 0; i < p; i++)
            singularValues[i] = Math.sqrt(Math.abs(singularValues[i]));

        for(int i = 0; i < p; i++)
        {
            RealVector tmp = cachedU.getColumnVector(i);
            double product = matrix.operate(cachedV.getColumnVector(i)).dotProduct(tmp);
            if(product < 0.0D)
                cachedU.setColumnVector(i, tmp.mapMultiply(-1D));
        }

    }

    public RealMatrix getU()
        throws InvalidMatrixException
    {
        return cachedU;
    }

    public RealMatrix getUT()
        throws InvalidMatrixException
    {
        if(cachedUt == null)
            cachedUt = getU().transpose();
        return cachedUt;
    }

    public RealMatrix getS()
        throws InvalidMatrixException
    {
        if(cachedS == null)
            cachedS = MatrixUtils.createRealDiagonalMatrix(singularValues);
        return cachedS;
    }

    public double[] getSingularValues()
        throws InvalidMatrixException
    {
        return (double[])singularValues.clone();
    }

    public RealMatrix getV()
        throws InvalidMatrixException
    {
        return cachedV;
    }

    public RealMatrix getVT()
        throws InvalidMatrixException
    {
        if(cachedVt == null)
            cachedVt = getV().transpose();
        return cachedVt;
    }

    public RealMatrix getCovariance(double minSingularValue)
    {
        int p = singularValues.length;
        int dimension;
        for(dimension = 0; dimension < p && singularValues[dimension] >= minSingularValue; dimension++);
        if(dimension == 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("cutoff singular value is {0}, should be at most {1}", new Object[] {
                Double.valueOf(minSingularValue), Double.valueOf(singularValues[0])
            });
        } else
        {
            final double data[][] = new double[dimension][p];
            getVT().walkInOptimizedOrder(new DefaultRealMatrixPreservingVisitor() {

                public void visit(int row, int column, double value)
                {
                    data[row][column] = value / singularValues[row];
                }

                final double val$data[][];
                final SingularValueDecompositionImpl this$0;

            
            {
                this$0 = SingularValueDecompositionImpl.this;
                data = ad;
                super();
            }
            }
, 0, dimension - 1, 0, p - 1);
            RealMatrix jv = new Array2DRowRealMatrix(data, false);
            return jv.transpose().multiply(jv);
        }
    }

    public double getNorm()
        throws InvalidMatrixException
    {
        return singularValues[0];
    }

    public double getConditionNumber()
        throws InvalidMatrixException
    {
        return singularValues[0] / singularValues[singularValues.length - 1];
    }

    public int getRank()
        throws IllegalStateException
    {
        double threshold = (double)Math.max(m, n) * Math.ulp(singularValues[0]);
        for(int i = singularValues.length - 1; i >= 0; i--)
            if(singularValues[i] > threshold)
                return i + 1;

        return 0;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(singularValues, getUT(), getV(), getRank() == Math.max(m, n));
    }

    private int m;
    private int n;
    private EigenDecomposition eigenDecomposition;
    private double singularValues[];
    private RealMatrix cachedU;
    private RealMatrix cachedUt;
    private RealMatrix cachedS;
    private RealMatrix cachedV;
    private RealMatrix cachedVt;

}
