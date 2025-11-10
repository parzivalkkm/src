// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayFieldVector.java

package org.apache.commons.math.linear;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import org.apache.commons.math.*;

// Referenced classes of package org.apache.commons.math.linear:
//            Array2DRowFieldMatrix, FieldVector, MatrixIndexException, FieldMatrix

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
        data = buildArray(size);
        Arrays.fill(data, field.getZero());
    }

    public ArrayFieldVector(int size, FieldElement preset)
    {
        this(preset.getField(), size);
        Arrays.fill(data, preset);
    }

    public ArrayFieldVector(FieldElement d[])
        throws IllegalArgumentException
    {
        try
        {
            field = d[0].getField();
            data = (FieldElement[])d.clone();
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw MathRuntimeException.createIllegalArgumentException("vector must have at least one element", new Object[0]);
        }
    }

    public ArrayFieldVector(FieldElement d[], boolean copyArray)
        throws NullPointerException, IllegalArgumentException
    {
        try
        {
            field = d[0].getField();
            data = copyArray ? (FieldElement[])d.clone() : d;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw MathRuntimeException.createIllegalArgumentException("vector must have at least one element", new Object[0]);
        }
    }

    public ArrayFieldVector(FieldElement d[], int pos, int size)
    {
        if(d.length < pos + size)
        {
            throw MathRuntimeException.createIllegalArgumentException("position {0} and size {1} don't fit to the size of the input array {2}", new Object[] {
                Integer.valueOf(pos), Integer.valueOf(size), Integer.valueOf(d.length)
            });
        } else
        {
            field = d[0].getField();
            data = buildArray(size);
            System.arraycopy(d, pos, data, 0, size);
            return;
        }
    }

    public ArrayFieldVector(FieldVector v)
    {
        field = v.getField();
        data = buildArray(v.getDimension());
        for(int i = 0; i < data.length; i++)
            data[i] = v.getEntry(i);

    }

    public ArrayFieldVector(ArrayFieldVector v)
    {
        field = v.getField();
        data = (FieldElement[])v.data.clone();
    }

    public ArrayFieldVector(ArrayFieldVector v, boolean deep)
    {
        field = v.getField();
        data = deep ? (FieldElement[])v.data.clone() : v.data;
    }

    public ArrayFieldVector(ArrayFieldVector v1, ArrayFieldVector v2)
    {
        field = v1.getField();
        data = buildArray(v1.data.length + v2.data.length);
        System.arraycopy(v1.data, 0, data, 0, v1.data.length);
        System.arraycopy(v2.data, 0, data, v1.data.length, v2.data.length);
    }

    public ArrayFieldVector(ArrayFieldVector v1, FieldElement v2[])
    {
        field = v1.getField();
        data = buildArray(v1.data.length + v2.length);
        System.arraycopy(v1.data, 0, data, 0, v1.data.length);
        System.arraycopy(v2, 0, data, v1.data.length, v2.length);
    }

    public ArrayFieldVector(FieldElement v1[], ArrayFieldVector v2)
    {
        field = v2.getField();
        data = buildArray(v1.length + v2.data.length);
        System.arraycopy(v1, 0, data, 0, v1.length);
        System.arraycopy(v2.data, 0, data, v1.length, v2.data.length);
    }

    public ArrayFieldVector(FieldElement v1[], FieldElement v2[])
    {
        try
        {
            data = buildArray(v1.length + v2.length);
            System.arraycopy(v1, 0, data, 0, v1.length);
            System.arraycopy(v2, 0, data, v1.length, v2.length);
            field = data[0].getField();
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw MathRuntimeException.createIllegalArgumentException("vector must have at least one element", new Object[0]);
        }
    }

    private FieldElement[] buildArray(int length)
    {
        return (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), length);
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
        throws IllegalArgumentException
    {
        try
        {
            return add((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(v.getEntry(i));

        return new ArrayFieldVector(out);
    }

    public FieldVector add(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(v[i]);

        return new ArrayFieldVector(out);
    }

    public ArrayFieldVector add(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return (ArrayFieldVector)add(v.data);
    }

    public FieldVector subtract(FieldVector v)
        throws IllegalArgumentException
    {
        try
        {
            return subtract((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(v.getEntry(i));

        return new ArrayFieldVector(out);
    }

    public FieldVector subtract(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(v[i]);

        return new ArrayFieldVector(out);
    }

    public ArrayFieldVector subtract(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return (ArrayFieldVector)subtract(v.data);
    }

    public FieldVector mapAdd(FieldElement d)
    {
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].add(d);

        return new ArrayFieldVector(out);
    }

    public FieldVector mapAddToSelf(FieldElement d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].add(d);

        return this;
    }

    public FieldVector mapSubtract(FieldElement d)
    {
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].subtract(d);

        return new ArrayFieldVector(out);
    }

    public FieldVector mapSubtractToSelf(FieldElement d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].subtract(d);

        return this;
    }

    public FieldVector mapMultiply(FieldElement d)
    {
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(d);

        return new ArrayFieldVector(out);
    }

    public FieldVector mapMultiplyToSelf(FieldElement d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].multiply(d);

        return this;
    }

    public FieldVector mapDivide(FieldElement d)
    {
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].divide(d);

        return new ArrayFieldVector(out);
    }

    public FieldVector mapDivideToSelf(FieldElement d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)data[i].divide(d);

        return this;
    }

    public FieldVector mapInv()
    {
        FieldElement out[] = buildArray(data.length);
        FieldElement one = (FieldElement)field.getOne();
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)one.divide(data[i]);

        return new ArrayFieldVector(out);
    }

    public FieldVector mapInvToSelf()
    {
        FieldElement one = (FieldElement)field.getOne();
        for(int i = 0; i < data.length; i++)
            data[i] = (FieldElement)one.divide(data[i]);

        return this;
    }

    public FieldVector ebeMultiply(FieldVector v)
        throws IllegalArgumentException
    {
        try
        {
            return ebeMultiply((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(v.getEntry(i));

        return new ArrayFieldVector(out);
    }

    public FieldVector ebeMultiply(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].multiply(v[i]);

        return new ArrayFieldVector(out);
    }

    public ArrayFieldVector ebeMultiply(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return (ArrayFieldVector)ebeMultiply(v.data);
    }

    public FieldVector ebeDivide(FieldVector v)
        throws IllegalArgumentException
    {
        try
        {
            return ebeDivide((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].divide(v.getEntry(i));

        return new ArrayFieldVector(out);
    }

    public FieldVector ebeDivide(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement out[] = buildArray(data.length);
        for(int i = 0; i < data.length; i++)
            out[i] = (FieldElement)data[i].divide(v[i]);

        return new ArrayFieldVector(out);
    }

    public ArrayFieldVector ebeDivide(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return (ArrayFieldVector)ebeDivide(v.data);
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
        throws IllegalArgumentException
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

    public FieldElement dotProduct(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement dot = (FieldElement)field.getZero();
        for(int i = 0; i < data.length; i++)
            dot = (FieldElement)dot.add(data[i].multiply(v[i]));

        return dot;
    }

    public FieldElement dotProduct(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return dotProduct(v.data);
    }

    public FieldVector projection(FieldVector v)
    {
        return v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public FieldVector projection(FieldElement v[])
    {
        return projection(new ArrayFieldVector(v, false));
    }

    public ArrayFieldVector projection(ArrayFieldVector v)
    {
        return (ArrayFieldVector)v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public FieldMatrix outerProduct(FieldVector v)
        throws IllegalArgumentException
    {
        try
        {
            return outerProduct((ArrayFieldVector)v);
        }
        catch(ClassCastException cce)
        {
            checkVectorDimensions(v);
        }
        int m = data.length;
        FieldMatrix out = new Array2DRowFieldMatrix(field, m, m);
        for(int i = 0; i < data.length; i++)
        {
            for(int j = 0; j < data.length; j++)
                out.setEntry(i, j, (FieldElement)data[i].multiply(v.getEntry(j)));

        }

        return out;
    }

    public FieldMatrix outerProduct(ArrayFieldVector v)
        throws IllegalArgumentException
    {
        return outerProduct(v.data);
    }

    public FieldMatrix outerProduct(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        int m = data.length;
        FieldMatrix out = new Array2DRowFieldMatrix(field, m, m);
        for(int i = 0; i < data.length; i++)
        {
            for(int j = 0; j < data.length; j++)
                out.setEntry(i, j, (FieldElement)data[i].multiply(v[j]));

        }

        return out;
    }

    public FieldElement getEntry(int index)
        throws MatrixIndexException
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
        FieldElement out[] = buildArray(data.length + 1);
        System.arraycopy(data, 0, out, 0, data.length);
        out[data.length] = in;
        return new ArrayFieldVector(out);
    }

    public FieldVector append(FieldElement in[])
    {
        return new ArrayFieldVector(this, in);
    }

    public FieldVector getSubVector(int index, int n)
    {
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

    public void setSubVector(int index, FieldElement v[])
    {
        try
        {
            System.arraycopy(v, 0, data, index, v.length);
        }
        catch(IndexOutOfBoundsException e)
        {
            checkIndex(index);
            checkIndex((index + v.length) - 1);
        }
    }

    public void set(int index, ArrayFieldVector v)
        throws MatrixIndexException
    {
        setSubVector(index, v.data);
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
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
    }

    protected void checkVectorDimensions(int n)
        throws IllegalArgumentException
    {
        if(data.length != n)
            throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                Integer.valueOf(data.length), Integer.valueOf(n)
            });
        else
            return;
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
        throws MatrixIndexException
    {
        if(index < 0 || index >= getDimension())
            throw new MatrixIndexException("index {0} out of allowed range [{1}, {2}]", new Object[] {
                Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(getDimension() - 1)
            });
        else
            return;
    }

    private static final long serialVersionUID = 0x6a23d1792027468aL;
    protected FieldElement data[];
    private final Field field;
}
