// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EigenDecomposition.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.complex.Complex;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.linear:
//            TriDiagonalTransformer, ArrayRealVector, SchurTransformer, RealMatrix, 
//            MatrixUtils, RealVector, DecompositionSolver, SingularMatrixException, 
//            Array2DRowRealMatrix

public class EigenDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public RealVector solve(RealVector b)
        {
            if(!isNonSingular())
                throw new SingularMatrixException();
            int m = realEigenvalues.length;
            if(b.getDimension() != m)
                throw new DimensionMismatchException(b.getDimension(), m);
            double bp[] = new double[m];
            for(int i = 0; i < m; i++)
            {
                ArrayRealVector v = eigenvectors[i];
                double vData[] = v.getDataRef();
                double s = v.dotProduct(b) / realEigenvalues[i];
                for(int j = 0; j < m; j++)
                    bp[j] += s * vData[j];

            }

            return new ArrayRealVector(bp, false);
        }

        public RealMatrix solve(RealMatrix b)
        {
            if(!isNonSingular())
                throw new SingularMatrixException();
            int m = realEigenvalues.length;
            if(b.getRowDimension() != m)
                throw new DimensionMismatchException(b.getRowDimension(), m);
            int nColB = b.getColumnDimension();
            double bp[][] = new double[m][nColB];
            double tmpCol[] = new double[m];
            for(int k = 0; k < nColB; k++)
            {
                for(int i = 0; i < m; i++)
                {
                    tmpCol[i] = b.getEntry(i, k);
                    bp[i][k] = 0.0D;
                }

                for(int i = 0; i < m; i++)
                {
                    ArrayRealVector v = eigenvectors[i];
                    double vData[] = v.getDataRef();
                    double s = 0.0D;
                    for(int j = 0; j < m; j++)
                        s += v.getEntry(j) * tmpCol[j];

                    s /= realEigenvalues[i];
                    for(int j = 0; j < m; j++)
                        bp[j][k] += s * vData[j];

                }

            }

            return new Array2DRowRealMatrix(bp, false);
        }

        public boolean isNonSingular()
        {
            double largestEigenvalueNorm = 0.0D;
            for(int i = 0; i < realEigenvalues.length; i++)
                largestEigenvalueNorm = FastMath.max(largestEigenvalueNorm, eigenvalueNorm(i));

            if(largestEigenvalueNorm == 0.0D)
                return false;
            for(int i = 0; i < realEigenvalues.length; i++)
                if(Precision.equals(eigenvalueNorm(i) / largestEigenvalueNorm, 0.0D, 9.9999999999999998E-013D))
                    return false;

            return true;
        }

        private double eigenvalueNorm(int i)
        {
            double re = realEigenvalues[i];
            double im = imagEigenvalues[i];
            return FastMath.sqrt(re * re + im * im);
        }

        public RealMatrix getInverse()
        {
            if(!isNonSingular())
                throw new SingularMatrixException();
            int m = realEigenvalues.length;
            double invData[][] = new double[m][m];
            for(int i = 0; i < m; i++)
            {
                double invI[] = invData[i];
                for(int j = 0; j < m; j++)
                {
                    double invIJ = 0.0D;
                    for(int k = 0; k < m; k++)
                    {
                        double vK[] = eigenvectors[k].getDataRef();
                        invIJ += (vK[i] * vK[j]) / realEigenvalues[k];
                    }

                    invI[j] = invIJ;
                }

            }

            return MatrixUtils.createRealMatrix(invData);
        }

        private double realEigenvalues[];
        private double imagEigenvalues[];
        private final ArrayRealVector eigenvectors[];

        private Solver(double realEigenvalues[], double imagEigenvalues[], ArrayRealVector eigenvectors[])
        {
            this.realEigenvalues = realEigenvalues;
            this.imagEigenvalues = imagEigenvalues;
            this.eigenvectors = eigenvectors;
        }

    }


    public EigenDecomposition(RealMatrix matrix)
        throws MathArithmeticException
    {
        maxIter = 30;
        double symTol = (double)(10 * matrix.getRowDimension() * matrix.getColumnDimension()) * Precision.EPSILON;
        isSymmetric = MatrixUtils.isSymmetric(matrix, symTol);
        if(isSymmetric)
        {
            transformToTridiagonal(matrix);
            findEigenVectors(transformer.getQ().getData());
        } else
        {
            SchurTransformer t = transformToSchur(matrix);
            findEigenVectorsFromSchur(t);
        }
    }

    /**
     * @deprecated Method EigenDecomposition is deprecated
     */

    public EigenDecomposition(RealMatrix matrix, double splitTolerance)
        throws MathArithmeticException
    {
        this(matrix);
    }

    public EigenDecomposition(double main[], double secondary[])
    {
        maxIter = 30;
        isSymmetric = true;
        this.main = (double[])main.clone();
        this.secondary = (double[])secondary.clone();
        transformer = null;
        int size = main.length;
        double z[][] = new double[size][size];
        for(int i = 0; i < size; i++)
            z[i][i] = 1.0D;

        findEigenVectors(z);
    }

    /**
     * @deprecated Method EigenDecomposition is deprecated
     */

    public EigenDecomposition(double main[], double secondary[], double splitTolerance)
    {
        this(main, secondary);
    }

    public RealMatrix getV()
    {
        if(cachedV == null)
        {
            int m = eigenvectors.length;
            cachedV = MatrixUtils.createRealMatrix(m, m);
            for(int k = 0; k < m; k++)
                cachedV.setColumnVector(k, eigenvectors[k]);

        }
        return cachedV;
    }

    public RealMatrix getD()
    {
        if(cachedD == null)
        {
            cachedD = MatrixUtils.createRealDiagonalMatrix(realEigenvalues);
            for(int i = 0; i < imagEigenvalues.length; i++)
            {
                if(Precision.compareTo(imagEigenvalues[i], 0.0D, 9.9999999999999998E-013D) > 0)
                {
                    cachedD.setEntry(i, i + 1, imagEigenvalues[i]);
                    continue;
                }
                if(Precision.compareTo(imagEigenvalues[i], 0.0D, 9.9999999999999998E-013D) < 0)
                    cachedD.setEntry(i, i - 1, imagEigenvalues[i]);
            }

        }
        return cachedD;
    }

    public RealMatrix getVT()
    {
        if(cachedVt == null)
        {
            int m = eigenvectors.length;
            cachedVt = MatrixUtils.createRealMatrix(m, m);
            for(int k = 0; k < m; k++)
                cachedVt.setRowVector(k, eigenvectors[k]);

        }
        return cachedVt;
    }

    public boolean hasComplexEigenvalues()
    {
        for(int i = 0; i < imagEigenvalues.length; i++)
            if(!Precision.equals(imagEigenvalues[i], 0.0D, 9.9999999999999998E-013D))
                return true;

        return false;
    }

    public double[] getRealEigenvalues()
    {
        return (double[])realEigenvalues.clone();
    }

    public double getRealEigenvalue(int i)
    {
        return realEigenvalues[i];
    }

    public double[] getImagEigenvalues()
    {
        return (double[])imagEigenvalues.clone();
    }

    public double getImagEigenvalue(int i)
    {
        return imagEigenvalues[i];
    }

    public RealVector getEigenvector(int i)
    {
        return eigenvectors[i].copy();
    }

    public double getDeterminant()
    {
        double determinant = 1.0D;
        double arr$[] = realEigenvalues;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double lambda = arr$[i$];
            determinant *= lambda;
        }

        return determinant;
    }

    public RealMatrix getSquareRoot()
    {
        if(!isSymmetric)
            throw new MathUnsupportedOperationException();
        double sqrtEigenValues[] = new double[realEigenvalues.length];
        for(int i = 0; i < realEigenvalues.length; i++)
        {
            double eigen = realEigenvalues[i];
            if(eigen <= 0.0D)
                throw new MathUnsupportedOperationException();
            sqrtEigenValues[i] = FastMath.sqrt(eigen);
        }

        RealMatrix sqrtEigen = MatrixUtils.createRealDiagonalMatrix(sqrtEigenValues);
        RealMatrix v = getV();
        RealMatrix vT = getVT();
        return v.multiply(sqrtEigen).multiply(vT);
    }

    public DecompositionSolver getSolver()
    {
        if(hasComplexEigenvalues())
            throw new MathUnsupportedOperationException();
        else
            return new Solver(realEigenvalues, imagEigenvalues, eigenvectors);
    }

    private void transformToTridiagonal(RealMatrix matrix)
    {
        transformer = new TriDiagonalTransformer(matrix);
        main = transformer.getMainDiagonalRef();
        secondary = transformer.getSecondaryDiagonalRef();
    }

    private void findEigenVectors(double householderMatrix[][])
    {
        double z[][] = (double[][])householderMatrix.clone();
        int n = main.length;
        realEigenvalues = new double[n];
        imagEigenvalues = new double[n];
        double e[] = new double[n];
        for(int i = 0; i < n - 1; i++)
        {
            realEigenvalues[i] = main[i];
            e[i] = secondary[i];
        }

        realEigenvalues[n - 1] = main[n - 1];
        e[n - 1] = 0.0D;
        double maxAbsoluteValue = 0.0D;
        for(int i = 0; i < n; i++)
        {
            if(FastMath.abs(realEigenvalues[i]) > maxAbsoluteValue)
                maxAbsoluteValue = FastMath.abs(realEigenvalues[i]);
            if(FastMath.abs(e[i]) > maxAbsoluteValue)
                maxAbsoluteValue = FastMath.abs(e[i]);
        }

        if(maxAbsoluteValue != 0.0D)
        {
            for(int i = 0; i < n; i++)
            {
                if(FastMath.abs(realEigenvalues[i]) <= Precision.EPSILON * maxAbsoluteValue)
                    realEigenvalues[i] = 0.0D;
                if(FastMath.abs(e[i]) <= Precision.EPSILON * maxAbsoluteValue)
                    e[i] = 0.0D;
            }

        }
        for(int j = 0; j < n; j++)
        {
            int its = 0;
            int m;
            do
            {
                m = j;
                do
                {
                    if(m >= n - 1)
                        break;
                    double delta = FastMath.abs(realEigenvalues[m]) + FastMath.abs(realEigenvalues[m + 1]);
                    if(FastMath.abs(e[m]) + delta == delta)
                        break;
                    m++;
                } while(true);
                if(m != j)
                {
                    if(its == maxIter)
                        throw new MaxCountExceededException(LocalizedFormats.CONVERGENCE_FAILED, Byte.valueOf(maxIter), new Object[0]);
                    its++;
                    double q = (realEigenvalues[j + 1] - realEigenvalues[j]) / (2D * e[j]);
                    double t = FastMath.sqrt(1.0D + q * q);
                    if(q < 0.0D)
                        q = (realEigenvalues[m] - realEigenvalues[j]) + e[j] / (q - t);
                    else
                        q = (realEigenvalues[m] - realEigenvalues[j]) + e[j] / (q + t);
                    double u = 0.0D;
                    double s = 1.0D;
                    double c = 1.0D;
                    int i = m - 1;
                    do
                    {
                        if(i < j)
                            break;
                        double p = s * e[i];
                        double h = c * e[i];
                        if(FastMath.abs(p) >= FastMath.abs(q))
                        {
                            c = q / p;
                            t = FastMath.sqrt(c * c + 1.0D);
                            e[i + 1] = p * t;
                            s = 1.0D / t;
                            c *= s;
                        } else
                        {
                            s = p / q;
                            t = FastMath.sqrt(s * s + 1.0D);
                            e[i + 1] = q * t;
                            c = 1.0D / t;
                            s *= c;
                        }
                        if(e[i + 1] == 0.0D)
                        {
                            realEigenvalues[i + 1] -= u;
                            e[m] = 0.0D;
                            break;
                        }
                        q = realEigenvalues[i + 1] - u;
                        t = (realEigenvalues[i] - q) * s + 2D * c * h;
                        u = s * t;
                        realEigenvalues[i + 1] = q + u;
                        q = c * t - h;
                        for(int ia = 0; ia < n; ia++)
                        {
                            p = z[ia][i + 1];
                            z[ia][i + 1] = s * z[ia][i] + c * p;
                            z[ia][i] = c * z[ia][i] - s * p;
                        }

                        i--;
                    } while(true);
                    if(t != 0.0D || i < j)
                    {
                        realEigenvalues[j] -= u;
                        e[j] = q;
                        e[m] = 0.0D;
                    }
                }
            } while(m != j);
        }

        for(int i = 0; i < n; i++)
        {
            int k = i;
            double p = realEigenvalues[i];
            for(int j = i + 1; j < n; j++)
                if(realEigenvalues[j] > p)
                {
                    k = j;
                    p = realEigenvalues[j];
                }

            if(k == i)
                continue;
            realEigenvalues[k] = realEigenvalues[i];
            realEigenvalues[i] = p;
            for(int j = 0; j < n; j++)
            {
                p = z[j][i];
                z[j][i] = z[j][k];
                z[j][k] = p;
            }

        }

        maxAbsoluteValue = 0.0D;
        for(int i = 0; i < n; i++)
            if(FastMath.abs(realEigenvalues[i]) > maxAbsoluteValue)
                maxAbsoluteValue = FastMath.abs(realEigenvalues[i]);

        if(maxAbsoluteValue != 0.0D)
        {
            for(int i = 0; i < n; i++)
                if(FastMath.abs(realEigenvalues[i]) < Precision.EPSILON * maxAbsoluteValue)
                    realEigenvalues[i] = 0.0D;

        }
        eigenvectors = new ArrayRealVector[n];
        double tmp[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
                tmp[j] = z[j][i];

            eigenvectors[i] = new ArrayRealVector(tmp);
        }

    }

    private SchurTransformer transformToSchur(RealMatrix matrix)
    {
        SchurTransformer schurTransform = new SchurTransformer(matrix);
        double matT[][] = schurTransform.getT().getData();
        realEigenvalues = new double[matT.length];
        imagEigenvalues = new double[matT.length];
        for(int i = 0; i < realEigenvalues.length; i++)
            if(i == realEigenvalues.length - 1 || Precision.equals(matT[i + 1][i], 0.0D, 9.9999999999999998E-013D))
            {
                realEigenvalues[i] = matT[i][i];
            } else
            {
                double x = matT[i + 1][i + 1];
                double p = 0.5D * (matT[i][i] - x);
                double z = FastMath.sqrt(FastMath.abs(p * p + matT[i + 1][i] * matT[i][i + 1]));
                realEigenvalues[i] = x + p;
                imagEigenvalues[i] = z;
                realEigenvalues[i + 1] = x + p;
                imagEigenvalues[i + 1] = -z;
                i++;
            }

        return schurTransform;
    }

    private Complex cdiv(double xr, double xi, double yr, double yi)
    {
        return (new Complex(xr, xi)).divide(new Complex(yr, yi));
    }

    private void findEigenVectorsFromSchur(SchurTransformer schur)
        throws MathArithmeticException
    {
        double matrixT[][] = schur.getT().getData();
        double matrixP[][] = schur.getP().getData();
        int n = matrixT.length;
        double norm = 0.0D;
        for(int i = 0; i < n; i++)
        {
            for(int j = FastMath.max(i - 1, 0); j < n; j++)
                norm += FastMath.abs(matrixT[i][j]);

        }

        if(Precision.equals(norm, 0.0D, 9.9999999999999998E-013D))
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        double r = 0.0D;
        double s = 0.0D;
        double z = 0.0D;
label0:
        for(int idx = n - 1; idx >= 0; idx--)
        {
            double p = realEigenvalues[idx];
            double q = imagEigenvalues[idx];
            int l;
            if(Precision.equals(q, 0.0D))
            {
                l = idx;
                matrixT[idx][idx] = 1.0D;
                int i = idx - 1;
                do
                {
                    if(i < 0)
                        continue label0;
                    double w = matrixT[i][i] - p;
                    r = 0.0D;
                    for(int j = l; j <= idx; j++)
                        r += matrixT[i][j] * matrixT[j][idx];

                    if(Precision.compareTo(imagEigenvalues[i], 0.0D, 9.9999999999999998E-013D) < 0)
                    {
                        z = w;
                        s = r;
                    } else
                    {
                        l = i;
                        if(Precision.equals(imagEigenvalues[i], 0.0D))
                        {
                            if(w != 0.0D)
                                matrixT[i][idx] = -r / w;
                            else
                                matrixT[i][idx] = -r / (Precision.EPSILON * norm);
                        } else
                        {
                            double x = matrixT[i][i + 1];
                            double y = matrixT[i + 1][i];
                            q = (realEigenvalues[i] - p) * (realEigenvalues[i] - p) + imagEigenvalues[i] * imagEigenvalues[i];
                            double t = (x * s - z * r) / q;
                            matrixT[i][idx] = t;
                            if(FastMath.abs(x) > FastMath.abs(z))
                                matrixT[i + 1][idx] = (-r - w * t) / x;
                            else
                                matrixT[i + 1][idx] = (-s - y * t) / z;
                        }
                        double t = FastMath.abs(matrixT[i][idx]);
                        if(Precision.EPSILON * t * t > 1.0D)
                        {
                            for(int j = i; j <= idx; j++)
                                matrixT[j][idx] /= t;

                        }
                    }
                    i--;
                } while(true);
            }
            if(q >= 0.0D)
                continue;
            l = idx - 1;
            if(FastMath.abs(matrixT[idx][idx - 1]) > FastMath.abs(matrixT[idx - 1][idx]))
            {
                matrixT[idx - 1][idx - 1] = q / matrixT[idx][idx - 1];
                matrixT[idx - 1][idx] = -(matrixT[idx][idx] - p) / matrixT[idx][idx - 1];
            } else
            {
                Complex result = cdiv(0.0D, -matrixT[idx - 1][idx], matrixT[idx - 1][idx - 1] - p, q);
                matrixT[idx - 1][idx - 1] = result.getReal();
                matrixT[idx - 1][idx] = result.getImaginary();
            }
            matrixT[idx][idx - 1] = 0.0D;
            matrixT[idx][idx] = 1.0D;
            for(int i = idx - 2; i >= 0; i--)
            {
                double ra = 0.0D;
                double sa = 0.0D;
                for(int j = l; j <= idx; j++)
                {
                    ra += matrixT[i][j] * matrixT[j][idx - 1];
                    sa += matrixT[i][j] * matrixT[j][idx];
                }

                double w = matrixT[i][i] - p;
                if(Precision.compareTo(imagEigenvalues[i], 0.0D, 9.9999999999999998E-013D) < 0)
                {
                    z = w;
                    r = ra;
                    s = sa;
                    continue;
                }
                l = i;
                if(Precision.equals(imagEigenvalues[i], 0.0D))
                {
                    Complex c = cdiv(-ra, -sa, w, q);
                    matrixT[i][idx - 1] = c.getReal();
                    matrixT[i][idx] = c.getImaginary();
                } else
                {
                    double x = matrixT[i][i + 1];
                    double y = matrixT[i + 1][i];
                    double vr = ((realEigenvalues[i] - p) * (realEigenvalues[i] - p) + imagEigenvalues[i] * imagEigenvalues[i]) - q * q;
                    double vi = (realEigenvalues[i] - p) * 2D * q;
                    if(Precision.equals(vr, 0.0D) && Precision.equals(vi, 0.0D))
                        vr = Precision.EPSILON * norm * (FastMath.abs(w) + FastMath.abs(q) + FastMath.abs(x) + FastMath.abs(y) + FastMath.abs(z));
                    Complex c = cdiv((x * r - z * ra) + q * sa, x * s - z * sa - q * ra, vr, vi);
                    matrixT[i][idx - 1] = c.getReal();
                    matrixT[i][idx] = c.getImaginary();
                    if(FastMath.abs(x) > FastMath.abs(z) + FastMath.abs(q))
                    {
                        matrixT[i + 1][idx - 1] = ((-ra - w * matrixT[i][idx - 1]) + q * matrixT[i][idx]) / x;
                        matrixT[i + 1][idx] = (-sa - w * matrixT[i][idx] - q * matrixT[i][idx - 1]) / x;
                    } else
                    {
                        Complex c2 = cdiv(-r - y * matrixT[i][idx - 1], -s - y * matrixT[i][idx], z, q);
                        matrixT[i + 1][idx - 1] = c2.getReal();
                        matrixT[i + 1][idx] = c2.getImaginary();
                    }
                }
                double t = FastMath.max(FastMath.abs(matrixT[i][idx - 1]), FastMath.abs(matrixT[i][idx]));
                if(Precision.EPSILON * t * t <= 1.0D)
                    continue;
                for(int j = i; j <= idx; j++)
                {
                    matrixT[j][idx - 1] /= t;
                    matrixT[j][idx] /= t;
                }

            }

        }

        for(int j = n - 1; j >= 0; j--)
        {
            for(int i = 0; i <= n - 1; i++)
            {
                z = 0.0D;
                for(int k = 0; k <= FastMath.min(j, n - 1); k++)
                    z += matrixP[i][k] * matrixT[k][j];

                matrixP[i][j] = z;
            }

        }

        eigenvectors = new ArrayRealVector[n];
        double tmp[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
                tmp[j] = matrixP[j][i];

            eigenvectors[i] = new ArrayRealVector(tmp);
        }

    }

    private static final double EPSILON = 9.9999999999999998E-013D;
    private byte maxIter;
    private double main[];
    private double secondary[];
    private TriDiagonalTransformer transformer;
    private double realEigenvalues[];
    private double imagEigenvalues[];
    private ArrayRealVector eigenvectors[];
    private RealMatrix cachedV;
    private RealMatrix cachedD;
    private RealMatrix cachedVt;
    private final boolean isSymmetric;
}
