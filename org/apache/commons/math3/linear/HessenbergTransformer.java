// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HessenbergTransformer.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareMatrixException, RealMatrix, MatrixUtils

class HessenbergTransformer
{

    public HessenbergTransformer(RealMatrix matrix)
    {
        if(!matrix.isSquare())
        {
            throw new NonSquareMatrixException(matrix.getRowDimension(), matrix.getColumnDimension());
        } else
        {
            int m = matrix.getRowDimension();
            householderVectors = matrix.getData();
            ort = new double[m];
            cachedP = null;
            cachedPt = null;
            cachedH = null;
            transform();
            return;
        }
    }

    public RealMatrix getP()
    {
        if(cachedP == null)
        {
            int n = householderVectors.length;
            int high = n - 1;
            double pa[][] = new double[n][n];
            for(int i = 0; i < n; i++)
            {
                for(int j = 0; j < n; j++)
                    pa[i][j] = i != j ? 0.0D : 1.0D;

            }

label0:
            for(int m = high - 1; m >= 1; m--)
            {
                if(householderVectors[m][m - 1] == 0.0D)
                    continue;
                for(int i = m + 1; i <= high; i++)
                    ort[i] = householderVectors[i][m - 1];

                int j = m;
                do
                {
                    if(j > high)
                        continue label0;
                    double g = 0.0D;
                    for(int i = m; i <= high; i++)
                        g += ort[i] * pa[i][j];

                    g = g / ort[m] / householderVectors[m][m - 1];
                    for(int i = m; i <= high; i++)
                        pa[i][j] += g * ort[i];

                    j++;
                } while(true);
            }

            cachedP = MatrixUtils.createRealMatrix(pa);
        }
        return cachedP;
    }

    public RealMatrix getPT()
    {
        if(cachedPt == null)
            cachedPt = getP().transpose();
        return cachedPt;
    }

    public RealMatrix getH()
    {
        if(cachedH == null)
        {
            int m = householderVectors.length;
            double h[][] = new double[m][m];
            for(int i = 0; i < m; i++)
            {
                if(i > 0)
                    h[i][i - 1] = householderVectors[i][i - 1];
                for(int j = i; j < m; j++)
                    h[i][j] = householderVectors[i][j];

            }

            cachedH = MatrixUtils.createRealMatrix(h);
        }
        return cachedH;
    }

    double[][] getHouseholderVectorsRef()
    {
        return householderVectors;
    }

    private void transform()
    {
        int n = householderVectors.length;
        int high = n - 1;
        for(int m = 1; m <= high - 1; m++)
        {
            double scale = 0.0D;
            for(int i = m; i <= high; i++)
                scale += FastMath.abs(householderVectors[i][m - 1]);

            if(Precision.equals(scale, 0.0D))
                continue;
            double h = 0.0D;
            for(int i = high; i >= m; i--)
            {
                ort[i] = householderVectors[i][m - 1] / scale;
                h += ort[i] * ort[i];
            }

            double g = ort[m] <= 0.0D ? FastMath.sqrt(h) : -FastMath.sqrt(h);
            h -= ort[m] * g;
            ort[m] -= g;
            for(int j = m; j < n; j++)
            {
                double f = 0.0D;
                for(int i = high; i >= m; i--)
                    f += ort[i] * householderVectors[i][j];

                f /= h;
                for(int i = m; i <= high; i++)
                    householderVectors[i][j] -= f * ort[i];

            }

            for(int i = 0; i <= high; i++)
            {
                double f = 0.0D;
                for(int j = high; j >= m; j--)
                    f += ort[j] * householderVectors[i][j];

                f /= h;
                for(int j = m; j <= high; j++)
                    householderVectors[i][j] -= f * ort[j];

            }

            ort[m] = scale * ort[m];
            householderVectors[m][m - 1] = scale * g;
        }

    }

    private final double householderVectors[][];
    private final double ort[];
    private RealMatrix cachedP;
    private RealMatrix cachedPt;
    private RealMatrix cachedH;
}
