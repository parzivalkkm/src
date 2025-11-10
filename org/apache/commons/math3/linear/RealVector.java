// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVector.java

package org.apache.commons.math3.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.math3.analysis.FunctionUtils;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.function.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.linear:
//            SparseRealVector, OpenMapRealMatrix, Array2DRowRealMatrix, RealMatrix, 
//            RealVectorPreservingVisitor, RealVectorChangingVisitor

public abstract class RealVector
{
    protected class SparseEntryIterator
        implements Iterator
    {

        protected void advance(Entry e)
        {
            if(e == null)
                return;
            do
                e.setIndex(e.getIndex() + 1);
            while(e.getIndex() < dim && e.getValue() == 0.0D);
            if(e.getIndex() >= dim)
                e.setIndex(-1);
        }

        public boolean hasNext()
        {
            return next.getIndex() >= 0;
        }

        public Entry next()
        {
            int index = next.getIndex();
            if(index < 0)
            {
                throw new NoSuchElementException();
            } else
            {
                current.setIndex(index);
                advance(next);
                return current;
            }
        }

        public void remove()
            throws MathUnsupportedOperationException
        {
            throw new MathUnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final int dim;
        private Entry current;
        private Entry next;
        final RealVector this$0;

        protected SparseEntryIterator()
        {
            this$0 = RealVector.this;
            super();
            dim = getDimension();
            current = new Entry();
            next = new Entry();
            if(next.getValue() == 0.0D)
                advance(next);
        }
    }

    protected class Entry
    {

        public double getValue()
        {
            return getEntry(getIndex());
        }

        public void setValue(double value)
        {
            setEntry(getIndex(), value);
        }

        public int getIndex()
        {
            return index;
        }

        public void setIndex(int index)
        {
            this.index = index;
        }

        private int index;
        final RealVector this$0;

        public Entry()
        {
            this$0 = RealVector.this;
            super();
            setIndex(0);
        }
    }


    public RealVector()
    {
    }

    public abstract int getDimension();

    public abstract double getEntry(int i)
        throws OutOfRangeException;

    public abstract void setEntry(int i, double d)
        throws OutOfRangeException;

    public void addToEntry(int index, double increment)
        throws OutOfRangeException
    {
        setEntry(index, getEntry(index) + increment);
    }

    public abstract RealVector append(RealVector realvector);

    public abstract RealVector append(double d);

    public abstract RealVector getSubVector(int i, int j)
        throws NotPositiveException, OutOfRangeException;

    public abstract void setSubVector(int i, RealVector realvector)
        throws OutOfRangeException;

    public abstract boolean isNaN();

    public abstract boolean isInfinite();

    protected void checkVectorDimensions(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v.getDimension());
    }

    protected void checkVectorDimensions(int n)
        throws DimensionMismatchException
    {
        int d = getDimension();
        if(d != n)
            throw new DimensionMismatchException(d, n);
        else
            return;
    }

    protected void checkIndex(int index)
        throws OutOfRangeException
    {
        if(index < 0 || index >= getDimension())
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(getDimension() - 1));
        else
            return;
    }

    protected void checkIndices(int start, int end)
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

    public RealVector add(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        RealVector result = v.copy();
        Entry e;
        int index;
        for(Iterator it = iterator(); it.hasNext(); result.setEntry(index, e.getValue() + result.getEntry(index)))
        {
            e = (Entry)it.next();
            index = e.getIndex();
        }

        return result;
    }

    public RealVector subtract(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        RealVector result = v.mapMultiply(-1D);
        Entry e;
        int index;
        for(Iterator it = iterator(); it.hasNext(); result.setEntry(index, e.getValue() + result.getEntry(index)))
        {
            e = (Entry)it.next();
            index = e.getIndex();
        }

        return result;
    }

    public RealVector mapAdd(double d)
    {
        return copy().mapAddToSelf(d);
    }

    public RealVector mapAddToSelf(double d)
    {
        if(d != 0.0D)
            return mapToSelf(FunctionUtils.fix2ndArgument(new Add(), d));
        else
            return this;
    }

    public abstract RealVector copy();

    public double dotProduct(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        double d = 0.0D;
        int n = getDimension();
        for(int i = 0; i < n; i++)
            d += getEntry(i) * v.getEntry(i);

        return d;
    }

    public double cosine(RealVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        double norm = getNorm();
        double vNorm = v.getNorm();
        if(norm == 0.0D || vNorm == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        else
            return dotProduct(v) / (norm * vNorm);
    }

    public abstract RealVector ebeDivide(RealVector realvector)
        throws DimensionMismatchException;

    public abstract RealVector ebeMultiply(RealVector realvector)
        throws DimensionMismatchException;

    public double getDistance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        double d = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            double diff = e.getValue() - v.getEntry(e.getIndex());
            d += diff * diff;
        }

        return FastMath.sqrt(d);
    }

    public double getNorm()
    {
        double sum = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            double value = e.getValue();
            sum += value * value;
        }

        return FastMath.sqrt(sum);
    }

    public double getL1Norm()
    {
        double norm = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            norm += FastMath.abs(e.getValue());
        }

        return norm;
    }

    public double getLInfNorm()
    {
        double norm = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            norm = FastMath.max(norm, FastMath.abs(e.getValue()));
        }

        return norm;
    }

    public double getL1Distance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        double d = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            d += FastMath.abs(e.getValue() - v.getEntry(e.getIndex()));
        }

        return d;
    }

    public double getLInfDistance(RealVector v)
        throws DimensionMismatchException
    {
        checkVectorDimensions(v);
        double d = 0.0D;
        for(Iterator it = iterator(); it.hasNext();)
        {
            Entry e = (Entry)it.next();
            d = FastMath.max(FastMath.abs(e.getValue() - v.getEntry(e.getIndex())), d);
        }

        return d;
    }

    public int getMinIndex()
    {
        int minIndex = -1;
        double minValue = (1.0D / 0.0D);
        Iterator iterator = iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Entry entry = (Entry)iterator.next();
            if(entry.getValue() <= minValue)
            {
                minIndex = entry.getIndex();
                minValue = entry.getValue();
            }
        } while(true);
        return minIndex;
    }

    public double getMinValue()
    {
        int minIndex = getMinIndex();
        return minIndex >= 0 ? getEntry(minIndex) : (0.0D / 0.0D);
    }

    public int getMaxIndex()
    {
        int maxIndex = -1;
        double maxValue = (-1.0D / 0.0D);
        Iterator iterator = iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Entry entry = (Entry)iterator.next();
            if(entry.getValue() >= maxValue)
            {
                maxIndex = entry.getIndex();
                maxValue = entry.getValue();
            }
        } while(true);
        return maxIndex;
    }

    public double getMaxValue()
    {
        int maxIndex = getMaxIndex();
        return maxIndex >= 0 ? getEntry(maxIndex) : (0.0D / 0.0D);
    }

    public RealVector mapMultiply(double d)
    {
        return copy().mapMultiplyToSelf(d);
    }

    public RealVector mapMultiplyToSelf(double d)
    {
        return mapToSelf(FunctionUtils.fix2ndArgument(new Multiply(), d));
    }

    public RealVector mapSubtract(double d)
    {
        return copy().mapSubtractToSelf(d);
    }

    public RealVector mapSubtractToSelf(double d)
    {
        return mapAddToSelf(-d);
    }

    public RealVector mapDivide(double d)
    {
        return copy().mapDivideToSelf(d);
    }

    public RealVector mapDivideToSelf(double d)
    {
        return mapToSelf(FunctionUtils.fix2ndArgument(new Divide(), d));
    }

    public RealMatrix outerProduct(RealVector v)
    {
        int m = getDimension();
        int n = v.getDimension();
        RealMatrix product;
        if((v instanceof SparseRealVector) || (this instanceof SparseRealVector))
            product = new OpenMapRealMatrix(m, n);
        else
            product = new Array2DRowRealMatrix(m, n);
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
                product.setEntry(i, j, getEntry(i) * v.getEntry(j));

        }

        return product;
    }

    public RealVector projection(RealVector v)
        throws DimensionMismatchException, MathArithmeticException
    {
        double norm2 = v.dotProduct(v);
        if(norm2 == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        else
            return v.mapMultiply(dotProduct(v) / v.dotProduct(v));
    }

    public void set(double value)
    {
        Entry e;
        for(Iterator it = iterator(); it.hasNext(); e.setValue(value))
            e = (Entry)it.next();

    }

    public double[] toArray()
    {
        int dim = getDimension();
        double values[] = new double[dim];
        for(int i = 0; i < dim; i++)
            values[i] = getEntry(i);

        return values;
    }

    public RealVector unitVector()
        throws MathArithmeticException
    {
        double norm = getNorm();
        if(norm == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        else
            return mapDivide(norm);
    }

    public void unitize()
        throws MathArithmeticException
    {
        double norm = getNorm();
        if(norm == 0.0D)
        {
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        } else
        {
            mapDivideToSelf(getNorm());
            return;
        }
    }

    public Iterator sparseIterator()
    {
        return new SparseEntryIterator();
    }

    public Iterator iterator()
    {
        final int dim = getDimension();
        return new Iterator() {

            public boolean hasNext()
            {
                return i < dim;
            }

            public Entry next()
            {
                if(i < dim)
                {
                    e.setIndex(i++);
                    return e;
                } else
                {
                    throw new NoSuchElementException();
                }
            }

            public void remove()
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            private int i;
            private Entry e;
            final int val$dim;
            final RealVector this$0;

            
            {
                this$0 = RealVector.this;
                dim = j;
                super();
                i = 0;
                e = new Entry();
            }
        }
;
    }

    public RealVector map(UnivariateFunction function)
    {
        return copy().mapToSelf(function);
    }

    public RealVector mapToSelf(UnivariateFunction function)
    {
        Entry e;
        for(Iterator it = iterator(); it.hasNext(); e.setValue(function.value(e.getValue())))
            e = (Entry)it.next();

        return this;
    }

    public RealVector combine(double a, double b, RealVector y)
        throws DimensionMismatchException
    {
        return copy().combineToSelf(a, b, y);
    }

    public RealVector combineToSelf(double a, double b, RealVector y)
        throws DimensionMismatchException
    {
        checkVectorDimensions(y);
        for(int i = 0; i < getDimension(); i++)
        {
            double xi = getEntry(i);
            double yi = y.getEntry(i);
            setEntry(i, a * xi + b * yi);
        }

        return this;
    }

    public double walkInDefaultOrder(RealVectorPreservingVisitor visitor)
    {
        int dim = getDimension();
        visitor.start(dim, 0, dim - 1);
        for(int i = 0; i < dim; i++)
            visitor.visit(i, getEntry(i));

        return visitor.end();
    }

    public double walkInDefaultOrder(RealVectorPreservingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(getDimension(), start, end);
        for(int i = start; i <= end; i++)
            visitor.visit(i, getEntry(i));

        return visitor.end();
    }

    public double walkInOptimizedOrder(RealVectorPreservingVisitor visitor)
    {
        return walkInDefaultOrder(visitor);
    }

    public double walkInOptimizedOrder(RealVectorPreservingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInDefaultOrder(visitor, start, end);
    }

    public double walkInDefaultOrder(RealVectorChangingVisitor visitor)
    {
        int dim = getDimension();
        visitor.start(dim, 0, dim - 1);
        for(int i = 0; i < dim; i++)
            setEntry(i, visitor.visit(i, getEntry(i)));

        return visitor.end();
    }

    public double walkInDefaultOrder(RealVectorChangingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(getDimension(), start, end);
        for(int i = start; i <= end; i++)
            setEntry(i, visitor.visit(i, getEntry(i)));

        return visitor.end();
    }

    public double walkInOptimizedOrder(RealVectorChangingVisitor visitor)
    {
        return walkInDefaultOrder(visitor);
    }

    public double walkInOptimizedOrder(RealVectorChangingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInDefaultOrder(visitor, start, end);
    }

    public boolean equals(Object other)
        throws MathUnsupportedOperationException
    {
        throw new MathUnsupportedOperationException();
    }

    public int hashCode()
        throws MathUnsupportedOperationException
    {
        throw new MathUnsupportedOperationException();
    }

    public static RealVector unmodifiableRealVector(RealVector v)
    {
        return new RealVector(v) {
        class UnmodifiableEntry extends Entry
        {

            public double getValue()
            {
                return v.getEntry(getIndex());
            }

            public void setValue(double value)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            final _cls2 this$0;

            UnmodifiableEntry()
            {
                this$0 = _cls2.this;
                super();
            }
        }


            public RealVector mapToSelf(UnivariateFunction function)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealVector map(UnivariateFunction function)
            {
                return v.map(function);
            }

            public Iterator iterator()
            {
                final Iterator i = v.iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return i.hasNext();
                    }

                    public Entry next()
                    {
                        e.setIndex(((Entry)i.next()).getIndex());
                        return e;
                    }

                    public void remove()
                        throws MathUnsupportedOperationException
                    {
                        throw new MathUnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private final UnmodifiableEntry e;
                    final Iterator val$i;
                    final _cls2 this$0;

                    
                    {
                        this$0 = _cls2.this;
                        i = iterator1;
                        super();
                        e = new UnmodifiableEntry();
                    }
                }
;
            }

            public Iterator sparseIterator()
            {
                final Iterator i = v.sparseIterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return i.hasNext();
                    }

                    public Entry next()
                    {
                        e.setIndex(((Entry)i.next()).getIndex());
                        return e;
                    }

                    public void remove()
                        throws MathUnsupportedOperationException
                    {
                        throw new MathUnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private final UnmodifiableEntry e;
                    final Iterator val$i;
                    final _cls2 this$0;

                    
                    {
                        this$0 = _cls2.this;
                        i = iterator1;
                        super();
                        e = new UnmodifiableEntry();
                    }
                }
;
            }

            public RealVector copy()
            {
                return v.copy();
            }

            public RealVector add(RealVector w)
                throws DimensionMismatchException
            {
                return v.add(w);
            }

            public RealVector subtract(RealVector w)
                throws DimensionMismatchException
            {
                return v.subtract(w);
            }

            public RealVector mapAdd(double d)
            {
                return v.mapAdd(d);
            }

            public RealVector mapAddToSelf(double d)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealVector mapSubtract(double d)
            {
                return v.mapSubtract(d);
            }

            public RealVector mapSubtractToSelf(double d)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealVector mapMultiply(double d)
            {
                return v.mapMultiply(d);
            }

            public RealVector mapMultiplyToSelf(double d)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealVector mapDivide(double d)
            {
                return v.mapDivide(d);
            }

            public RealVector mapDivideToSelf(double d)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealVector ebeMultiply(RealVector w)
                throws DimensionMismatchException
            {
                return v.ebeMultiply(w);
            }

            public RealVector ebeDivide(RealVector w)
                throws DimensionMismatchException
            {
                return v.ebeDivide(w);
            }

            public double dotProduct(RealVector w)
                throws DimensionMismatchException
            {
                return v.dotProduct(w);
            }

            public double cosine(RealVector w)
                throws DimensionMismatchException, MathArithmeticException
            {
                return v.cosine(w);
            }

            public double getNorm()
            {
                return v.getNorm();
            }

            public double getL1Norm()
            {
                return v.getL1Norm();
            }

            public double getLInfNorm()
            {
                return v.getLInfNorm();
            }

            public double getDistance(RealVector w)
                throws DimensionMismatchException
            {
                return v.getDistance(w);
            }

            public double getL1Distance(RealVector w)
                throws DimensionMismatchException
            {
                return v.getL1Distance(w);
            }

            public double getLInfDistance(RealVector w)
                throws DimensionMismatchException
            {
                return v.getLInfDistance(w);
            }

            public RealVector unitVector()
                throws MathArithmeticException
            {
                return v.unitVector();
            }

            public void unitize()
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public RealMatrix outerProduct(RealVector w)
            {
                return v.outerProduct(w);
            }

            public double getEntry(int index)
                throws OutOfRangeException
            {
                return v.getEntry(index);
            }

            public void setEntry(int index, double value)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public void addToEntry(int index, double value)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public int getDimension()
            {
                return v.getDimension();
            }

            public RealVector append(RealVector w)
            {
                return v.append(w);
            }

            public RealVector append(double d)
            {
                return v.append(d);
            }

            public RealVector getSubVector(int index, int n)
                throws OutOfRangeException, NotPositiveException
            {
                return v.getSubVector(index, n);
            }

            public void setSubVector(int index, RealVector w)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public void set(double value)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            public double[] toArray()
            {
                return v.toArray();
            }

            public boolean isNaN()
            {
                return v.isNaN();
            }

            public boolean isInfinite()
            {
                return v.isInfinite();
            }

            public RealVector combine(double a, double b, RealVector y)
                throws DimensionMismatchException
            {
                return v.combine(a, b, y);
            }

            public RealVector combineToSelf(double a, double b, RealVector y)
                throws MathUnsupportedOperationException
            {
                throw new MathUnsupportedOperationException();
            }

            final RealVector val$v;

            
            {
                v = realvector;
                super();
            }
        }
;
    }
}
