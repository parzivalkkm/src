// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayFieldVector.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            Array2DRowFieldMatrix, FieldVector, FieldMatrix, FieldVectorPreservingVisitor, 
//            FieldVectorChangingVisitor

public class ArrayFieldVector
    implements FieldVector, Serializable
{

    public ArrayFieldVector(Field field)
    {
        this(field, 0);
    }

    public ArrayFieldVector(Field field, int size)
    {
        this.field = field;
        data = (FieldElement[])MathArrays.buildArray(field, size);
    }

    public ArrayFieldVector(int size, FieldElement preset)
    {
        this(preset.getField(), size);
        Arrays.fill(data, preset);
    }

    public ArrayFieldVector(FieldElement d[])
        throws NullArgumentException, ZeroException
    {
        MathUtils.checkNotNull(d);
        try
        {
            field = d[0].getField();
            data = (FieldElement[])d.clone();
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw new ZeroException(LocalizedFormats.VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT, new Object[0]);
        }
    }

    public ArrayFieldVector(Field field, FieldElement d[])
        throws NullArgumentException
    {
        MathUtils.checkNotNull(d);
        this.field = field;
        data = (FieldElement[])d.clone();
    }

    public ArrayFieldVector(FieldElement d[], boolean copyArray)
        throws NullArgumentException, ZeroException
    {
        MathUtils.checkNotNull(d);
        if(d.length == 0)
        {
            throw new ZeroException(LocalizedFormats.VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT, new Object[0]);
        } else
        {
            field = d[0].getField();
            data = copyArray ? (FieldElement[])d.clone() : d;
            return;
        }
    }

    public ArrayFieldVector(Field field, FieldElement d[], boolean copyArray)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(d);
        this.field = field;
        data = copyArray ? (FieldElement[])d.clone() : d;
    }

    public ArrayFieldVector(FieldElement d[], int pos, int size)
        throws NullArgumentException, NumberIsTooLargeException
    {
        MathUtils.checkNotNull(d);
        if(d.length < pos + size)
        {
            throw new NumberIsTooLargeException(Integer.valueOf(pos + size), Integer.valueOf(d.length), true);
        } else
        {
            field = d[0].getField();
            data = (FieldElement[])MathArrays.buildArray(field, size);
            System.arraycopy(d, pos, data, 0, size);
            return;
        }
    }

    public ArrayFieldVector(Field field, FieldElement d[], int pos, int size)
        throws NullArgumentException, NumberIsTooLargeException
    {
        MathUtils.checkNotNull(d);
        if(d.length < pos + size)
        {
            throw new NumberIsTooLargeException(Integer.valueOf(pos + size), Integer.valueOf(d.length), true);
        } else
        {
            this.field = field;
            data = (FieldElement[])MathArrays.buildArray(field, size);
            System.arraycopy(d, pos, data, 0, size);
            return;
        }
    }

    public ArrayFieldVector(FieldVector v)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v);
        field = v.getField();
        data = (FieldElement[])MathArrays.buildArray(field, v.getDimension());
        for(int i = 0; i < data.length; i++)
            data[i] = v.getEntry(i);

    }

    public ArrayFieldVector(ArrayFieldVector v)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v);
        field = v.getField();
        data = (FieldElement[])v.data.clone();
    }

    public ArrayFieldVector(ArrayFieldVector v, boolean deep)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v);
        field = v.getField();
        data = deep ? (FieldElement[])v.data.clone() : v.data;
    }

    /**
     * @deprecated Method ArrayFieldVector is deprecated
     */

    public ArrayFieldVector(ArrayFieldVector v1, ArrayFieldVector v2)
        throws NullArgumentException
    {
        this(((FieldVector) (v1)), ((FieldVector) (v2)));
    }

    public ArrayFieldVector(FieldVector v1, FieldVector v2)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v1);
        MathUtils.checkNotNull(v2);
        field = v1.getField();
        FieldElement v1Data[] = (v1 instanceof ArrayFieldVector) ? ((ArrayFieldVector)v1).data : v1.toArray();
        FieldElement v2Data[] = (v2 instanceof ArrayFieldVector) ? ((ArrayFieldVector)v2).data : v2.toArray();
        data = (FieldElement[])MathArrays.buildArray(field, v1Data.length + v2Data.length);
        System.arraycopy(v1Data, 0, data, 0, v1Data.length);
        System.arraycopy(v2Data, 0, data, v1Data.length, v2Data.length);
    }

    /**
     * @deprecated Method ArrayFieldVector is deprecated
     */

    public ArrayFieldVector(ArrayFieldVector v1, FieldElement v2[])
        throws NullArgumentException
    {
        this(((FieldVector) (v1)), v2);
    }

    public ArrayFieldVector(FieldVector v1, FieldElement v2[])
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v1);
        MathUtils.checkNotNull(v2);
        field = v1.getField();
        FieldElement v1Data[] = (v1 instanceof ArrayFieldVector) ? ((ArrayFieldVector)v1).data : v1.toArray();
        data = (FieldElement[])MathArrays.buildArray(field, v1Data.length + v2.length);
        System.arraycopy(v1Data, 0, data, 0, v1Data.length);
        System.arraycopy(v2, 0, data, v1Data.length, v2.length);
    }

    /**
     * @deprecated Method ArrayFieldVector is deprecated
     */

    public ArrayFieldVector(FieldElement v1[], ArrayFieldVector v2)
        throws NullArgumentException
    {
        this(v1, ((FieldVector) (v2)));
    }

    public ArrayFieldVector(FieldElement v1[], FieldVector v2)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(v1);
        MathUtils.checkNotNull(v2);
        field = v2.getField();
        FieldElement v2Data[] = (v2 instanceof ArrayFieldVector) ? ((ArrayFieldVector)v2).data : v2.toArray();
        data = (FieldElement[])MathArrays.buildArray(field, v1.length + v2Data.length);
        System.arraycopy(v1, 0, data, 0, v1.length);
        System.arraycopy(v2Data, 0, data, v1.length, v2Data.length);
    }

    public ArrayFieldVector(FieldElement v1[], FieldElement v2[])
        throws NullArgumentException, ZeroException
    {
        MathUtils.checkNotNull(v1);
        MathUtils.checkNotNull(v2);
        if(v1.length + v2.length == 0)
        {
            throw new ZeroException(LocalizedFormats.VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT, new Object[0]);
        } else
        {
            data = (FieldElement[])MathArrays.buildArray(v1[0].getField(), v1.length + v2.length);
            System.arraycopy(v1, 0, data, 0, v1.length);
            System.arraycopy(v2, 0, data, v1.length, v2.length);
            field = data[0].getField();
            return;
        }
    }

    public ArrayFieldVector(Field field, FieldElement v1[], FieldElement v2[])
        throws NullArgumentException, ZeroException
    {
        MathUtils.checkNotNull(v1);
        MathUtils.checkNotNull(v2);
        if(v1.length + v2.length == 0)
        {
            throw new ZeroException(LocalizedFormats.VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT, new Object[0]);
        } else
        {
            data = (FieldElement[])MathArrays.buildArray(field, v1.length + v2.length);
            System.arraycopy(v1, 0, data, 0, v1.length);
            System.arraycopy(v2, 0, data, v1.length, v2.length);
            this.field = field;
            return;
        }
    }

    public Field getField()
    {
        return field;
    }

    public FieldVector copy()
    {
        return new ArrayFieldVector(this, true);
    }

    public FieldVector add(FieldVector v)
        throws DimensionMismatchException
    {
        try
        {
            return add((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(v.getEntry(i));

        return new ArrayFieldVector(field, out, false);
    }

    public ArrayFieldVector add(ArrayFieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.data.length);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(v.data[i]);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector subtract(FieldVector v)
        throws DimensionMismatchException
    {
        try
        {
            return subtract((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(v.getEntry(i));

        return new ArrayFieldVector(field, out, false);
    }

    public ArrayFieldVector subtract(ArrayFieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.data.length);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(v.data[i]);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapAdd(FieldElement d)
        throws NullArgumentException
    {
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(d);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapAddToSelf(FieldElement d)
        throws NullArgumentException
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].add(d);

        return this;
    }

    public FieldVector mapSubtract(FieldElement d)
        throws NullArgumentException
    {
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(d);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapSubtractToSelf(FieldElement d)
        throws NullArgumentException
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].subtract(d);

        return this;
    }

    public FieldVector mapMultiply(FieldElement d)
        throws NullArgumentException
    {
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(d);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapMultiplyToSelf(FieldElement d)
        throws NullArgumentException
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].multiply(d);

        return this;
    }

    public FieldVector mapDivide(FieldElement d)
        throws NullArgumentException, MathArithmeticException
    {
        MathUtils.checkNotNull(d);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].divide(d);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapDivideToSelf(FieldElement d)
        throws NullArgumentException, MathArithmeticException
    {
        MathUtils.checkNotNull(d);
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].divide(d);

        return this;
    }

    public FieldVector mapInv()
        throws MathArithmeticException
    {
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        FieldElement one = (FieldElement)field.getOne();
        for(int i = 0; i < data.length; i++)
            try
            {
                out[i] = (FieldElement)one.divide(data[i]);
            }
            catch(MathArithmeticException e)
            {
                throw new MathArithmeticException(LocalizedFormats.INDEX, new Object[] {
                    Integer.valueOf(i)
                });
            }

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector mapInvToSelf()
        throws MathArithmeticException
    {
        FieldElement one = (FieldElement)field.getOne();
        for(int i = 0; i < data.length; i++)
            try
            {
                data[i] = (FieldElement)one.divide(data[i]);
            }
            catch(MathArithmeticException e)
            {
                throw new MathArithmeticException(LocalizedFormats.INDEX, new Object[] {
                    Integer.valueOf(i)
                });
            }

        return this;
    }

    public FieldVector ebeMultiply(FieldVector v)
        throws DimensionMismatchException
    {
        try
        {
            return ebeMultiply((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(v.getEntry(i));

        return new ArrayFieldVector(field, out, false);
    }

    public ArrayFieldVector ebeMultiply(ArrayFieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.data.length);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(v.data[i]);

        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector ebeDivide(FieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        try
        {
            return ebeDivide((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            try
            {
                out[i] = (FieldElement)data[i].divide(v.getEntry(i));
            }
            catch(MathArithmeticException e)
            {
                throw new MathArithmeticException(LocalizedFormats.INDEX, new Object[] {
                    Integer.valueOf(i)
                });
            }

        return new ArrayFieldVector(field, out, false);
    }

    public ArrayFieldVector ebeDivide(ArrayFieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        checkVectorDimensions(v.data.length);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length);
        for(int i = 0; i < data.length; i++)
            try
            {
                out[i] = (FieldElement)data[i].divide(v.data[i]);
            }
            catch(MathArithmeticException e)
            {
                throw new MathArithmeticException(LocalizedFormats.INDEX, new Object[] {
                    Integer.valueOf(i)
                });
            }

        return new ArrayFieldVector(field, out, false);
    }

    public FieldElement[] getData()
    {
        return (FieldElement[])data.clone();
    }

    public FieldElement[] getDataRef()
    {
        return data;
    }

    public FieldElement dotProduct(FieldVector v)
        throws DimensionMismatchException
    {
        try
        {
            return dotProduct((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement dot = (FieldElement)field.getZero();
        for(int i = 0; i < data.length; i++)
            dot = (FieldElement)dot.add(data[i].multiply(v.getEntry(i)));

        return dot;
    }

    public FieldElement dotProduct(ArrayFieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.data.length);
        FieldElement dot = (FieldElement)field.getZero();
        for(int i = 0; i < data.length; i++)
            dot = (FieldElement)dot.add(data[i].multiply(v.data[i]));

        return dot;
    }

    public FieldVector projection(FieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        return v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public ArrayFieldVector projection(ArrayFieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        return (ArrayFieldVector)v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public FieldMatrix outerProduct(FieldVector v)
    {
        int m;
        int n;
        FieldMatrix out;
        int i;
        try
        {
            return outerProduct((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            m = data.length;
            n = v.getDimension();
            out = new Array2DRowFieldMatrix(field, m, n);
            i = 0;
        }
        for(; i < m; i++)
        {
            for(int j = 0; j < n; j++)
                out.setEntry(i, j, (FieldElement)data[i].multiply(v.getEntry(j)));

        }

        return out;
    }

    public FieldMatrix outerProduct(ArrayFieldVector v)
    {
        int m = data.length;
        int n = v.data.length;
        FieldMatrix out = new Array2DRowFieldMatrix(field, m, n);
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
                out.setEntry(i, j, (FieldElement)data[i].multiply(v.data[j]));

        }

        return out;
    }

    public FieldElement getEntry(int index)
    {
        return data[index];
    }

    public int getDimension()
    {
        return data.length;
    }

    public FieldVector append(FieldVector v)
    {
        try
        {
            return append((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            return new ArrayFieldVector(this, new ArrayFieldVector(v));
        }
    }

    public ArrayFieldVector append(ArrayFieldVector v)
    {
        return new ArrayFieldVector(this, v);
    }

    public FieldVector append(FieldElement in)
    {
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, data.length + 1);
        System.arraycopy(data, 0, out, 0, data.length);
        out[data.length] = in;
        return new ArrayFieldVector(field, out, false);
    }

    public FieldVector getSubVector(int index, int n)
        throws OutOfRangeException, NotPositiveException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, Integer.valueOf(n));
        ArrayFieldVector out = new ArrayFieldVector(field, n);
        try
        {
            System.arraycopy(data, index, out.data, 0, n);
        }
        catch(IndexOutOfBoundsException e)
        {
            checkIndex(index);
            checkIndex((index + n) - 1);
        }
        return out;
    }

    public void setEntry(int index, FieldElement value)
    {
        try
        {
            data[index] = value;
        }
        catch(IndexOutOfBoundsException e)
        {
            checkIndex(index);
        }
    }

    public void setSubVector(int index, FieldVector v)
        throws OutOfRangeException
    {
        try
        {
            try
            {
                set(index, (ArrayFieldVector)v);
            }
            catch(ClassCastException cce)
            {
                for(int i = index; i < index + v.getDimension(); i++)
                    data[i] = v.getEntry(i - index);

            }
        }
        catch(IndexOutOfBoundsException e)
        {
            checkIndex(index);
            checkIndex((index + v.getDimension()) - 1);
        }
    }

    public void set(int index, ArrayFieldVector v)
        throws OutOfRangeException
    {
        try
        {
            System.arraycopy(v.data, 0, data, index, v.data.length);
        }
        catch(IndexOutOfBoundsException e)
        {
            checkIndex(index);
            checkIndex((index + v.data.length) - 1);
        }
    }

    public void set(FieldElement value)
    {
        Arrays.fill(data, value);
    }

    public FieldElement[] toArray()
    {
        return (FieldElement[])data.clone();
    }

    protected void checkVectorDimensions(FieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
    }

    protected void checkVectorDimensions(int n)
        throws DimensionMismatchException
    {
        if(data.length != n)
            throw new DimensionMismatchException(data.length, n);
        else
            return;
    }

    public FieldElement walkInDefaultOrder(FieldVectorPreservingVisitor visitor)
    {
        int dim = getDimension();
        visitor.start(dim, 0, dim - 1);
        for(int i = 0; i < dim; i++)
            visitor.visit(i, getEntry(i));

        return visitor.end();
    }

    public FieldElement walkInDefaultOrder(FieldVectorPreservingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(getDimension(), start, end);
        for(int i = start; i <= end; i++)
            visitor.visit(i, getEntry(i));

        return visitor.end();
    }

    public FieldElement walkInOptimizedOrder(FieldVectorPreservingVisitor visitor)
    {
        return walkInDefaultOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldVectorPreservingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInDefaultOrder(visitor, start, end);
    }

    public FieldElement walkInDefaultOrder(FieldVectorChangingVisitor visitor)
    {
        int dim = getDimension();
        visitor.start(dim, 0, dim - 1);
        for(int i = 0; i < dim; i++)
            setEntry(i, visitor.visit(i, getEntry(i)));

        return visitor.end();
    }

    public FieldElement walkInDefaultOrder(FieldVectorChangingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(getDimension(), start, end);
        for(int i = start; i <= end; i++)
            setEntry(i, visitor.visit(i, getEntry(i)));

        return visitor.end();
    }

    public FieldElement walkInOptimizedOrder(FieldVectorChangingVisitor visitor)
    {
        return walkInDefaultOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldVectorChangingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInDefaultOrder(visitor, start, end);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other == null)
            return false;
        FieldVector rhs;
        int i;
        try
        {
            rhs = (FieldVector)other;
            if(data.length != rhs.getDimension())
                return false;
        }
        catch(ClassCastException ex)
        {
            return false;
        }
        i = 0;
_L1:
        if(i >= data.length)
            break MISSING_BLOCK_LABEL_72;
        if(!data[i].equals(rhs.getEntry(i)))
            return false;
        i++;
          goto _L1
        return true;
    }

    public int hashCode()
    {
        int h = 3542;
        FieldElement arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            FieldElement a = arr$[i$];
            h ^= a.hashCode();
        }

        return h;
    }

    private void checkIndex(int index)
        throws OutOfRangeException
    {
        if(index < 0 || index >= getDimension())
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(getDimension() - 1));
        else
            return;
    }

    private void checkIndices(int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        int dim = getDimension();
        if(start < 0 || start >= dim)
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(start), Integer.valueOf(0), Integer.valueOf(dim - 1));
        if(end < 0 || end >= dim)
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(end), Integer.valueOf(0), Integer.valueOf(dim - 1));
        if(end < start)
            throw new NumberIsTooSmallException(LocalizedFormats.INITIAL_ROW_AFTER_FINAL_ROW, Integer.valueOf(end), Integer.valueOf(start), false);
        else
            return;
    }

    private static final long serialVersionUID = 0x6a23d1792027468aL;
    private FieldElement data[];
    private final Field field;
}
