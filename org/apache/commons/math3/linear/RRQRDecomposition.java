// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RRQRDecomposition.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            QRDecomposition, MatrixUtils, RealMatrix, DecompositionSolver, 
//            RealVector

public class RRQRDecomposition extends QRDecomposition
{
    private static class Solver
        implements DecompositionSolver
    {

        public boolean isNonSingular()
        {
            return upper.isNonSingular();
        }

        public RealVector solve(RealVector b)
        {
            return p.operate(upper.solve(b));
        }

        public RealMatrix solve(RealMatrix b)
        {
            return p.multiply(upper.solve(b));
        }

        public RealMatrix getInverse()
        {
            return solve(MatrixUtils.createRealIdentityMatrix(p.getRowDimension()));
        }

        private final DecompositionSolver upper;
        private RealMatrix p;

        private Solver(DecompositionSolver upper, RealMatrix p)
        {
            this.upper = upper;
            this.p = p;
        }

    }


    public RRQRDecomposition(RealMatrix matrix)
    {
        this(matrix, 0.0D);
    }

    public RRQRDecomposition(RealMatrix matrix, double threshold)
    {
        super(matrix, threshold);
    }

    protected void decompose(double qrt[][])
    {
        p = new int[qrt.length];
        for(int i = 0; i < p.length; i++)
            p[i] = i;

        super.decompose(qrt);
    }

    protected void performHouseholderReflection(int minor, double qrt[][])
    {
        double l2NormSquaredMax = 0.0D;
        int l2NormSquaredMaxIndex = minor;
        for(int i = minor; i < qrt.length; i++)
        {
            double l2NormSquared = 0.0D;
            for(int j = 0; j < qrt[i].length; j++)
                l2NormSquared += qrt[i][j] * qrt[i][j];

            if(l2NormSquared > l2NormSquaredMax)
            {
                l2NormSquaredMax = l2NormSquared;
                l2NormSquaredMaxIndex = i;
            }
        }

        if(l2NormSquaredMaxIndex != minor)
        {
            double tmp1[] = qrt[minor];
            qrt[minor] = qrt[l2NormSquaredMaxIndex];
            qrt[l2NormSquaredMaxIndex] = tmp1;
            int tmp2 = p[minor];
            p[minor] = p[l2NormSquaredMaxIndex];
            p[l2NormSquaredMaxIndex] = tmp2;
        }
        super.performHouseholderReflection(minor, qrt);
    }

    public RealMatrix getP()
    {
        if(cachedP == null)
        {
            int n = p.length;
            cachedP = MatrixUtils.createRealMatrix(n, n);
            for(int i = 0; i < n; i++)
                cachedP.setEntry(p[i], i, 1.0D);

        }
        return cachedP;
    }

    public int getRank(double dropThreshold)
    {
        RealMatrix r = getR();
        int rows = r.getRowDimension();
        int columns = r.getColumnDimension();
        int rank = 1;
        double lastNorm = r.getFrobeniusNorm();
        double rNorm = lastNorm;
        do
        {
            if(rank >= FastMath.min(rows, columns))
                break;
            double thisNorm = r.getSubMatrix(rank, rows - 1, rank, columns - 1).getFrobeniusNorm();
            if(thisNorm == 0.0D || (thisNorm / lastNorm) * rNorm < dropThreshold)
                break;
            lastNorm = thisNorm;
            rank++;
        } while(true);
        return rank;
    }

    public DecompositionSolver getSolver()
    {
        return new Solver(super.getSolver(), getP());
    }

    private int p[];
    private RealMatrix cachedP;
}
