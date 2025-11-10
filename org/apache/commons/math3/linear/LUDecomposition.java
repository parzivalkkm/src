// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LUDecomposition.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareMatrixException, RealMatrix, MatrixUtils, DecompositionSolver, 
//            SingularMatrixException, ArrayRealVector, Array2DRowRealMatrix, RealVector

public class LUDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public boolean isNonSingular()
        {
            return !singular;
        }

        public RealVector solve(RealVector b)
        {
            int m = pivot.length;
            if(b.getDimension() != m)
                throw new DimensionMismatchException(b.getDimension(), m);
            if(singular)
                throw new SingularMatrixException();
            double bp[] = new double[m];
            for(int row = 0; row < m; row++)
                bp[row] = b.getEntry(pivot[row]);

            for(int col = 0; col < m; col++)
            {
                double bpCol = bp[col];
                for(int i = col + 1; i < m; i++)
                    bp[i] -= bpCol * lu[i][col];

            }

            for(int col = m - 1; col >= 0; col--)
            {
                bp[col] /= lu[col][col];
                double bpCol = bp[col];
                for(int i = 0; i < col; i++)
                    bp[i] -= bpCol * lu[i][col];

            }

            return new ArrayRealVector(bp, false);
        }

        public RealMatrix solve(RealMatrix b)
        {
            int m = pivot.length;
            if(b.getRowDimension() != m)
                throw new DimensionMismatchException(b.getRowDimension(), m);
            if(singular)
                throw new SingularMatrixException();
            int nColB = b.getColumnDimension();
            double bp[][] = new double[m][nColB];
            for(int row = 0; row < m; row++)
            {
                double bpRow[] = bp[row];
                int pRow = pivot[row];
                for(int col = 0; col < nColB; col++)
                    bpRow[col] = b.getEntry(pRow, col);

            }

            for(int col = 0; col < m; col++)
            {
                double bpCol[] = bp[col];
                for(int i = col + 1; i < m; i++)
                {
                    double bpI[] = bp[i];
                    double luICol = lu[i][col];
                    for(int j = 0; j < nColB; j++)
                        bpI[j] -= bpCol[j] * luICol;

                }

            }

            for(int col = m - 1; col >= 0; col--)
            {
                double bpCol[] = bp[col];
                double luDiag = lu[col][col];
                for(int j = 0; j < nColB; j++)
                    bpCol[j] /= luDiag;

                for(int i = 0; i < col; i++)
                {
                    double bpI[] = bp[i];
                    double luICol = lu[i][col];
                    for(int j = 0; j < nColB; j++)
                        bpI[j] -= bpCol[j] * luICol;

                }

            }

            return new Array2DRowRealMatrix(bp, false);
        }

        public RealMatrix getInverse()
        {
            return solve(MatrixUtils.createRealIdentityMatrix(pivot.length));
        }

        private final double lu[][];
        private final int pivot[];
        private final boolean singular;

        private Solver(double lu[][], int pivot[], boolean singular)
        {
            this.lu = lu;
            this.pivot = pivot;
            this.singular = singular;
        }

    }


    public LUDecomposition(RealMatrix matrix)
    {
        this(matrix, 9.9999999999999994E-012D);
    }

    public LUDecomposition(RealMatrix matrix, double singularityThreshold)
    {
        if(!matrix.isSquare())
            throw new NonSquareMatrixException(matrix.getRowDimension(), matrix.getColumnDimension());
        int m = matrix.getColumnDimension();
        lu = matrix.getData();
        pivot = new int[m];
        cachedL = null;
        cachedU = null;
        cachedP = null;
        for(int row = 0; row < m; row++)
            pivot[row] = row;

        even = true;
        singular = false;
        for(int col = 0; col < m; col++)
        {
            for(int row = 0; row < col; row++)
            {
                double luRow[] = lu[row];
                double sum = luRow[col];
                for(int i = 0; i < row; i++)
                    sum -= luRow[i] * lu[i][col];

                luRow[col] = sum;
            }

            int max = col;
            double largest = (-1.0D / 0.0D);
            for(int row = col; row < m; row++)
            {
                double luRow[] = lu[row];
                double sum = luRow[col];
                for(int i = 0; i < col; i++)
                    sum -= luRow[i] * lu[i][col];

                luRow[col] = sum;
                if(FastMath.abs(sum) > largest)
                {
                    largest = FastMath.abs(sum);
                    max = row;
                }
            }

            if(FastMath.abs(lu[max][col]) < singularityThreshold)
            {
                singular = true;
                return;
            }
            if(max != col)
            {
                double tmp = 0.0D;
                double luMax[] = lu[max];
                double luCol[] = lu[col];
                for(int i = 0; i < m; i++)
                {
                    tmp = luMax[i];
                    luMax[i] = luCol[i];
                    luCol[i] = tmp;
                }

                int temp = pivot[max];
                pivot[max] = pivot[col];
                pivot[col] = temp;
                even = !even;
            }
            double luDiag = lu[col][col];
            for(int row = col + 1; row < m; row++)
                lu[row][col] /= luDiag;

        }

    }

    public RealMatrix getL()
    {
        if(cachedL == null && !singular)
        {
            int m = pivot.length;
            cachedL = MatrixUtils.createRealMatrix(m, m);
            for(int i = 0; i < m; i++)
            {
                double luI[] = lu[i];
                for(int j = 0; j < i; j++)
                    cachedL.setEntry(i, j, luI[j]);

                cachedL.setEntry(i, i, 1.0D);
            }

        }
        return cachedL;
    }

    public RealMatrix getU()
    {
        if(cachedU == null && !singular)
        {
            int m = pivot.length;
            cachedU = MatrixUtils.createRealMatrix(m, m);
            for(int i = 0; i < m; i++)
            {
                double luI[] = lu[i];
                for(int j = i; j < m; j++)
                    cachedU.setEntry(i, j, luI[j]);

            }

        }
        return cachedU;
    }

    public RealMatrix getP()
    {
        if(cachedP == null && !singular)
        {
            int m = pivot.length;
            cachedP = MatrixUtils.createRealMatrix(m, m);
            for(int i = 0; i < m; i++)
                cachedP.setEntry(i, pivot[i], 1.0D);

        }
        return cachedP;
    }

    public int[] getPivot()
    {
        return (int[])pivot.clone();
    }

    public double getDeterminant()
    {
        if(singular)
            return 0.0D;
        int m = pivot.length;
        double determinant = even ? 1.0D : -1D;
        for(int i = 0; i < m; i++)
            determinant *= lu[i][i];

        return determinant;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(lu, pivot, singular);
    }

    private static final double DEFAULT_TOO_SMALL = 9.9999999999999994E-012D;
    private final double lu[][];
    private final int pivot[];
    private boolean even;
    private boolean singular;
    private RealMatrix cachedL;
    private RealMatrix cachedU;
    private RealMatrix cachedP;
}
