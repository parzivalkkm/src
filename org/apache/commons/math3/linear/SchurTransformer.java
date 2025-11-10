// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SchurTransformer.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareMatrixException, HessenbergTransformer, RealMatrix, MatrixUtils

class SchurTransformer
{
    private static class ShiftInfo
    {

        double x;
        double y;
        double w;
        double exShift;

        private ShiftInfo()
        {
        }

    }


    public SchurTransformer(RealMatrix matrix)
    {
        epsilon = Precision.EPSILON;
        if(!matrix.isSquare())
        {
            throw new NonSquareMatrixException(matrix.getRowDimension(), matrix.getColumnDimension());
        } else
        {
            HessenbergTransformer transformer = new HessenbergTransformer(matrix);
            matrixT = transformer.getH().getData();
            matrixP = transformer.getP().getData();
            cachedT = null;
            cachedP = null;
            cachedPt = null;
            transform();
            return;
        }
    }

    public RealMatrix getP()
    {
        if(cachedP == null)
            cachedP = MatrixUtils.createRealMatrix(matrixP);
        return cachedP;
    }

    public RealMatrix getPT()
    {
        if(cachedPt == null)
            cachedPt = getP().transpose();
        return cachedPt;
    }

    public RealMatrix getT()
    {
        if(cachedT == null)
            cachedT = MatrixUtils.createRealMatrix(matrixT);
        return cachedT;
    }

    private void transform()
    {
        int n = matrixT.length;
        double norm = getNorm();
        ShiftInfo shift = new ShiftInfo();
        int iteration = 0;
        for(int iu = n - 1; iu >= 0;)
        {
            int il = findSmallSubDiagonalElement(iu, norm);
            if(il == iu)
            {
                matrixT[iu][iu] += shift.exShift;
                iu--;
                iteration = 0;
            } else
            if(il == iu - 1)
            {
                double p = (matrixT[iu - 1][iu - 1] - matrixT[iu][iu]) / 2D;
                double q = p * p + matrixT[iu][iu - 1] * matrixT[iu - 1][iu];
                matrixT[iu][iu] += shift.exShift;
                matrixT[iu - 1][iu - 1] += shift.exShift;
                if(q >= 0.0D)
                {
                    double z = FastMath.sqrt(FastMath.abs(q));
                    if(p >= 0.0D)
                        z = p + z;
                    else
                        z = p - z;
                    double x = matrixT[iu][iu - 1];
                    double s = FastMath.abs(x) + FastMath.abs(z);
                    p = x / s;
                    q = z / s;
                    double r = FastMath.sqrt(p * p + q * q);
                    p /= r;
                    q /= r;
                    for(int j = iu - 1; j < n; j++)
                    {
                        z = matrixT[iu - 1][j];
                        matrixT[iu - 1][j] = q * z + p * matrixT[iu][j];
                        matrixT[iu][j] = q * matrixT[iu][j] - p * z;
                    }

                    for(int i = 0; i <= iu; i++)
                    {
                        z = matrixT[i][iu - 1];
                        matrixT[i][iu - 1] = q * z + p * matrixT[i][iu];
                        matrixT[i][iu] = q * matrixT[i][iu] - p * z;
                    }

                    for(int i = 0; i <= n - 1; i++)
                    {
                        z = matrixP[i][iu - 1];
                        matrixP[i][iu - 1] = q * z + p * matrixP[i][iu];
                        matrixP[i][iu] = q * matrixP[i][iu] - p * z;
                    }

                }
                iu -= 2;
                iteration = 0;
            } else
            {
                computeShift(il, iu, iteration, shift);
                if(++iteration > 100)
                    throw new MaxCountExceededException(LocalizedFormats.CONVERGENCE_FAILED, Integer.valueOf(100), new Object[0]);
                double hVec[] = new double[3];
                int im = initQRStep(il, iu, shift, hVec);
                performDoubleQRStep(il, im, iu, shift, hVec);
            }
        }

    }

    private double getNorm()
    {
        double norm = 0.0D;
        for(int i = 0; i < matrixT.length; i++)
        {
            for(int j = FastMath.max(i - 1, 0); j < matrixT.length; j++)
                norm += FastMath.abs(matrixT[i][j]);

        }

        return norm;
    }

    private int findSmallSubDiagonalElement(int startIdx, double norm)
    {
        int l = startIdx;
        do
        {
            if(l <= 0)
                break;
            double s = FastMath.abs(matrixT[l - 1][l - 1]) + FastMath.abs(matrixT[l][l]);
            if(s == 0.0D)
                s = norm;
            if(FastMath.abs(matrixT[l][l - 1]) < epsilon * s)
                break;
            l--;
        } while(true);
        return l;
    }

    private void computeShift(int l, int idx, int iteration, ShiftInfo shift)
    {
        shift.x = matrixT[idx][idx];
        shift.y = shift.w = 0.0D;
        if(l < idx)
        {
            shift.y = matrixT[idx - 1][idx - 1];
            shift.w = matrixT[idx][idx - 1] * matrixT[idx - 1][idx];
        }
        if(iteration == 10)
        {
            shift.exShift += shift.x;
            for(int i = 0; i <= idx; i++)
                matrixT[i][i] -= shift.x;

            double s = FastMath.abs(matrixT[idx][idx - 1]) + FastMath.abs(matrixT[idx - 1][idx - 2]);
            shift.x = 0.75D * s;
            shift.y = 0.75D * s;
            shift.w = -0.4375D * s * s;
        }
        if(iteration == 30)
        {
            double s = (shift.y - shift.x) / 2D;
            s = s * s + shift.w;
            if(s > 0.0D)
            {
                s = FastMath.sqrt(s);
                if(shift.y < shift.x)
                    s = -s;
                s = shift.x - shift.w / ((shift.y - shift.x) / 2D + s);
                for(int i = 0; i <= idx; i++)
                    matrixT[i][i] -= s;

                shift.exShift += s;
                shift.x = shift.y = shift.w = 0.96399999999999997D;
            }
        }
    }

    private int initQRStep(int il, int iu, ShiftInfo shift, double hVec[])
    {
        int im = iu - 2;
        do
        {
            if(im < il)
                break;
            double z = matrixT[im][im];
            double r = shift.x - z;
            double s = shift.y - z;
            hVec[0] = (r * s - shift.w) / matrixT[im + 1][im] + matrixT[im][im + 1];
            hVec[1] = matrixT[im + 1][im + 1] - z - r - s;
            hVec[2] = matrixT[im + 2][im + 1];
            if(im == il)
                break;
            double lhs = FastMath.abs(matrixT[im][im - 1]) * (FastMath.abs(hVec[1]) + FastMath.abs(hVec[2]));
            double rhs = FastMath.abs(hVec[0]) * (FastMath.abs(matrixT[im - 1][im - 1]) + FastMath.abs(z) + FastMath.abs(matrixT[im + 1][im + 1]));
            if(lhs < epsilon * rhs)
                break;
            im--;
        } while(true);
        return im;
    }

    private void performDoubleQRStep(int il, int im, int iu, ShiftInfo shift, double hVec[])
    {
        int n = matrixT.length;
        double p = hVec[0];
        double q = hVec[1];
        double r = hVec[2];
label0:
        for(int k = im; k <= iu - 1; k++)
        {
            boolean notlast = k != iu - 1;
            if(k != im)
            {
                p = matrixT[k][k - 1];
                q = matrixT[k + 1][k - 1];
                r = notlast ? matrixT[k + 2][k - 1] : 0.0D;
                shift.x = FastMath.abs(p) + FastMath.abs(q) + FastMath.abs(r);
                if(Precision.equals(shift.x, 0.0D, epsilon))
                    continue;
                p /= shift.x;
                q /= shift.x;
                r /= shift.x;
            }
            double s = FastMath.sqrt(p * p + q * q + r * r);
            if(p < 0.0D)
                s = -s;
            if(s == 0.0D)
                continue;
            if(k != im)
                matrixT[k][k - 1] = -s * shift.x;
            else
            if(il != im)
                matrixT[k][k - 1] = -matrixT[k][k - 1];
            p += s;
            shift.x = p / s;
            shift.y = q / s;
            double z = r / s;
            q /= p;
            r /= p;
            for(int j = k; j < n; j++)
            {
                p = matrixT[k][j] + q * matrixT[k + 1][j];
                if(notlast)
                {
                    p += r * matrixT[k + 2][j];
                    matrixT[k + 2][j] -= p * z;
                }
                matrixT[k][j] -= p * shift.x;
                matrixT[k + 1][j] -= p * shift.y;
            }

            for(int i = 0; i <= FastMath.min(iu, k + 3); i++)
            {
                p = shift.x * matrixT[i][k] + shift.y * matrixT[i][k + 1];
                if(notlast)
                {
                    p += z * matrixT[i][k + 2];
                    matrixT[i][k + 2] -= p * r;
                }
                matrixT[i][k] -= p;
                matrixT[i][k + 1] -= p * q;
            }

            int high = matrixT.length - 1;
            int i = 0;
            do
            {
                if(i > high)
                    continue label0;
                p = shift.x * matrixP[i][k] + shift.y * matrixP[i][k + 1];
                if(notlast)
                {
                    p += z * matrixP[i][k + 2];
                    matrixP[i][k + 2] -= p * r;
                }
                matrixP[i][k] -= p;
                matrixP[i][k + 1] -= p * q;
                i++;
            } while(true);
        }

        for(int i = im + 2; i <= iu; i++)
        {
            matrixT[i][i - 2] = 0.0D;
            if(i > im + 2)
                matrixT[i][i - 3] = 0.0D;
        }

    }

    private static final int MAX_ITERATIONS = 100;
    private final double matrixP[][];
    private final double matrixT[][];
    private RealMatrix cachedP;
    private RealMatrix cachedT;
    private RealMatrix cachedPt;
    private final double epsilon;
}
