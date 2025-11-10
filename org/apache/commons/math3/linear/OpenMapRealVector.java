// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenMapRealVector.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import java.util.Iterator;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.OpenIntToDoubleHashMap;

// Referenced classes of package org.apache.commons.math3.linear:
//            SparseRealVector, RealVector

public class OpenMapRealVector extends SparseRealVector
    implements Serializable
{
    protected class OpenMapSparseIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return iter.hasNext();
        }

        public RealVector.Entry next()
        {
            iter.advance();
            return current;
        }

        public void remove()
        {
            throw new UnsupportedOperationException("Not supported");
        }

        public volatile Object next()
        {
            return next();
        }

        private final org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter;
        private final RealVector.Entry current;
        final OpenMapRealVector this$0;

        protected OpenMapSparseIterator()
        {
            this$0 = OpenMapRealVector.this;
            super();
            iter = entries.iterator();
            current = new OpenMapEntry(iter);
        }
    }

    protected class OpenMapEntry extends RealVector.Entry
    {

        public double getValue()
        {
            return iter.value();
        }

        public void setValue(double value)
        {
            entries.put(iter.key(), value);
        }

        public int getIndex()
        {
            return iter.key();
        }

        private final org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter;
        final OpenMapRealVector this$0;

        protected OpenMapEntry(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter)
        {
            this$0 = OpenMapRealVector.this;
            super(OpenMapRealVector.this);
            this.iter = iter;
        }
    }


    public OpenMapRealVector()
    {
        this(0, 9.9999999999999998E-013D);
    }

    public OpenMapRealVector(int dimension)
    {
        this(dimension, 9.9999999999999998E-013D);
    }

    public OpenMapRealVector(int dimension, double epsilon)
    {
        virtualSize = dimension;
        entries = new OpenIntToDoubleHashMap(0.0D);
        this.epsilon = epsilon;
    }

    protected OpenMapRealVector(OpenMapRealVector v, int resize)
    {
        virtualSize = v.getDimension() + resize;
        entries = new OpenIntToDoubleHashMap(v.entries);
        epsilon = v.epsilon;
    }

    public OpenMapRealVector(int dimension, int expectedSize)
    {
        this(dimension, expectedSize, 9.9999999999999998E-013D);
    }

    public OpenMapRealVector(int dimension, int expectedSize, double epsilon)
    {
        virtualSize = dimension;
        entries = new OpenIntToDoubleHashMap(expectedSize, 0.0D);
        this.epsilon = epsilon;
    }

    public OpenMapRealVector(double values[])
    {
        this(values, 9.9999999999999998E-013D);
    }

    public OpenMapRealVector(double values[], double epsilon)
    {
        virtualSize = values.length;
        entries = new OpenIntToDoubleHashMap(0.0D);
        this.epsilon = epsilon;
        for(int key = 0; key < values.length; key++)
        {
            double value = values[key];
            if(!isDefaultValue(value))
                entries.put(key, value);
        }

    }

    public OpenMapRealVector(Double values[])
    {
        this(values, 9.9999999999999998E-013D);
    }

    public OpenMapRealVector(Double values[], double epsilon)
    {
        virtualSize = values.length;
        entries = new OpenIntToDoubleHashMap(0.0D);
        this.epsilon = epsilon;
        for(int key = 0; key < values.length; key++)
        {
            double value = values[key].doubleValue();
            if(!isDefaultValue(value))
                entries.put(key, value);
        }

    }

    public OpenMapRealVector(OpenMapRealVector v)
    {
        virtualSize = v.getDimension();
        entries = new OpenIntToDoubleHashMap(v.getEntries());
        epsilon = v.epsilon;
    }

    public OpenMapRealVector(RealVector v)
    {
        virtualSize = v.getDimension();
        entries = new OpenIntToDoubleHashMap(0.0D);
        epsilon = 9.9999999999999998E-013D;
        for(int key = 0; key < virtualSize; key++)
        {
            double value = v.getEntry(key);
            if(!isDefaultValue(value))
                entries.put(key, value);
        }

    }

    private OpenIntToDoubleHashMap getEntries()
    {
        return entries;
    }

    protected boolean isDefaultValue(double value)
    {
        return FastMath.abs(value) < epsilon;
    }

    public RealVector add(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return add((OpenMapRealVector)v);
        else
            return super.add(v);
    }

    public OpenMapRealVector add(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        boolean copyThis = entries.size() > v.entries.size();
        OpenMapRealVector res = copyThis ? copy() : v.copy();
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = copyThis ? v.entries.iterator() : entries.iterator();
        OpenIntToDoubleHashMap randomAccess = copyThis ? entries : v.entries;
        while(iter.hasNext()) 
        {
            iter.advance();
            int key = iter.key();
            if(randomAccess.containsKey(key))
                res.setEntry(key, randomAccess.get(key) + iter.value());
            else
                res.setEntry(key, iter.value());
        }
        return res;
    }

    public OpenMapRealVector append(OpenMapRealVector v)
    {
        OpenMapRealVector res = new OpenMapRealVector(this, v.getDimension());
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = v.entries.iterator(); iter.hasNext(); res.setEntry(iter.key() + virtualSize, iter.value()))
            iter.advance();

        return res;
    }

    public OpenMapRealVector append(RealVector v)
    {
        if(v instanceof OpenMapRealVector)
            return append((OpenMapRealVector)v);
        OpenMapRealVector res = new OpenMapRealVector(this, v.getDimension());
        for(int i = 0; i < v.getDimension(); i++)
            res.setEntry(i + virtualSize, v.getEntry(i));

        return res;
    }

    public OpenMapRealVector append(double d)
    {
        OpenMapRealVector res = new OpenMapRealVector(this, 1);
        res.setEntry(virtualSize, d);
        return res;
    }

    public OpenMapRealVector copy()
    {
        return new OpenMapRealVector(this);
    }

    /**
     * @deprecated Method dotProduct is deprecated
     */

    public double dotProduct(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        return dotProduct(((RealVector) (v)));
    }

    public OpenMapRealVector ebeDivide(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = new OpenMapRealVector(this);
        int n = getDimension();
        for(int i = 0; i < n; i++)
            res.setEntry(i, getEntry(i) / v.getEntry(i));

        return res;
    }

    public OpenMapRealVector ebeMultiply(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), iter.value() * v.getEntry(iter.key())))
            iter.advance();

        return res;
    }

    public OpenMapRealVector getSubVector(int index, int n)
        throws NotPositiveException, OutOfRangeException
    {
        checkIndex(index);
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, Integer.valueOf(n));
        checkIndex((index + n) - 1);
        OpenMapRealVector res = new OpenMapRealVector(n);
        int end = index + n;
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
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

    public int getDimension()
    {
        return virtualSize;
    }

    public double getDistance(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
        double res;
        double delta;
        for(res = 0.0D; iter.hasNext(); res += delta * delta)
        {
            iter.advance();
            int key = iter.key();
            delta = iter.value() - v.getEntry(key);
        }

        iter = v.getEntries().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            int key = iter.key();
            if(!entries.containsKey(key))
            {
                double value = iter.value();
                res += value * value;
            }
        } while(true);
        return FastMath.sqrt(res);
    }

    public double getDistance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getDistance((OpenMapRealVector)v);
        else
            return super.getDistance(v);
    }

    public double getEntry(int index)
        throws OutOfRangeException
    {
        checkIndex(index);
        return entries.get(index);
    }

    public double getL1Distance(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        double max = 0.0D;
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter;
        for(iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            double delta = FastMath.abs(iter.value() - v.getEntry(iter.key()));
            max += delta;
        }

        iter = v.getEntries().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            int key = iter.key();
            if(!entries.containsKey(key))
            {
                double delta = FastMath.abs(iter.value());
                max += FastMath.abs(delta);
            }
        } while(true);
        return max;
    }

    public double getL1Distance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getL1Distance((OpenMapRealVector)v);
        else
            return super.getL1Distance(v);
    }

    private double getLInfDistance(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        double max = 0.0D;
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            double delta = FastMath.abs(iter.value() - v.getEntry(iter.key()));
            if(delta > max)
                max = delta;
        } while(true);
        iter = v.getEntries().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            int key = iter.key();
            if(!entries.containsKey(key) && iter.value() > max)
                max = iter.value();
        } while(true);
        return max;
    }

    public double getLInfDistance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getLInfDistance((OpenMapRealVector)v);
        else
            return super.getLInfDistance(v);
    }

    public boolean isInfinite()
    {
        boolean infiniteFound = false;
        org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            double value = iter.value();
            if(Double.isNaN(value))
                return false;
            if(Double.isInfinite(value))
                infiniteFound = true;
        } while(true);
        return infiniteFound;
    }

    public boolean isNaN()
    {
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            if(Double.isNaN(iter.value()))
                return true;
        }

        return false;
    }

    public OpenMapRealVector mapAdd(double d)
    {
        return copy().mapAddToSelf(d);
    }

    public OpenMapRealVector mapAddToSelf(double d)
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, getEntry(i) + d);

        return this;
    }

    public void setEntry(int index, double value)
        throws OutOfRangeException
    {
        checkIndex(index);
        if(!isDefaultValue(value))
            entries.put(index, value);
        else
        if(entries.containsKey(index))
            entries.remove(index);
    }

    public void setSubVector(int index, RealVector v)
        throws OutOfRangeException
    {
        checkIndex(index);
        checkIndex((index + v.getDimension()) - 1);
        for(int i = 0; i < v.getDimension(); i++)
            setEntry(i + index, v.getEntry(i));

    }

    public void set(double value)
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, value);

    }

    public OpenMapRealVector subtract(OpenMapRealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = copy();
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            int key = iter.key();
            if(entries.containsKey(key))
                res.setEntry(key, entries.get(key) - iter.value());
            else
                res.setEntry(key, -iter.value());
        }

        return res;
    }

    public RealVector subtract(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return subtract((OpenMapRealVector)v);
        else
            return super.subtract(v);
    }

    public OpenMapRealVector unitVector()
        throws MathArithmeticException
    {
        OpenMapRealVector res = copy();
        res.unitize();
        return res;
    }

    public void unitize()
        throws MathArithmeticException
    {
        double norm = getNorm();
        if(isDefaultValue(norm))
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), iter.value() / norm))
            iter.advance();

    }

    public double[] toArray()
    {
        double res[] = new double[virtualSize];
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            res[iter.key()] = iter.value();
        }

        return res;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        long temp = Double.doubleToLongBits(epsilon);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        result = 31 * result + virtualSize;
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            temp = Double.doubleToLongBits(iter.value());
            result = 31 * result + (int)(temp ^ temp >> 32);
        }

        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof OpenMapRealVector))
            return false;
        OpenMapRealVector other = (OpenMapRealVector)obj;
        if(virtualSize != other.virtualSize)
            return false;
        if(Double.doubleToLongBits(epsilon) != Double.doubleToLongBits(other.epsilon))
            return false;
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            double test = other.getEntry(iter.key());
            if(Double.doubleToLongBits(test) != Double.doubleToLongBits(iter.value()))
                return false;
        }

        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iter = other.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            double test = iter.value();
            if(Double.doubleToLongBits(test) != Double.doubleToLongBits(getEntry(iter.key())))
                return false;
        }

        return true;
    }

    public double getSparsity()
    {
        return (double)entries.size() / (double)getDimension();
    }

    public Iterator sparseIterator()
    {
        return new OpenMapSparseIterator();
    }

    public volatile RealVector unitVector()
        throws MathArithmeticException
    {
        return unitVector();
    }

    public volatile RealVector ebeMultiply(RealVector x0)
        throws DimensionMismatchException
    {
        return ebeMultiply(x0);
    }

    public volatile RealVector ebeDivide(RealVector x0)
        throws DimensionMismatchException
    {
        return ebeDivide(x0);
    }

    public volatile RealVector copy()
    {
        return copy();
    }

    public volatile RealVector mapAddToSelf(double x0)
    {
        return mapAddToSelf(x0);
    }

    public volatile RealVector mapAdd(double x0)
    {
        return mapAdd(x0);
    }

    public volatile RealVector getSubVector(int x0, int x1)
        throws NotPositiveException, OutOfRangeException
    {
        return getSubVector(x0, x1);
    }

    public volatile RealVector append(double x0)
    {
        return append(x0);
    }

    public volatile RealVector append(RealVector x0)
    {
        return append(x0);
    }

    public static final double DEFAULT_ZERO_TOLERANCE = 9.9999999999999998E-013D;
    private static final long serialVersionUID = 0x79bd32107cb529bcL;
    private final OpenIntToDoubleHashMap entries;
    private final int virtualSize;
    private final double epsilon;

}
