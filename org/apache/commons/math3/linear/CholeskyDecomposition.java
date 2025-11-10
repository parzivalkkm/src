// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CholeskyDecomposition.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareMatrixException, NonSymmetricMatrixException, NonPositiveDefiniteMatrixException, RealMatrix, 
//            MatrixUtils, DecompositionSolver, ArrayRealVector, Array2DRowRealMatrix, 
//            RealVector

public class CholeskyDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public boolean isNonSingular()
        {
            return true;
        }

        public RealVector solve(RealVector b)
        {
            int m = lTData.length;
            if(b.getDimension() != m)
                throw new DimensionMismatchException(b.getDimension(), m);
            double x[] = b.toArray();
            for(int j = 0; j < m; j++)
            {
                double lJ[] = lTData[j];
                x[j] /= lJ[j];
                double xJ = x[j];
                for(int i = j + 1; i < m; i++)
                    x[i] -= xJ * lJ[i];

            }

            for(int j = m - 1; j >= 0; j--)
            {
                x[j] /= lTData[j][j];
                double xJ = x[j];
                for(int i = 0; i < j; i++)
                    x[i] -= xJ * lTData[i][j];

            }

            return new ArrayRealVector(x, false);
        }

        public RealMatrix solve(RealMatrix b)
        {
            int m = lTData.length;
            if(b.getRowDimension() != m)
                throw new DimensionMismatchException(b.getRowDimension(), m);
            int nColB = b.getColumnDimension();
            double x[][] = b.getData();
            for(int j = 0; j < m; j++)
            {
                double lJ[] = lTData[j];
                double lJJ = lJ[j];
                double xJ[] = x[j];
                for(int k = 0; k < nColB; k++)
                    xJ[k] /= lJJ;

                for(int i = j + 1; i < m; i++)
                {
                    double xI[] = x[i];
                    double lJI = lJ[i];
                    for(int k = 0; k < nColB; k++)
                        xI[k] -= xJ[k] * lJI;

                }

            }

            for(int j = m - 1; j >= 0; j--)
            {
                double lJJ = lTData[j][j];
                double xJ[] = x[j];
                for(int k = 0; k < nColB; k++)
                    xJ[k] /= lJJ;

                for(int i = 0; i < j; i++)
                {
                    double xI[] = x[i];
                    double lIJ = lTData[i][j];
                    for(int k = 0; k < nColB; k++)
                        xI[k] -= xJ[k] * lIJ;

                }

            }

            return new Array2DRowRealMatrix(x);
        }

        public RealMatrix getInverse()
        {
            return solve(MatrixUtils.createRealIdentityMatrix(lTData.length));
        }

        private final double lTData[][];

        private Solver(double lTData[][])
        {
            this.lTData = lTData;
        }

    }


    public CholeskyDecomposition(RealMatrix matrix)
    {
        this(matrix, 1.0000000000000001E-015D, 1E-010D);
    }

    public CholeskyDecomposition(RealMatrix matrix, double relativeSymmetryThreshold, double absolutePositivityThreshold)
    {
        if(!matrix.isSquare())
            throw new NonSquareMatrixException(matrix.getRowDimension(), matrix.getColumnDimension());
        int order = matrix.getRowDimension();
        lTData = matrix.getData();
        cachedL = null;
        cachedLT = null;
        for(int i = 0; i < order; i++)
        {
            double lI[] = lTData[i];
            for(int j = i + 1; j < order; j++)
            {
                double lJ[] = lTData[j];
                double lIJ = lI[j];
                double lJI = lJ[i];
                double maxDelta = relativeSymmetryThreshold * FastMath.max(FastMath.abs(lIJ), FastMath.abs(lJI));
                if(FastMath.abs(lIJ - lJI) > maxDelta)
                    throw new NonSymmetricMatrixException(i, j, relativeSymmetryThreshold);
                lJ[i] = 0.0D;
            }

        }

        for(int i = 0; i < order; i++)
        {
            double ltI[] = lTData[i];
            if(ltI[i] <= absolutePositivityThreshold)
                throw new NonPositiveDefiniteMatrixException(ltI[i], i, absolutePositivityThreshold);
            ltI[i] = FastMath.sqrt(ltI[i]);
            double inverse = 1.0D / ltI[i];
            for(int q = order - 1; q > i; q--)
            {
                ltI[q] *= inverse;
                double ltQ[] = lTData[q];
                for(int p = q; p < order; p++)
                    ltQ[p] -= ltI[q] * ltI[p];

            }

        }

    }

    public RealMatrix getL()
    {
        if(cachedL == null)
            cachedL = getLT().transpose();
        return cachedL;
    }

    public RealMatrix getLT()
    {
        if(cachedLT == null)
            cachedLT = MatrixUtils.createRealMatrix(lTData);
        return cachedLT;
    }

    public double getDeterminant()
    {
        double determinant = 1.0D;
        for(int i = 0; i < lTData.length; i++)
        {
            double lTii = lTData[i][i];
            determinant *= lTii * lTii;
        }

        return determinant;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(lTData);
    }

    public static final double DEFAULT_RELATIVE_SYMMETRY_THRESHOLD = 1.0000000000000001E-015D;
    public static final double DEFAULT_ABSOLUTE_POSITIVITY_THRESHOLD = 1E-010D;
    private double lTData[][];
    private RealMatrix cachedL;
    private RealMatrix cachedLT;
}
