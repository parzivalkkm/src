// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularValueDecomposition.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.linear:
//            Array2DRowRealMatrix, RealMatrix, MatrixUtils, DecompositionSolver, 
//            RealVector, DefaultRealMatrixPreservingVisitor

public class SingularValueDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public RealVector solve(RealVector b)
        {
            return pseudoInverse.operate(b);
        }

        public RealMatrix solve(RealMatrix b)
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

        private Solver(double singularValues[], RealMatrix uT, RealMatrix v, boolean nonSingular, double tol)
        {
            double suT[][] = uT.getData();
            for(int i = 0; i < singularValues.length; i++)
            {
                double a;
                if(singularValues[i] > tol)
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

        Solver(double x0[], RealMatrix x1, RealMatrix x2, boolean x3, double x4, _cls1 x5)
        {
            this(x0, x1, x2, x3, x4);
        }
    }


    public SingularValueDecomposition(RealMatrix matrix)
    {
        double A[][];
        if(matrix.getRowDimension() < matrix.getColumnDimension())
        {
            transposed = true;
            A = matrix.transpose().getData();
            m = matrix.getColumnDimension();
            n = matrix.getRowDimension();
        } else
        {
            transposed = false;
            A = matrix.getData();
            m = matrix.getRowDimension();
            n = matrix.getColumnDimension();
        }
        singularValues = new double[n];
        double U[][] = new double[m][n];
        double V[][] = new double[n][n];
        double e[] = new double[n];
        double work[] = new double[m];
        int nct = FastMath.min(m - 1, n);
        int nrt = FastMath.max(0, n - 2);
        for(int k = 0; k < FastMath.max(nct, nrt); k++)
        {
            if(k < nct)
            {
                singularValues[k] = 0.0D;
                for(int i = k; i < m; i++)
                    singularValues[k] = FastMath.hypot(singularValues[k], A[i][k]);

                if(singularValues[k] != 0.0D)
                {
                    if(A[k][k] < 0.0D)
                        singularValues[k] = -singularValues[k];
                    for(int i = k; i < m; i++)
                        A[i][k] /= singularValues[k];

                    A[k][k]++;
                }
                singularValues[k] = -singularValues[k];
            }
            for(int j = k + 1; j < n; j++)
            {
                if(k < nct && singularValues[k] != 0.0D)
                {
                    double t = 0.0D;
                    for(int i = k; i < m; i++)
                        t += A[i][k] * A[i][j];

                    t = -t / A[k][k];
                    for(int i = k; i < m; i++)
                        A[i][j] += t * A[i][k];

                }
                e[j] = A[k][j];
            }

            if(k < nct)
            {
                for(int i = k; i < m; i++)
                    U[i][k] = A[i][k];

            }
            if(k >= nrt)
                continue;
            e[k] = 0.0D;
            for(int i = k + 1; i < n; i++)
                e[k] = FastMath.hypot(e[k], e[i]);

            if(e[k] != 0.0D)
            {
                if(e[k + 1] < 0.0D)
                    e[k] = -e[k];
                for(int i = k + 1; i < n; i++)
                    e[i] /= e[k];

                e[k + 1]++;
            }
            e[k] = -e[k];
            if(k + 1 < m && e[k] != 0.0D)
            {
                for(int i = k + 1; i < m; i++)
                    work[i] = 0.0D;

                for(int j = k + 1; j < n; j++)
                {
                    for(int i = k + 1; i < m; i++)
                        work[i] += e[j] * A[i][j];

                }

                for(int j = k + 1; j < n; j++)
                {
                    double t = -e[j] / e[k + 1];
                    for(int i = k + 1; i < m; i++)
                        A[i][j] += t * work[i];

                }

            }
            for(int i = k + 1; i < n; i++)
                V[i][k] = e[i];

        }

        int p = n;
        if(nct < n)
            singularValues[nct] = A[nct][nct];
        if(m < p)
            singularValues[p - 1] = 0.0D;
        if(nrt + 1 < p)
            e[nrt] = A[nrt][p - 1];
        e[p - 1] = 0.0D;
        for(int j = nct; j < n; j++)
        {
            for(int i = 0; i < m; i++)
                U[i][j] = 0.0D;

            U[j][j] = 1.0D;
        }

        for(int k = nct - 1; k >= 0; k--)
        {
            if(singularValues[k] != 0.0D)
            {
                for(int j = k + 1; j < n; j++)
                {
                    double t = 0.0D;
                    for(int i = k; i < m; i++)
                        t += U[i][k] * U[i][j];

                    t = -t / U[k][k];
                    for(int i = k; i < m; i++)
                        U[i][j] += t * U[i][k];

                }

                for(int i = k; i < m; i++)
                    U[i][k] = -U[i][k];

                U[k][k] = 1.0D + U[k][k];
                for(int i = 0; i < k - 1; i++)
                    U[i][k] = 0.0D;

                continue;
            }
            for(int i = 0; i < m; i++)
                U[i][k] = 0.0D;

            U[k][k] = 1.0D;
        }

        for(int k = n - 1; k >= 0; k--)
        {
            if(k < nrt && e[k] != 0.0D)
            {
                for(int j = k + 1; j < n; j++)
                {
                    double t = 0.0D;
                    for(int i = k + 1; i < n; i++)
                        t += V[i][k] * V[i][j];

                    t = -t / V[k + 1][k];
                    for(int i = k + 1; i < n; i++)
                        V[i][j] += t * V[i][k];

                }

            }
            for(int i = 0; i < n; i++)
                V[i][k] = 0.0D;

            V[k][k] = 1.0D;
        }

        int pp = p - 1;
        do
        {
            if(p <= 0)
                break;
            int k = p - 2;
            do
            {
                if(k < 0)
                    break;
                double threshold = 1.6033346880071782E-291D + 2.2204460492503131E-016D * (FastMath.abs(singularValues[k]) + FastMath.abs(singularValues[k + 1]));
                if(FastMath.abs(e[k]) <= threshold)
                {
                    e[k] = 0.0D;
                    break;
                }
                k--;
            } while(true);
            int kase;
            if(k == p - 2)
            {
                kase = 4;
            } else
            {
                int ks = p - 1;
                do
                {
                    if(ks < k || ks == k)
                        break;
                    double t = (ks == p ? 0.0D : FastMath.abs(e[ks])) + (ks == k + 1 ? 0.0D : FastMath.abs(e[ks - 1]));
                    if(FastMath.abs(singularValues[ks]) <= 1.6033346880071782E-291D + 2.2204460492503131E-016D * t)
                    {
                        singularValues[ks] = 0.0D;
                        break;
                    }
                    ks--;
                } while(true);
                if(ks == k)
                    kase = 3;
                else
                if(ks == p - 1)
                {
                    kase = 1;
                } else
                {
                    kase = 2;
                    k = ks;
                }
            }
            k++;
            switch(kase)
            {
            case 1: // '\001'
            {
                double f = e[p - 2];
                e[p - 2] = 0.0D;
                int j = p - 2;
                while(j >= k) 
                {
                    double t = FastMath.hypot(singularValues[j], f);
                    double cs = singularValues[j] / t;
                    double sn = f / t;
                    singularValues[j] = t;
                    if(j != k)
                    {
                        f = -sn * e[j - 1];
                        e[j - 1] = cs * e[j - 1];
                    }
                    for(int i = 0; i < n; i++)
                    {
                        t = cs * V[i][j] + sn * V[i][p - 1];
                        V[i][p - 1] = -sn * V[i][j] + cs * V[i][p - 1];
                        V[i][j] = t;
                    }

                    j--;
                }
                break;
            }

            case 2: // '\002'
            {
                double f = e[k - 1];
                e[k - 1] = 0.0D;
                int j = k;
                while(j < p) 
                {
                    double t = FastMath.hypot(singularValues[j], f);
                    double cs = singularValues[j] / t;
                    double sn = f / t;
                    singularValues[j] = t;
                    f = -sn * e[j];
                    e[j] = cs * e[j];
                    for(int i = 0; i < m; i++)
                    {
                        t = cs * U[i][j] + sn * U[i][k - 1];
                        U[i][k - 1] = -sn * U[i][j] + cs * U[i][k - 1];
                        U[i][j] = t;
                    }

                    j++;
                }
                break;
            }

            case 3: // '\003'
            {
                double maxPm1Pm2 = FastMath.max(FastMath.abs(singularValues[p - 1]), FastMath.abs(singularValues[p - 2]));
                double scale = FastMath.max(FastMath.max(FastMath.max(maxPm1Pm2, FastMath.abs(e[p - 2])), FastMath.abs(singularValues[k])), FastMath.abs(e[k]));
                double sp = singularValues[p - 1] / scale;
                double spm1 = singularValues[p - 2] / scale;
                double epm1 = e[p - 2] / scale;
                double sk = singularValues[k] / scale;
                double ek = e[k] / scale;
                double b = ((spm1 + sp) * (spm1 - sp) + epm1 * epm1) / 2D;
                double c = sp * epm1 * (sp * epm1);
                double shift = 0.0D;
                if(b != 0.0D || c != 0.0D)
                {
                    shift = FastMath.sqrt(b * b + c);
                    if(b < 0.0D)
                        shift = -shift;
                    shift = c / (b + shift);
                }
                double f = (sk + sp) * (sk - sp) + shift;
                double g = sk * ek;
                for(int j = k; j < p - 1; j++)
                {
                    double t = FastMath.hypot(f, g);
                    double cs = f / t;
                    double sn = g / t;
                    if(j != k)
                        e[j - 1] = t;
                    f = cs * singularValues[j] + sn * e[j];
                    e[j] = cs * e[j] - sn * singularValues[j];
                    g = sn * singularValues[j + 1];
                    singularValues[j + 1] = cs * singularValues[j + 1];
                    for(int i = 0; i < n; i++)
                    {
                        t = cs * V[i][j] + sn * V[i][j + 1];
                        V[i][j + 1] = -sn * V[i][j] + cs * V[i][j + 1];
                        V[i][j] = t;
                    }

                    t = FastMath.hypot(f, g);
                    cs = f / t;
                    sn = g / t;
                    singularValues[j] = t;
                    f = cs * e[j] + sn * singularValues[j + 1];
                    singularValues[j + 1] = -sn * e[j] + cs * singularValues[j + 1];
                    g = sn * e[j + 1];
                    e[j + 1] = cs * e[j + 1];
                    if(j >= m - 1)
                        continue;
                    for(int i = 0; i < m; i++)
                    {
                        t = cs * U[i][j] + sn * U[i][j + 1];
                        U[i][j + 1] = -sn * U[i][j] + cs * U[i][j + 1];
                        U[i][j] = t;
                    }

                }

                e[p - 2] = f;
                break;
            }

            default:
            {
                if(singularValues[k] <= 0.0D)
                {
                    singularValues[k] = singularValues[k] >= 0.0D ? 0.0D : -singularValues[k];
                    for(int i = 0; i <= pp; i++)
                        V[i][k] = -V[i][k];

                }
                for(; k < pp && singularValues[k] < singularValues[k + 1]; k++)
                {
                    double t = singularValues[k];
                    singularValues[k] = singularValues[k + 1];
                    singularValues[k + 1] = t;
                    if(k < n - 1)
                    {
                        for(int i = 0; i < n; i++)
                        {
                            t = V[i][k + 1];
                            V[i][k + 1] = V[i][k];
                            V[i][k] = t;
                        }

                    }
                    if(k >= m - 1)
                        continue;
                    for(int i = 0; i < m; i++)
                    {
                        t = U[i][k + 1];
                        U[i][k + 1] = U[i][k];
                        U[i][k] = t;
                    }

                }

                p--;
                break;
            }
            }
        } while(true);
        tol = FastMath.max((double)m * singularValues[0] * 2.2204460492503131E-016D, FastMath.sqrt(Precision.SAFE_MIN));
        if(!transposed)
        {
            cachedU = MatrixUtils.createRealMatrix(U);
            cachedV = MatrixUtils.createRealMatrix(V);
        } else
        {
            cachedU = MatrixUtils.createRealMatrix(V);
            cachedV = MatrixUtils.createRealMatrix(U);
        }
    }

    public RealMatrix getU()
    {
        return cachedU;
    }

    public RealMatrix getUT()
    {
        if(cachedUt == null)
            cachedUt = getU().transpose();
        return cachedUt;
    }

    public RealMatrix getS()
    {
        if(cachedS == null)
            cachedS = MatrixUtils.createRealDiagonalMatrix(singularValues);
        return cachedS;
    }

    public double[] getSingularValues()
    {
        return (double[])singularValues.clone();
    }

    public RealMatrix getV()
    {
        return cachedV;
    }

    public RealMatrix getVT()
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
            throw new NumberIsTooLargeException(LocalizedFormats.TOO_LARGE_CUTOFF_SINGULAR_VALUE, Double.valueOf(minSingularValue), Double.valueOf(singularValues[0]), true);
        } else
        {
            final double data[][] = new double[dimension][p];
            getVT().walkInOptimizedOrder(new DefaultRealMatrixPreservingVisitor() {

                public void visit(int row, int column, double value)
                {
                    data[row][column] = value / singularValues[row];
                }

                final double val$data[][];
                final SingularValueDecomposition this$0;

            
            {
                this$0 = SingularValueDecomposition.this;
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
    {
        return singularValues[0];
    }

    public double getConditionNumber()
    {
        return singularValues[0] / singularValues[n - 1];
    }

    public double getInverseConditionNumber()
    {
        return singularValues[n - 1] / singularValues[0];
    }

    public int getRank()
    {
        int r = 0;
        for(int i = 0; i < singularValues.length; i++)
            if(singularValues[i] > tol)
                r++;

        return r;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(singularValues, getUT(), getV(), getRank() == m, tol);
    }

    private static final double EPS = 2.2204460492503131E-016D;
    private static final double TINY = 1.6033346880071782E-291D;
    private final double singularValues[];
    private final int m;
    private final int n;
    private final boolean transposed;
    private final RealMatrix cachedU;
    private RealMatrix cachedUt;
    private RealMatrix cachedS;
    private final RealMatrix cachedV;
    private RealMatrix cachedVt;
    private final double tol;

}
