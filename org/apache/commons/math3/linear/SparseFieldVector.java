// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseFieldVector.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            SparseFieldMatrix, FieldVector, FieldMatrix, FieldVectorPreservingVisitor, 
//            FieldVectorChangingVisitor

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
        throws NullArgumentException
    {
        MathUtils.checkNotNull(values);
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
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = (SparseFieldVector)copy();
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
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

    public FieldVector append(SparseFieldVector v)
    {
        SparseFieldVector res = new SparseFieldVector(this, v.getDimension());
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = v.entries.iterator(); iter.hasNext(); res.setEntry(iter.key() + virtualSize, iter.value()))
            iter.advance();

        return res;
    }

    public FieldVector append(FieldVector v)
    {
        if(v instanceof SparseFieldVector)
            return append((SparseFieldVector)v);
        int n = v.getDimension();
        FieldVector res = new SparseFieldVector(this, n);
        for(int i = 0; i < n; i++)
            res.setEntry(i + virtualSize, v.getEntry(i));

        return res;
    }

    public FieldVector append(FieldElement d)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(d);
        FieldVector res = new SparseFieldVector(this, 1);
        res.setEntry(virtualSize, d);
        return res;
    }

    public FieldVector copy()
    {
        return new SparseFieldVector(this);
    }

    public FieldElement dotProduct(FieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        FieldElement res = (FieldElement)field.getZero();
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            res = (FieldElement)res.add(v.getEntry(iter.key()).multiply(iter.value()));
        }

        return res;
    }

    public FieldVector ebeDivide(FieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().divide(v.getEntry(iter.key()))))
            iter.advance();

        return res;
    }

    public FieldVector ebeMultiply(FieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = new SparseFieldVector(this);
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), (FieldElement)iter.value().multiply(v.getEntry(iter.key()))))
            iter.advance();

        return res;
    }

    /**
     * @deprecated Method getData is deprecated
     */

    public FieldElement[] getData()
    {
        return toArray();
    }

    public int getDimension()
    {
        return virtualSize;
    }

    public FieldElement getEntry(int index)
        throws OutOfRangeException
    {
        checkIndex(index);
        return entries.get(index);
    }

    public Field getField()
    {
        return field;
    }

    public FieldVector getSubVector(int index, int n)
        throws OutOfRangeException, NotPositiveException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, Integer.valueOf(n));
        checkIndex(index);
        checkIndex((index + n) - 1);
        SparseFieldVector res = new SparseFieldVector(field, n);
        int end = index + n;
        org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator();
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
        throws NullArgumentException
    {
        return copy().mapAddToSelf(d);
    }

    public FieldVector mapAddToSelf(FieldElement d)
        throws NullArgumentException
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, (FieldElement)getEntry(i).add(d));

        return this;
    }

    public FieldVector mapDivide(FieldElement d)
        throws NullArgumentException, MathArithmeticException
    {
        return copy().mapDivideToSelf(d);
    }

    public FieldVector mapDivideToSelf(FieldElement d)
        throws NullArgumentException, MathArithmeticException
    {
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), (FieldElement)iter.value().divide(d)))
            iter.advance();

        return this;
    }

    public FieldVector mapInv()
        throws MathArithmeticException
    {
        return copy().mapInvToSelf();
    }

    public FieldVector mapInvToSelf()
        throws MathArithmeticException
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, (FieldElement)((FieldElement)field.getOne()).divide(getEntry(i)));

        return this;
    }

    public FieldVector mapMultiply(FieldElement d)
        throws NullArgumentException
    {
        return copy().mapMultiplyToSelf(d);
    }

    public FieldVector mapMultiplyToSelf(FieldElement d)
        throws NullArgumentException
    {
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), (FieldElement)iter.value().multiply(d)))
            iter.advance();

        return this;
    }

    public FieldVector mapSubtract(FieldElement d)
        throws NullArgumentException
    {
        return copy().mapSubtractToSelf(d);
    }

    public FieldVector mapSubtractToSelf(FieldElement d)
        throws NullArgumentException
    {
        return mapAddToSelf((FieldElement)((FieldElement)field.getZero()).subtract(d));
    }

    public FieldMatrix outerProduct(SparseFieldVector v)
    {
        int n = v.getDimension();
        SparseFieldMatrix res = new SparseFieldMatrix(field, virtualSize, n);
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter2 = v.entries.iterator();
            while(iter2.hasNext()) 
            {
                iter2.advance();
                res.setEntry(iter.key(), iter2.key(), (FieldElement)iter.value().multiply(iter2.value()));
            }
        }

        return res;
    }

    public FieldMatrix outerProduct(FieldVector v)
    {
        if(v instanceof SparseFieldVector)
            return outerProduct((SparseFieldVector)v);
        int n = v.getDimension();
        FieldMatrix res = new SparseFieldMatrix(field, virtualSize, n);
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            int row = iter.key();
            FieldElement value = iter.value();
            int col = 0;
            while(col < n) 
            {
                res.setEntry(row, col, (FieldElement)value.multiply(v.getEntry(col)));
                col++;
            }
        }

        return res;
    }

    public FieldVector projection(FieldVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        checkVectorDimensions(v.getDimension());
        return v.mapMultiply((FieldElement)dotProduct(v).divide(v.dotProduct(v)));
    }

    public void set(FieldElement value)
    {
        MathUtils.checkNotNull(value);
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, value);

    }

    public void setEntry(int index, FieldElement value)
        throws NullArgumentException, OutOfRangeException
    {
        MathUtils.checkNotNull(value);
        checkIndex(index);
        entries.put(index, value);
    }

    public void setSubVector(int index, FieldVector v)
        throws OutOfRangeException
    {
        checkIndex(index);
        checkIndex((index + v.getDimension()) - 1);
        int n = v.getDimension();
        for(int i = 0; i < n; i++)
            setEntry(i + index, v.getEntry(i));

    }

    public SparseFieldVector subtract(SparseFieldVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        SparseFieldVector res = (SparseFieldVector)copy();
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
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
        throws DimensionMismatchException
    {
        if(v instanceof SparseFieldVector)
            return subtract((SparseFieldVector)v);
        int n = v.getDimension();
        checkVectorDimensions(n);
        SparseFieldVector res = new SparseFieldVector(this);
        for(int i = 0; i < n; i++)
            if(entries.containsKey(i))
                res.setEntry(i, (FieldElement)entries.get(i).subtract(v.getEntry(i)));
            else
                res.setEntry(i, (FieldElement)((FieldElement)field.getZero()).subtract(v.getEntry(i)));

        return res;
    }

    public FieldElement[] toArray()
    {
        FieldElement res[] = (FieldElement[])MathArrays.buildArray(field, virtualSize);
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            res[iter.key()] = iter.value();
        }

        return res;
    }

    private void checkIndex(int index)
        throws OutOfRangeException
    {
        if(index < 0 || index >= getDimension())
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(getDimension() - 1));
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

    protected void checkVectorDimensions(int n)
        throws DimensionMismatchException
    {
        if(getDimension() != n)
            throw new DimensionMismatchException(getDimension(), n);
        else
            return;
    }

    public FieldVector add(FieldVector v)
        throws DimensionMismatchException
    {
        if(v instanceof SparseFieldVector)
            return add((SparseFieldVector)v);
        int n = v.getDimension();
        checkVectorDimensions(n);
        SparseFieldVector res = new SparseFieldVector(field, getDimension());
        for(int i = 0; i < n; i++)
            res.setEntry(i, (FieldElement)v.getEntry(i).add(getEntry(i)));

        return res;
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

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (field != null ? field.hashCode() : 0);
        result = 31 * result + virtualSize;
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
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
        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            FieldElement test = other.getEntry(iter.key());
            if(!test.equals(iter.value()))
                return false;
        }

        for(org.apache.commons.math3.util.OpenIntToFieldHashMap.Iterator iter = other.getEntries().iterator(); iter.hasNext();)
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
