// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QRDecomposition.java

package org.apache.commons.math3.linear;

import java.util.Arrays;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealMatrix, MatrixUtils, DecompositionSolver, SingularMatrixException, 
//            ArrayRealVector, BlockRealMatrix, RealVector

public class QRDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public boolean isNonSingular()
        {
            double arr$[] = rDiag;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double diag = arr$[i$];
                if(FastMath.abs(diag) <= threshold)
                    return false;
            }

            return true;
        }

        public RealVector solve(RealVector b)
        {
            int n = qrt.length;
            int m = qrt[0].length;
            if(b.getDimension() != m)
                throw new DimensionMismatchException(b.getDimension(), m);
            if(!isNonSingular())
                throw new SingularMatrixException();
            double x[] = new double[n];
            double y[] = b.toArray();
            for(int minor = 0; minor < FastMath.min(m, n); minor++)
            {
                double qrtMinor[] = qrt[minor];
                double dotProduct = 0.0D;
                for(int row = minor; row < m; row++)
                    dotProduct += y[row] * qrtMinor[row];

                dotProduct /= rDiag[minor] * qrtMinor[minor];
                for(int row = minor; row < m; row++)
                    y[row] += dotProduct * qrtMinor[row];

            }

            for(int row = rDiag.length - 1; row >= 0; row--)
            {
                y[row] /= rDiag[row];
                double yRow = y[row];
                double qrtRow[] = qrt[row];
                x[row] = yRow;
                for(int i = 0; i < row; i++)
                    y[i] -= yRow * qrtRow[i];

            }

            return new ArrayRealVector(x, false);
        }

        public RealMatrix solve(RealMatrix b)
        {
            int n = qrt.length;
            int m = qrt[0].length;
            if(b.getRowDimension() != m)
                throw new DimensionMismatchException(b.getRowDimension(), m);
            if(!isNonSingular())
                throw new SingularMatrixException();
            int columns = b.getColumnDimension();
            int blockSize = 52;
            int cBlocks = ((columns + 52) - 1) / 52;
            double xBlocks[][] = BlockRealMatrix.createBlocksLayout(n, columns);
            double y[][] = new double[b.getRowDimension()][52];
            double alpha[] = new double[52];
            for(int kBlock = 0; kBlock < cBlocks; kBlock++)
            {
                int kStart = kBlock * 52;
                int kEnd = FastMath.min(kStart + 52, columns);
                int kWidth = kEnd - kStart;
                b.copySubMatrix(0, m - 1, kStart, kEnd - 1, y);
                for(int minor = 0; minor < FastMath.min(m, n); minor++)
                {
                    double qrtMinor[] = qrt[minor];
                    double factor = 1.0D / (rDiag[minor] * qrtMinor[minor]);
                    Arrays.fill(alpha, 0, kWidth, 0.0D);
                    for(int row = minor; row < m; row++)
                    {
                        double d = qrtMinor[row];
                        double yRow[] = y[row];
                        for(int k = 0; k < kWidth; k++)
                            alpha[k] += d * yRow[k];

                    }

                    for(int k = 0; k < kWidth; k++)
                        alpha[k] *= factor;

                    for(int row = minor; row < m; row++)
                    {
                        double d = qrtMinor[row];
                        double yRow[] = y[row];
                        for(int k = 0; k < kWidth; k++)
                            yRow[k] += alpha[k] * d;

                    }

                }

                for(int j = rDiag.length - 1; j >= 0; j--)
                {
                    int jBlock = j / 52;
                    int jStart = jBlock * 52;
                    double factor = 1.0D / rDiag[j];
                    double yJ[] = y[j];
                    double xBlock[] = xBlocks[jBlock * cBlocks + kBlock];
                    int index = (j - jStart) * kWidth;
                    for(int k = 0; k < kWidth; k++)
                    {
                        yJ[k] *= factor;
                        xBlock[index++] = yJ[k];
                    }

                    double qrtJ[] = qrt[j];
                    for(int i = 0; i < j; i++)
                    {
                        double rIJ = qrtJ[i];
                        double yI[] = y[i];
                        for(int k = 0; k < kWidth; k++)
                            yI[k] -= yJ[k] * rIJ;

                    }

                }

            }

            return new BlockRealMatrix(n, columns, xBlocks, false);
        }

        public RealMatrix getInverse()
        {
            return solve(MatrixUtils.createRealIdentityMatrix(qrt[0].length));
        }

        private final double qrt[][];
        private final double rDiag[];
        private final double threshold;

        private Solver(double qrt[][], double rDiag[], double threshold)
        {
            this.qrt = qrt;
            this.rDiag = rDiag;
            this.threshold = threshold;
        }

        Solver(double x0[][], double x1[], double x2, _cls1 x3)
        {
            this(x0, x1, x2);
        }
    }


    public QRDecomposition(RealMatrix matrix)
    {
        this(matrix, 0.0D);
    }

    public QRDecomposition(RealMatrix matrix, double threshold)
    {
        this.threshold = threshold;
        int m = matrix.getRowDimension();
        int n = matrix.getColumnDimension();
        qrt = matrix.transpose().getData();
        rDiag = new double[FastMath.min(m, n)];
        cachedQ = null;
        cachedQT = null;
        cachedR = null;
        cachedH = null;
        decompose(qrt);
    }

    protected void decompose(double matrix[][])
    {
        for(int minor = 0; minor < FastMath.min(qrt.length, qrt[0].length); minor++)
            performHouseholderReflection(minor, qrt);

    }

    protected void performHouseholderReflection(int minor, double matrix[][])
    {
        double qrtMinor[] = qrt[minor];
        double xNormSqr = 0.0D;
        for(int row = minor; row < qrtMinor.length; row++)
        {
            double c = qrtMinor[row];
            xNormSqr += c * c;
        }

        double a = qrtMinor[minor] <= 0.0D ? FastMath.sqrt(xNormSqr) : -FastMath.sqrt(xNormSqr);
        rDiag[minor] = a;
        if(a != 0.0D)
        {
            qrtMinor[minor] -= a;
            for(int col = minor + 1; col < qrt.length; col++)
            {
                double qrtCol[] = qrt[col];
                double alpha = 0.0D;
                for(int row = minor; row < qrtCol.length; row++)
                    alpha -= qrtCol[row] * qrtMinor[row];

                alpha /= a * qrtMinor[minor];
                for(int row = minor; row < qrtCol.length; row++)
                    qrtCol[row] -= alpha * qrtMinor[row];

            }

        }
    }

    public RealMatrix getR()
    {
        if(cachedR == null)
        {
            int n = qrt.length;
            int m = qrt[0].length;
            double ra[][] = new double[m][n];
            for(int row = FastMath.min(m, n) - 1; row >= 0; row--)
            {
                ra[row][row] = rDiag[row];
                for(int col = row + 1; col < n; col++)
                    ra[row][col] = qrt[col][row];

            }

            cachedR = MatrixUtils.createRealMatrix(ra);
        }
        return cachedR;
    }

    public RealMatrix getQ()
    {
        if(cachedQ == null)
            cachedQ = getQT().transpose();
        return cachedQ;
    }

    public RealMatrix getQT()
    {
        if(cachedQT == null)
        {
            int n = qrt.length;
            int m = qrt[0].length;
            double qta[][] = new double[m][m];
            for(int minor = m - 1; minor >= FastMath.min(m, n); minor--)
                qta[minor][minor] = 1.0D;

label0:
            for(int minor = FastMath.min(m, n) - 1; minor >= 0; minor--)
            {
                double qrtMinor[] = qrt[minor];
                qta[minor][minor] = 1.0D;
                if(qrtMinor[minor] == 0.0D)
                    continue;
                int col = minor;
                do
                {
                    if(col >= m)
                        continue label0;
                    double alpha = 0.0D;
                    for(int row = minor; row < m; row++)
                        alpha -= qta[col][row] * qrtMinor[row];

                    alpha /= rDiag[minor] * qrtMinor[minor];
                    for(int row = minor; row < m; row++)
                        qta[col][row] += -alpha * qrtMinor[row];

                    col++;
                } while(true);
            }

            cachedQT = MatrixUtils.createRealMatrix(qta);
        }
        return cachedQT;
    }

    public RealMatrix getH()
    {
        if(cachedH == null)
        {
            int n = qrt.length;
            int m = qrt[0].length;
            double ha[][] = new double[m][n];
            for(int i = 0; i < m; i++)
            {
                for(int j = 0; j < FastMath.min(i + 1, n); j++)
                    ha[i][j] = qrt[j][i] / -rDiag[j];

            }

            cachedH = MatrixUtils.createRealMatrix(ha);
        }
        return cachedH;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(qrt, rDiag, threshold);
    }

    private double qrt[][];
    private double rDiag[];
    private RealMatrix cachedQ;
    private RealMatrix cachedQT;
    private RealMatrix cachedR;
    private RealMatrix cachedH;
    private final double threshold;
}
