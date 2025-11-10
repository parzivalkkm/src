// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseFieldVector.java

package org.apache.commons.math.linear;

import java.io.Serializable;
import java.lang.reflect.Array;
import org.apache.commons.math.*;
import org.apache.commons.math.util.OpenIntToFieldHashMap;

// Referenced classes of package org.apache.commons.math.linear:
//            SparseFieldMatrix, MatrixIndexException, FieldVector, FieldMatrix

public class SparseFieldVector
    implements FieldVector, Serializable
{

    public SparseFieldVector(Field field)
    {
        this(field, 0);
    }

    public SparseFieldVector(Field field, int dimension)
    {
        this.field = field;
        virtualSize = dimension;
        entries = new OpenIntToFieldHashMap(field);
    }

    protected SparseFieldVector(SparseFieldVector v, int resize)
    {
        field = v.field;
        virtualSize = v.getDimension() + resize;
        entries = new OpenIntToFieldHashMap(v.entries);
    }

    public SparseFieldVector(Field field, int dimension, int expectedSize)
    {
        this.field = field;
        virtualSize = dimension;
        entries = new OpenIntToFieldHashMap(field, expectedSize);
    }

    public SparseFieldVector(Field field, FieldElement values[])
    {
        this.field = field;
        virtualSize = values.length;
        entries = new OpenIntToFieldHashMap(field);
        for(int key = 0; key < values.length; key++)
        {
            FieldElement value = values[key];
            entries.put(key, value);
        }

    }

    public SparseFieldVector(SparseFieldVector v)
    {
        field = v.field;
        virtualSize = v.getDimension();
        entries = new OpenIntToFieldHashMap(v.getEntries());
    }

    private OpenIntToFieldHashMap getEntries()
    {
        return entries;
    }

    public FieldVector add(SparseFieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = (SparseFieldVector)copy();
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            int key = iter.key();
            FieldElement value = iter.value();
            if(entries.containsKey(key))
                res.setEntry(key, (FieldElement)entries.get(key).add(value));
            else
                res.setEntry(key, value);
        }

        return res;
    }

    public FieldVector add(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        SparseFieldVector res = new SparseFieldVector(field, getDimension());
        for(int i = 0; i < v.length; i++)
            res.setEntry(i, (FieldElement)v[i].add(getEntry(i)));

        return res;
    }

    public FieldVector append(SparseFieldVector v)
    {
        SparseFieldVector res = new SparseFieldVector(this, v.getDimension());
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = v.entries.iterator(); iter.hasNext(); res.setEntry(iter.key() + virtualSize, iter.value()))
            iter.advance();

        return res;
    }

    public FieldVector append(FieldVector v)
    {
        if(v instanceof SparseFieldVector)
            return append((SparseFieldVector)v);
        else
            return append(v.toArray());
    }

    public FieldVector append(FieldElement d)
    {
        FieldVector res = new SparseFieldVector(this, 1);
        res.setEntry(virtualSize, d);
        return res;
    }

    public FieldVector append(FieldElement a[])
    {
        FieldVector res = new SparseFieldVector(this, a.length);
        for(int i = 0; i < a.length; i++)
            res.setEntry(i + virtualSize, a[i]);

        return res;
    }

    public FieldVector copy()
    {
        return new SparseFieldVector(this);
    }

    public FieldElement dotProduct(FieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        FieldElement res = (FieldElement)field.getZero();
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            res = (FieldElement)res.add(v.getEntry(iter.key()).multiply(iter.value()));
        }

        return res;
    }

    public FieldElement dotProduct(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldElement res = (FieldElement)field.getZero();
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            int idx = iter.key();
            FieldElement value = (FieldElement)field.getZero();
            if(idx < v.length)
                value = v[idx];
            res = (FieldElement)res.add(value.multiply(iter.value()));
        }

        return res;
    }

    public FieldVector ebeDivide(FieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().divide(v.getEntry(iter.key()))))
            iter.advance();

        return res;
    }

    public FieldVector ebeDivide(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().divide(v[iter.key()])))
            iter.advance();

        return res;
    }

    public FieldVector ebeMultiply(FieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().multiply(v.getEntry(iter.key()))))
            iter.advance();

        return res;
    }

    public FieldVector ebeMultiply(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().multiply(v[iter.key()])))
            iter.advance();

        return res;
    }

    public FieldElement[] getData()
    {
        FieldElement res[] = buildArray(virtualSize);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            res[iter.key()] = iter.value();
        }

        return res;
    }

    public int getDimension()
    {
        return virtualSize;
    }

    public FieldElement getEntry(int index)
        throws MatrixIndexException
    {
        checkIndex(index);
        return entries.get(index);
    }

    public Field getField()
    {
        return field;
    }

    public FieldVector getSubVector(int index, int n)
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + n) - 1);
        SparseFieldVector res = new SparseFieldVector(field, n);
        int end = index + n;
        org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            int key = iter.key();
            if(key >= index && key < end)
                res.setEntry(key - index, iter.value());
        } while(true);
        return res;
    }

    public FieldVector mapAdd(FieldElement d)
    {
        return copy().mapAddToSelf(d);
    }

    public FieldVector mapAddToSelf(FieldElement d)
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, (FieldElement)getEntry(i).add(d));

        return this;
    }

    public FieldVector mapDivide(FieldElement d)
    {
        return copy().mapDivideToSelf(d);
    }

    public FieldVector mapDivideToSelf(FieldElement d)
    {
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), (FieldElement)iter.value().divide(d)))
            iter.advance();

        return this;
    }

    public FieldVector mapInv()
    {
        return copy().mapInvToSelf();
    }

    public FieldVector mapInvToSelf()
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, (FieldElement)((FieldElement)field.getOne()).divide(getEntry(i)));

        return this;
    }

    public FieldVector mapMultiply(FieldElement d)
    {
        return copy().mapMultiplyToSelf(d);
    }

    public FieldVector mapMultiplyToSelf(FieldElement d)
    {
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), (FieldElement)iter.value().multiply(d)))
            iter.advance();

        return this;
    }

    public FieldVector mapSubtract(FieldElement d)
    {
        return copy().mapSubtractToSelf(d);
    }

    public FieldVector mapSubtractToSelf(FieldElement d)
    {
        return mapAddToSelf((FieldElement)((FieldElement)field.getZero()).subtract(d));
    }

    public FieldMatrix outerProduct(SparseFieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldMatrix res = new SparseFieldMatrix(field, virtualSize, virtualSize);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter2 = v.entries.iterator();
            while(iter2.hasNext()) 
            {
                iter2.advance();
                res.setEntry(iter.key(), iter2.key(), (FieldElement)iter.value().multiply(iter2.value()));
            }
        }

        return res;
    }

    public FieldMatrix outerProduct(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        FieldMatrix res = new SparseFieldMatrix(field, virtualSize, virtualSize);
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            int row = iter.key();
            FieldElement value = iter.value();
            int col = 0;
            while(col < virtualSize) 
            {
                res.setEntry(row, col, (FieldElement)value.multiply(v[col]));
                col++;
            }
        }

        return res;
    }

    public FieldMatrix outerProduct(FieldVector v)
        throws IllegalArgumentException
    {
        if(v instanceof SparseFieldVector)
            return outerProduct((SparseFieldVector)v);
        else
            return outerProduct(v.toArray());
    }

    public FieldVector projection(FieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        return v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public FieldVector projection(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        return projection(((FieldVector) (new SparseFieldVector(field, v))));
    }

    public void set(FieldElement value)
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, value);

    }

    public void setEntry(int index, FieldElement value)
        throws MatrixIndexException
    {
        checkIndex(index);
        entries.put(index, value);
    }

    public void setSubVector(int index, FieldVector v)
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + v.getDimension()) - 1);
        setSubVector(index, v.getData());
    }

    public void setSubVector(int index, FieldElement v[])
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + v.length) - 1);
        for(int i = 0; i < v.length; i++)
            setEntry(i + index, v[i]);

    }

    public SparseFieldVector subtract(SparseFieldVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = (SparseFieldVector)copy();
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            int key = iter.key();
            if(entries.containsKey(key))
                res.setEntry(key, (FieldElement)entries.get(key).subtract(iter.value()));
            else
                res.setEntry(key, (FieldElement)((FieldElement)field.getZero()).subtract(iter.value()));
        }

        return res;
    }

    public FieldVector subtract(FieldVector v)
        throws IllegalArgumentException
    {
        if(v instanceof SparseFieldVector)
            return subtract((SparseFieldVector)v);
        else
            return subtract(v.toArray());
    }

    public FieldVector subtract(FieldElement v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        SparseFieldVector res = new SparseFieldVector(this);
        for(int i = 0; i < v.length; i++)
            if(entries.containsKey(i))
                res.setEntry(i, (FieldElement)entries.get(i).subtract(v[i]));
            else
                res.setEntry(i, (FieldElement)((FieldElement)field.getZero()).subtract(v[i]));

        return res;
    }

    public FieldElement[] toArray()
    {
        return getData();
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

    protected void checkVectorDimensions(int n)
        throws IllegalArgumentException
    {
        if(getDimension() != n)
            throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                Integer.valueOf(getDimension()), Integer.valueOf(n)
            });
        else
            return;
    }

    public FieldVector add(FieldVector v)
        throws IllegalArgumentException
    {
        if(v instanceof SparseFieldVector)
            return add((SparseFieldVector)v);
        else
            return add(v.toArray());
    }

    private FieldElement[] buildArray(int length)
    {
        return (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), length);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (field != null ? field.hashCode() : 0);
        result = 31 * result + virtualSize;
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            int temp = iter.value().hashCode();
            result = 31 * result + temp;
        }

        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof SparseFieldVector))
            return false;
        SparseFieldVector other = (SparseFieldVector)obj;
        if(field == null)
        {
            if(other.field != null)
                return false;
        } else
        if(!field.equals(other.field))
            return false;
        if(virtualSize != other.virtualSize)
            return false;
        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            FieldElement test = other.getEntry(iter.key());
            if(!test.equals(iter.value()))
                return false;
        }

        for(org.apache.commons.math.util.OpenIntToFieldHashMap.Iterator iter = other.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            FieldElement test = iter.value();
            if(!test.equals(getEntry(iter.key())))
                return false;
        }

        return true;
    }

    private static final long serialVersionUID = 0x6cd1a82275f9f232L;
    private final Field field;
    private final OpenIntToFieldHashMap entries;
    private final int virtualSize;
}
