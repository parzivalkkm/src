// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldLUDecompositionImpl.java

package org.apache.commons.math.linear;

import java.lang.reflect.Array;
import org.apache.commons.math.*;

// Referenced classes of package org.apache.commons.math.linear:
//            NonSquareMatrixException, Array2DRowFieldMatrix, FieldLUDecomposition, FieldMatrix, 
//            FieldDecompositionSolver, SingularMatrixException, ArrayFieldVector, InvalidMatrixException, 
//            FieldVector

public class FieldLUDecompositionImpl
    implements FieldLUDecomposition
{
    private static class Solver
        implements FieldDecompositionSolver
    {

        public boolean isNonSingular()
        {
            return !singular;
        }

        public FieldElement[] solve(FieldElement b[])
            throws IllegalArgumentException, InvalidMatrixException
        {
            int m = pivot.length;
            if(b.length != m)
                throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                    Integer.valueOf(b.length), Integer.valueOf(m)
                });
            if(singular)
                throw new SingularMatrixException();
            FieldElement bp[] = (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), m);
            for(int row = 0; row < m; row++)
                bp[row] = b[pivot[row]];

            for(int col = 0; col < m; col++)
            {
                FieldElement bpCol = bp[col];
                for(int i = col + 1; i < m; i++)
                    bp[i] = (FieldElement)bp[i].subtract(bpCol.multiply(lu[i][col]));

            }

            for(int col = m - 1; col >= 0; col--)
            {
                bp[col] = (FieldElement)bp[col].divide(lu[col][col]);
                FieldElement bpCol = bp[col];
                for(int i = 0; i < col; i++)
                    bp[i] = (FieldElement)bp[i].subtract(bpCol.multiply(lu[i][col]));

            }

            return bp;
        }

        public FieldVector solve(FieldVector b)
            throws IllegalArgumentException, InvalidMatrixException
        {
            int m;
            FieldElement bp[];
            int row;
            try
            {
                return solve((ArrayFieldVector)b);
            }
            catch(ClassCastException cce)
            {
                m = pivot.length;
                if(b.getDimension() != m)
                    throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                        Integer.valueOf(b.getDimension()), Integer.valueOf(m)
                    });
                if(singular)
                    throw new SingularMatrixException();
                bp = (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), m);
                row = 0;
            }
            for(; row < m; row++)
                bp[row] = b.getEntry(pivot[row]);

            for(int col = 0; col < m; col++)
            {
                FieldElement bpCol = bp[col];
                for(int i = col + 1; i < m; i++)
                    bp[i] = (FieldElement)bp[i].subtract(bpCol.multiply(lu[i][col]));

            }

            for(int col = m - 1; col >= 0; col--)
            {
                bp[col] = (FieldElement)bp[col].divide(lu[col][col]);
                FieldElement bpCol = bp[col];
                for(int i = 0; i < col; i++)
                    bp[i] = (FieldElement)bp[i].subtract(bpCol.multiply(lu[i][col]));

            }

            return new ArrayFieldVector(bp, false);
        }

        public ArrayFieldVector solve(ArrayFieldVector b)
            throws IllegalArgumentException, InvalidMatrixException
        {
            return new ArrayFieldVector(solve(b.getDataRef()), false);
        }

        public FieldMatrix solve(FieldMatrix b)
            throws IllegalArgumentException, InvalidMatrixException
        {
            int m = pivot.length;
            if(b.getRowDimension() != m)
                throw MathRuntimeException.createIllegalArgumentException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                    Integer.valueOf(b.getRowDimension()), Integer.valueOf(b.getColumnDimension()), Integer.valueOf(m), "n"
                });
            if(singular)
                throw new SingularMatrixException();
            int nColB = b.getColumnDimension();
            FieldElement bp[][] = (FieldElement[][])(FieldElement[][])Array.newInstance(((FieldElement)field.getZero()).getClass(), new int[] {
                m, nColB
            });
            for(int row = 0; row < m; row++)
            {
                FieldElement bpRow[] = bp[row];
                int pRow = pivot[row];
                for(int col = 0; col < nColB; col++)
                    bpRow[col] = b.getEntry(pRow, col);

            }

            for(int col = 0; col < m; col++)
            {
                FieldElement bpCol[] = bp[col];
                for(int i = col + 1; i < m; i++)
                {
                    FieldElement bpI[] = bp[i];
                    FieldElement luICol = lu[i][col];
                    for(int j = 0; j < nColB; j++)
                        bpI[j] = (FieldElement)bpI[j].subtract(bpCol[j].multiply(luICol));

                }

            }

            for(int col = m - 1; col >= 0; col--)
            {
                FieldElement bpCol[] = bp[col];
                FieldElement luDiag = lu[col][col];
                for(int j = 0; j < nColB; j++)
                    bpCol[j] = (FieldElement)bpCol[j].divide(luDiag);

                for(int i = 0; i < col; i++)
                {
                    FieldElement bpI[] = bp[i];
                    FieldElement luICol = lu[i][col];
                    for(int j = 0; j < nColB; j++)
                        bpI[j] = (FieldElement)bpI[j].subtract(bpCol[j].multiply(luICol));

                }

            }

            return new Array2DRowFieldMatrix(bp, false);
        }

        public FieldMatrix getInverse()
            throws InvalidMatrixException
        {
            int m = pivot.length;
            FieldElement one = (FieldElement)field.getOne();
            FieldMatrix identity = new Array2DRowFieldMatrix(field, m, m);
            for(int i = 0; i < m; i++)
                identity.setEntry(i, i, one);

            return solve(identity);
        }

        private static final long serialVersionUID = 0xa7d53c48ff1478a2L;
        private final Field field;
        private final FieldElement lu[][];
        private final int pivot[];
        private final boolean singular;

        private Solver(Field field, FieldElement lu[][], int pivot[], boolean singular)
        {
            this.field = field;
            this.lu = lu;
            this.pivot = pivot;
            this.singular = singular;
        }

    }


    public FieldLUDecompositionImpl(FieldMatrix matrix)
        throws NonSquareMatrixException
    {
        if(!matrix.isSquare())
            throw new NonSquareMatrixException(matrix.getRowDimension(), matrix.getColumnDimension());
        int m = matrix.getColumnDimension();
        field = matrix.getField();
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
            FieldElement sum = (FieldElement)field.getZero();
            for(int row = 0; row < col; row++)
            {
                FieldElement luRow[] = lu[row];
                sum = luRow[col];
                for(int i = 0; i < row; i++)
                    sum = (FieldElement)sum.subtract(luRow[i].multiply(lu[i][col]));

                luRow[col] = sum;
            }

            int nonZero = col;
            for(int row = col; row < m; row++)
            {
                FieldElement luRow[] = lu[row];
                sum = luRow[col];
                for(int i = 0; i < col; i++)
                    sum = (FieldElement)sum.subtract(luRow[i].multiply(lu[i][col]));

                luRow[col] = sum;
                if(lu[nonZero][col].equals(field.getZero()))
                    nonZero++;
            }

            if(nonZero >= m)
            {
                singular = true;
                return;
            }
            if(nonZero != col)
            {
                FieldElement tmp = (FieldElement)field.getZero();
                for(int i = 0; i < m; i++)
                {
                    tmp = lu[nonZero][i];
                    lu[nonZero][i] = lu[col][i];
                    lu[col][i] = tmp;
                }

                int temp = pivot[nonZero];
                pivot[nonZero] = pivot[col];
                pivot[col] = temp;
                even = !even;
            }
            FieldElement luDiag = lu[col][col];
            for(int row = col + 1; row < m; row++)
            {
                FieldElement luRow[] = lu[row];
                luRow[col] = (FieldElement)luRow[col].divide(luDiag);
            }

        }

    }

    public FieldMatrix getL()
    {
        if(cachedL == null && !singular)
        {
            int m = pivot.length;
            cachedL = new Array2DRowFieldMatrix(field, m, m);
            for(int i = 0; i < m; i++)
            {
                FieldElement luI[] = lu[i];
                for(int j = 0; j < i; j++)
                    cachedL.setEntry(i, j, luI[j]);

                cachedL.setEntry(i, i, (FieldElement)field.getOne());
            }

        }
        return cachedL;
    }

    public FieldMatrix getU()
    {
        if(cachedU == null && !singular)
        {
            int m = pivot.length;
            cachedU = new Array2DRowFieldMatrix(field, m, m);
            for(int i = 0; i < m; i++)
            {
                FieldElement luI[] = lu[i];
                for(int j = i; j < m; j++)
                    cachedU.setEntry(i, j, luI[j]);

            }

        }
        return cachedU;
    }

    public FieldMatrix getP()
    {
        if(cachedP == null && !singular)
        {
            int m = pivot.length;
            cachedP = new Array2DRowFieldMatrix(field, m, m);
            for(int i = 0; i < m; i++)
                cachedP.setEntry(i, pivot[i], (FieldElement)field.getOne());

        }
        return cachedP;
    }

    public int[] getPivot()
    {
        return (int[])pivot.clone();
    }

    public FieldElement getDeterminant()
    {
        if(singular)
            return (FieldElement)field.getZero();
        int m = pivot.length;
        FieldElement determinant = even ? (FieldElement)field.getOne() : (FieldElement)((FieldElement)field.getZero()).subtract(field.getOne());
        for(int i = 0; i < m; i++)
            determinant = (FieldElement)determinant.multiply(lu[i][i]);

        return determinant;
    }

    public FieldDecompositionSolver getSolver()
    {
        return new Solver(field, lu, pivot, singular);
    }

    private final Field field;
    private FieldElement lu[][];
    private int pivot[];
    private boolean even;
    private boolean singular;
    private FieldMatrix cachedL;
    private FieldMatrix cachedU;
    private FieldMatrix cachedP;
}
