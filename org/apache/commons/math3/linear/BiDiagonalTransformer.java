// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDiagonalTransformer.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealMatrix, MatrixUtils

class BiDiagonalTransformer
{

    public BiDiagonalTransformer(RealMatrix matrix)
    {
        int m = matrix.getRowDimension();
        int n = matrix.getColumnDimension();
        int p = FastMath.min(m, n);
        householderVectors = matrix.getData();
        main = new double[p];
        secondary = new double[p - 1];
        cachedU = null;
        cachedB = null;
        cachedV = null;
        if(m >= n)
            transformToUpperBiDiagonal();
        else
            transformToLowerBiDiagonal();
    }

    public RealMatrix getU()
    {
        if(cachedU == null)
        {
            int m = householderVectors.length;
            int n = householderVectors[0].length;
            int p = main.length;
            int diagOffset = m < n ? 1 : 0;
            double diagonal[] = m < n ? secondary : main;
            double ua[][] = new double[m][m];
            for(int k = m - 1; k >= p; k--)
                ua[k][k] = 1.0D;

label0:
            for(int k = p - 1; k >= diagOffset; k--)
            {
                double hK[] = householderVectors[k];
                ua[k][k] = 1.0D;
                if(hK[k - diagOffset] == 0.0D)
                    continue;
                int j = k;
                do
                {
                    if(j >= m)
                        continue label0;
                    double alpha = 0.0D;
                    for(int i = k; i < m; i++)
                        alpha -= ua[i][j] * householderVectors[i][k - diagOffset];

                    alpha /= diagonal[k - diagOffset] * hK[k - diagOffset];
                    for(int i = k; i < m; i++)
                        ua[i][j] += -alpha * householderVectors[i][k - diagOffset];

                    j++;
                } while(true);
            }

            if(diagOffset > 0)
                ua[0][0] = 1.0D;
            cachedU = MatrixUtils.createRealMatrix(ua);
        }
        return cachedU;
    }

    public RealMatrix getB()
    {
        if(cachedB == null)
        {
            int m = householderVectors.length;
            int n = householderVectors[0].length;
            double ba[][] = new double[m][n];
            for(int i = 0; i < main.length; i++)
            {
                ba[i][i] = main[i];
                if(m < n)
                {
                    if(i > 0)
                        ba[i][i - 1] = secondary[i - 1];
                    continue;
                }
                if(i < main.length - 1)
                    ba[i][i + 1] = secondary[i];
            }

            cachedB = MatrixUtils.createRealMatrix(ba);
        }
        return cachedB;
    }

    public RealMatrix getV()
    {
        if(cachedV == null)
        {
            int m = householderVectors.length;
            int n = householderVectors[0].length;
            int p = main.length;
            int diagOffset = m < n ? 0 : 1;
            double diagonal[] = m < n ? main : secondary;
            double va[][] = new double[n][n];
            for(int k = n - 1; k >= p; k--)
                va[k][k] = 1.0D;

label0:
            for(int k = p - 1; k >= diagOffset; k--)
            {
                double hK[] = householderVectors[k - diagOffset];
                va[k][k] = 1.0D;
                if(hK[k] == 0.0D)
                    continue;
                int j = k;
                do
                {
                    if(j >= n)
                        continue label0;
                    double beta = 0.0D;
                    for(int i = k; i < n; i++)
                        beta -= va[i][j] * hK[i];

                    beta /= diagonal[k - diagOffset] * hK[k];
                    for(int i = k; i < n; i++)
                        va[i][j] += -beta * hK[i];

                    j++;
                } while(true);
            }

            if(diagOffset > 0)
                va[0][0] = 1.0D;
            cachedV = MatrixUtils.createRealMatrix(va);
        }
        return cachedV;
    }

    double[][] getHouseholderVectorsRef()
    {
        return householderVectors;
    }

    double[] getMainDiagonalRef()
    {
        return main;
    }

    double[] getSecondaryDiagonalRef()
    {
        return secondary;
    }

    boolean isUpperBiDiagonal()
    {
        return householderVectors.length >= householderVectors[0].length;
    }

    private void transformToUpperBiDiagonal()
    {
        int m = householderVectors.length;
        int n = householderVectors[0].length;
label0:
        for(int k = 0; k < n; k++)
        {
            double xNormSqr = 0.0D;
            for(int i = k; i < m; i++)
            {
                double c = householderVectors[i][k];
                xNormSqr += c * c;
            }

            double hK[] = householderVectors[k];
            double a = hK[k] <= 0.0D ? FastMath.sqrt(xNormSqr) : -FastMath.sqrt(xNormSqr);
            main[k] = a;
            if(a != 0.0D)
            {
                hK[k] -= a;
                for(int j = k + 1; j < n; j++)
                {
                    double alpha = 0.0D;
                    for(int i = k; i < m; i++)
                    {
                        double hI[] = householderVectors[i];
                        alpha -= hI[j] * hI[k];
                    }

                    alpha /= a * householderVectors[k][k];
                    for(int i = k; i < m; i++)
                    {
                        double hI[] = householderVectors[i];
                        hI[j] -= alpha * hI[k];
                    }

                }

            }
            if(k >= n - 1)
                continue;
            xNormSqr = 0.0D;
            for(int j = k + 1; j < n; j++)
            {
                double c = hK[j];
                xNormSqr += c * c;
            }

            double b = hK[k + 1] <= 0.0D ? FastMath.sqrt(xNormSqr) : -FastMath.sqrt(xNormSqr);
            secondary[k] = b;
            if(b == 0.0D)
                continue;
            hK[k + 1] -= b;
            int i = k + 1;
            do
            {
                if(i >= m)
                    continue label0;
                double hI[] = householderVectors[i];
                double beta = 0.0D;
                for(int j = k + 1; j < n; j++)
                    beta -= hI[j] * hK[j];

                beta /= b * hK[k + 1];
                for(int j = k + 1; j < n; j++)
                    hI[j] -= beta * hK[j];

                i++;
            } while(true);
        }

    }

    private void transformToLowerBiDiagonal()
    {
        int m = householderVectors.length;
        int n = householderVectors[0].length;
label0:
        for(int k = 0; k < m; k++)
        {
            double hK[] = householderVectors[k];
            double xNormSqr = 0.0D;
            for(int j = k; j < n; j++)
            {
                double c = hK[j];
                xNormSqr += c * c;
            }

            double a = hK[k] <= 0.0D ? FastMath.sqrt(xNormSqr) : -FastMath.sqrt(xNormSqr);
            main[k] = a;
            if(a != 0.0D)
            {
                hK[k] -= a;
                for(int i = k + 1; i < m; i++)
                {
                    double hI[] = householderVectors[i];
                    double alpha = 0.0D;
                    for(int j = k; j < n; j++)
                        alpha -= hI[j] * hK[j];

                    alpha /= a * householderVectors[k][k];
                    for(int j = k; j < n; j++)
                        hI[j] -= alpha * hK[j];

                }

            }
            if(k >= m - 1)
                continue;
            double hKp1[] = householderVectors[k + 1];
            xNormSqr = 0.0D;
            for(int i = k + 1; i < m; i++)
            {
                double c = householderVectors[i][k];
                xNormSqr += c * c;
            }

            double b = hKp1[k] <= 0.0D ? FastMath.sqrt(xNormSqr) : -FastMath.sqrt(xNormSqr);
            secondary[k] = b;
            if(b == 0.0D)
                continue;
            hKp1[k] -= b;
            int j = k + 1;
            do
            {
                if(j >= n)
                    continue label0;
                double beta = 0.0D;
                for(int i = k + 1; i < m; i++)
                {
                    double hI[] = householderVectors[i];
                    beta -= hI[j] * hI[k];
                }

                beta /= b * hKp1[k];
                for(int i = k + 1; i < m; i++)
                {
                    double hI[] = householderVectors[i];
                    hI[j] -= beta * hI[k];
                }

                j++;
            } while(true);
        }

    }

    private final double householderVectors[][];
    private final double main[];
    private final double secondary[];
    private RealMatrix cachedU;
    private RealMatrix cachedB;
    private RealMatrix cachedV;
}
