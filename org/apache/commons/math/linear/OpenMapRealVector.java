// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenMapRealVector.java

package org.apache.commons.math.linear;

import java.io.Serializable;
import java.util.Iterator;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.util.OpenIntToDoubleHashMap;

// Referenced classes of package org.apache.commons.math.linear:
//            AbstractRealVector, OpenMapRealMatrix, SparseRealVector, MatrixIndexException, 
//            RealVector, RealMatrix

public class OpenMapRealVector extends AbstractRealVector
    implements SparseRealVector, Serializable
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

        private final org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter;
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

        private final org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter;
        final OpenMapRealVector this$0;

        protected OpenMapEntry(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter)
        {
            this$0 = OpenMapRealVector.this;
            super();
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
        return Math.abs(value) < epsilon;
    }

    public RealVector add(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return add((OpenMapRealVector)v);
        else
            return super.add(v);
    }

    public OpenMapRealVector add(OpenMapRealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        boolean copyThis = entries.size() > v.entries.size();
        OpenMapRealVector res = copyThis ? copy() : v.copy();
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = copyThis ? v.entries.iterator() : entries.iterator();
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
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = v.entries.iterator(); iter.hasNext(); res.setEntry(iter.key() + virtualSize, iter.value()))
            iter.advance();

        return res;
    }

    public OpenMapRealVector append(RealVector v)
    {
        if(v instanceof OpenMapRealVector)
            return append((OpenMapRealVector)v);
        else
            return append(v.getData());
    }

    public OpenMapRealVector append(double d)
    {
        OpenMapRealVector res = new OpenMapRealVector(this, 1);
        res.setEntry(virtualSize, d);
        return res;
    }

    public OpenMapRealVector append(double a[])
    {
        OpenMapRealVector res = new OpenMapRealVector(this, a.length);
        for(int i = 0; i < a.length; i++)
            res.setEntry(i + virtualSize, a[i]);

        return res;
    }

    public OpenMapRealVector copy()
    {
        return new OpenMapRealVector(this);
    }

    public double dotProduct(OpenMapRealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        boolean thisIsSmaller = entries.size() < v.entries.size();
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = thisIsSmaller ? entries.iterator() : v.entries.iterator();
        OpenIntToDoubleHashMap larger = thisIsSmaller ? v.entries : entries;
        double d;
        for(d = 0.0D; iter.hasNext(); d += iter.value() * larger.get(iter.key()))
            iter.advance();

        return d;
    }

    public double dotProduct(RealVector v)
        throws IllegalArgumentException
    {
        if(v instanceof OpenMapRealVector)
            return dotProduct((OpenMapRealVector)v);
        else
            return super.dotProduct(v);
    }

    public OpenMapRealVector ebeDivide(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), iter.value() / v.getEntry(iter.key())))
            iter.advance();

        return res;
    }

    public OpenMapRealVector ebeDivide(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), iter.value() / v[iter.key()]))
            iter.advance();

        return res;
    }

    public OpenMapRealVector ebeMultiply(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), iter.value() * v.getEntry(iter.key())))
            iter.advance();

        return res;
    }

    public OpenMapRealVector ebeMultiply(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = res.entries.iterator(); iter.hasNext(); res.setEntry(iter.key(), iter.value() * v[iter.key()]))
            iter.advance();

        return res;
    }

    public OpenMapRealVector getSubVector(int index, int n)
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + n) - 1);
        OpenMapRealVector res = new OpenMapRealVector(n);
        int end = index + n;
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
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

    public double[] getData()
    {
        double res[] = new double[virtualSize];
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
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

    public double getDistance(OpenMapRealVector v)
        throws IllegalArgumentException
    {
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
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
        return Math.sqrt(res);
    }

    public double getDistance(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getDistance((OpenMapRealVector)v);
        else
            return getDistance(v.getData());
    }

    public double getDistance(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        double res = 0.0D;
        for(int i = 0; i < v.length; i++)
        {
            double delta = entries.get(i) - v[i];
            res += delta * delta;
        }

        return Math.sqrt(res);
    }

    public double getEntry(int index)
        throws MatrixIndexException
    {
        checkIndex(index);
        return entries.get(index);
    }

    public double getL1Distance(OpenMapRealVector v)
    {
        double max = 0.0D;
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter;
        for(iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            double delta = Math.abs(iter.value() - v.getEntry(iter.key()));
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
                double delta = Math.abs(iter.value());
                max += Math.abs(delta);
            }
        } while(true);
        return max;
    }

    public double getL1Distance(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getL1Distance((OpenMapRealVector)v);
        else
            return getL1Distance(v.getData());
    }

    public double getL1Distance(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        double max = 0.0D;
        for(int i = 0; i < v.length; i++)
        {
            double delta = Math.abs(getEntry(i) - v[i]);
            max += delta;
        }

        return max;
    }

    private double getLInfDistance(OpenMapRealVector v)
    {
        double max = 0.0D;
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            iter.advance();
            double delta = Math.abs(iter.value() - v.getEntry(iter.key()));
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
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return getLInfDistance((OpenMapRealVector)v);
        else
            return getLInfDistance(v.getData());
    }

    public double getLInfDistance(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        double max = 0.0D;
        for(int i = 0; i < v.length; i++)
        {
            double delta = Math.abs(getEntry(i) - v[i]);
            if(delta > max)
                max = delta;
        }

        return max;
    }

    public boolean isInfinite()
    {
        boolean infiniteFound = false;
        org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator();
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
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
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

    public RealMatrix outerProduct(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        RealMatrix res = new OpenMapRealMatrix(virtualSize, virtualSize);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            int row = iter.key();
            double value = iter.value();
            int col = 0;
            while(col < virtualSize) 
            {
                res.setEntry(row, col, value * v[col]);
                col++;
            }
        }

        return res;
    }

    public RealVector projection(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        return v.mapMultiply(dotProduct(v) / v.dotProduct(v));
    }

    public OpenMapRealVector projection(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        return (OpenMapRealVector)projection(((RealVector) (new OpenMapRealVector(v))));
    }

    public void setEntry(int index, double value)
        throws MatrixIndexException
    {
        checkIndex(index);
        if(!isDefaultValue(value))
            entries.put(index, value);
        else
        if(entries.containsKey(index))
            entries.remove(index);
    }

    public void setSubVector(int index, RealVector v)
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + v.getDimension()) - 1);
        setSubVector(index, v.getData());
    }

    public void setSubVector(int index, double v[])
        throws MatrixIndexException
    {
        checkIndex(index);
        checkIndex((index + v.length) - 1);
        for(int i = 0; i < v.length; i++)
            setEntry(i + index, v[i]);

    }

    public void set(double value)
    {
        for(int i = 0; i < virtualSize; i++)
            setEntry(i, value);

    }

    public OpenMapRealVector subtract(OpenMapRealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        OpenMapRealVector res = copy();
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = v.getEntries().iterator(); iter.hasNext();)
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

    public OpenMapRealVector subtract(RealVector v)
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.getDimension());
        if(v instanceof OpenMapRealVector)
            return subtract((OpenMapRealVector)v);
        else
            return subtract(v.getData());
    }

    public OpenMapRealVector subtract(double v[])
        throws IllegalArgumentException
    {
        checkVectorDimensions(v.length);
        OpenMapRealVector res = new OpenMapRealVector(this);
        for(int i = 0; i < v.length; i++)
            if(entries.containsKey(i))
                res.setEntry(i, entries.get(i) - v[i]);
            else
                res.setEntry(i, -v[i]);

        return res;
    }

    public OpenMapRealVector unitVector()
    {
        OpenMapRealVector res = copy();
        res.unitize();
        return res;
    }

    public void unitize()
    {
        double norm = getNorm();
        if(isDefaultValue(norm))
            throw MathRuntimeException.createArithmeticException("cannot normalize a zero norm vector", new Object[0]);
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext(); entries.put(iter.key(), iter.value() / norm))
            iter.advance();

    }

    public double[] toArray()
    {
        return getData();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        long temp = Double.doubleToLongBits(epsilon);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        result = 31 * result + virtualSize;
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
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
        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = entries.iterator(); iter.hasNext();)
        {
            iter.advance();
            double test = other.getEntry(iter.key());
            if(Double.doubleToLongBits(test) != Double.doubleToLongBits(iter.value()))
                return false;
        }

        for(org.apache.commons.math.util.OpenIntToDoubleHashMap.Iterator iter = other.getEntries().iterator(); iter.hasNext();)
        {
            iter.advance();
            double test = iter.value();
            if(Double.doubleToLongBits(test) != Double.doubleToLongBits(getEntry(iter.key())))
                return false;
        }

        return true;
    }

    public double getSparcity()
    {
        return (double)entries.size() / (double)getDimension();
    }

    public Iterator sparseIterator()
    {
        return new OpenMapSparseIterator();
    }

    public volatile RealVector unitVector()
    {
        return unitVector();
    }

    public volatile RealVector projection(double x0[])
        throws IllegalArgumentException
    {
        return projection(x0);
    }

    public volatile RealVector ebeMultiply(double x0[])
        throws IllegalArgumentException
    {
        return ebeMultiply(x0);
    }

    public volatile RealVector ebeDivide(double x0[])
        throws IllegalArgumentException
    {
        return ebeDivide(x0);
    }

    public volatile AbstractRealVector copy()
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

    public volatile RealVector subtract(RealVector x0)
        throws IllegalArgumentException
    {
        return subtract(x0);
    }

    public volatile RealVector subtract(double x0[])
        throws IllegalArgumentException
    {
        return subtract(x0);
    }

    public volatile RealVector getSubVector(int x0, int x1)
        throws MatrixIndexException
    {
        return getSubVector(x0, x1);
    }

    public volatile RealVector append(double x0[])
    {
        return append(x0);
    }

    public volatile RealVector append(double x0)
    {
        return append(x0);
    }

    public volatile RealVector append(RealVector x0)
    {
        return append(x0);
    }

    public volatile RealVector ebeDivide(RealVector x0)
        throws IllegalArgumentException
    {
        return ebeDivide(x0);
    }

    public volatile RealVector ebeMultiply(RealVector x0)
        throws IllegalArgumentException
    {
        return ebeMultiply(x0);
    }

    public volatile RealVector copy()
    {
        return copy();
    }

    public static final double DEFAULT_ZERO_TOLERANCE = 9.9999999999999998E-013D;
    private static final long serialVersionUID = 0x79bd32107cb529bcL;
    private final OpenIntToDoubleHashMap entries;
    private final int virtualSize;
    private double epsilon;

}
