// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayRealVector.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealVector, MatrixUtils, RealMatrix, RealVectorFormat, 
//            RealVectorPreservingVisitor, RealVectorChangingVisitor

public class ArrayRealVector extends RealVector
    implements Serializable
{

    public ArrayRealVector()
    {
        data = new double[0];
    }

    public ArrayRealVector(int size)
    {
        data = new double[size];
    }

    public ArrayRealVector(int size, double preset)
    {
        data = new double[size];
        Arrays.fill(data, preset);
    }

    public ArrayRealVector(double d[])
    {
        data = (double[])d.clone();
    }

    public ArrayRealVector(double d[], boolean copyArray)
        throws NullArgumentException
    {
        if(d == null)
        {
            throw new NullArgumentException();
        } else
        {
            data = copyArray ? (double[])d.clone() : d;
            return;
        }
    }

    public ArrayRealVector(double d[], int pos, int size)
        throws NullArgumentException, NumberIsTooLargeException
    {
        if(d == null)
            throw new NullArgumentException();
        if(d.length < pos + size)
        {
            throw new NumberIsTooLargeException(Integer.valueOf(pos + size), Integer.valueOf(d.length), true);
        } else
        {
            data = new double[size];
            System.arraycopy(d, pos, data, 0, size);
            return;
        }
    }

    public ArrayRealVector(Double d[])
    {
        data = new double[d.length];
        for(int i = 0; i < d.length; i++)
            data[i] = d[i].doubleValue();

    }

    public ArrayRealVector(Double d[], int pos, int size)
        throws NullArgumentException, NumberIsTooLargeException
    {
        if(d == null)
            throw new NullArgumentException();
        if(d.length < pos + size)
            throw new NumberIsTooLargeException(Integer.valueOf(pos + size), Integer.valueOf(d.length), true);
        data = new double[size];
        for(int i = pos; i < pos + size; i++)
            data[i - pos] = d[i].doubleValue();

    }

    public ArrayRealVector(RealVector v)
        throws NullArgumentException
    {
        if(v == null)
            throw new NullArgumentException();
        data = new double[v.getDimension()];
        for(int i = 0; i < data.length; i++)
            data[i] = v.getEntry(i);

    }

    public ArrayRealVector(ArrayRealVector v)
        throws NullArgumentException
    {
        this(v, true);
    }

    public ArrayRealVector(ArrayRealVector v, boolean deep)
    {
        data = deep ? (double[])v.data.clone() : v.data;
    }

    public ArrayRealVector(ArrayRealVector v1, ArrayRealVector v2)
    {
        data = new double[v1.data.length + v2.data.length];
        System.arraycopy(v1.data, 0, data, 0, v1.data.length);
        System.arraycopy(v2.data, 0, data, v1.data.length, v2.data.length);
    }

    public ArrayRealVector(ArrayRealVector v1, RealVector v2)
    {
        int l1 = v1.data.length;
        int l2 = v2.getDimension();
        data = new double[l1 + l2];
        System.arraycopy(v1.data, 0, data, 0, l1);
        for(int i = 0; i < l2; i++)
            data[l1 + i] = v2.getEntry(i);

    }

    public ArrayRealVector(RealVector v1, ArrayRealVector v2)
    {
        int l1 = v1.getDimension();
        int l2 = v2.data.length;
        data = new double[l1 + l2];
        for(int i = 0; i < l1; i++)
            data[i] = v1.getEntry(i);

        System.arraycopy(v2.data, 0, data, l1, l2);
    }

    public ArrayRealVector(ArrayRealVector v1, double v2[])
    {
        int l1 = v1.getDimension();
        int l2 = v2.length;
        data = new double[l1 + l2];
        System.arraycopy(v1.data, 0, data, 0, l1);
        System.arraycopy(v2, 0, data, l1, l2);
    }

    public ArrayRealVector(double v1[], ArrayRealVector v2)
    {
        int l1 = v1.length;
        int l2 = v2.getDimension();
        data = new double[l1 + l2];
        System.arraycopy(v1, 0, data, 0, l1);
        System.arraycopy(v2.data, 0, data, l1, l2);
    }

    public ArrayRealVector(double v1[], double v2[])
    {
        int l1 = v1.length;
        int l2 = v2.length;
        data = new double[l1 + l2];
        System.arraycopy(v1, 0, data, 0, l1);
        System.arraycopy(v2, 0, data, l1, l2);
    }

    public ArrayRealVector copy()
    {
        return new ArrayRealVector(this, true);
    }

    public ArrayRealVector add(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            int dim = vData.length;
            checkVectorDimensions(dim);
            ArrayRealVector result = new ArrayRealVector(dim);
            double resultData[] = result.data;
            for(int i = 0; i < dim; i++)
                resultData[i] = data[i] + vData[i];

            return result;
        }
        checkVectorDimensions(v);
        double out[] = (double[])data.clone();
        for(Iterator it = v.iterator(); it.hasNext();)
        {
            RealVector.Entry e = (RealVector.Entry)it.next();
            out[e.getIndex()] += e.getValue();
        }

        return new ArrayRealVector(out, false);
    }

    public ArrayRealVector subtract(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            int dim = vData.length;
            checkVectorDimensions(dim);
            ArrayRealVector result = new ArrayRealVector(dim);
            double resultData[] = result.data;
            for(int i = 0; i < dim; i++)
                resultData[i] = data[i] - vData[i];

            return result;
        }
        checkVectorDimensions(v);
        double out[] = (double[])data.clone();
        for(Iterator it = v.iterator(); it.hasNext();)
        {
            RealVector.Entry e = (RealVector.Entry)it.next();
            out[e.getIndex()] -= e.getValue();
        }

        return new ArrayRealVector(out, false);
    }

    public ArrayRealVector map(UnivariateFunction function)
    {
        return copy().mapToSelf(function);
    }

    public ArrayRealVector mapToSelf(UnivariateFunction function)
    {
        for(int i = 0; i < data.length; i++)
            data[i] = function.value(data[i]);

        return this;
    }

    public RealVector mapAddToSelf(double d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] += d;

        return this;
    }

    public RealVector mapSubtractToSelf(double d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] -= d;

        return this;
    }

    public RealVector mapMultiplyToSelf(double d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] *= d;

        return this;
    }

    public RealVector mapDivideToSelf(double d)
    {
        for(int i = 0; i < data.length; i++)
            data[i] /= d;

        return this;
    }

    public ArrayRealVector ebeMultiply(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            int dim = vData.length;
            checkVectorDimensions(dim);
            ArrayRealVector result = new ArrayRealVector(dim);
            double resultData[] = result.data;
            for(int i = 0; i < dim; i++)
                resultData[i] = data[i] * vData[i];

            return result;
        }
        checkVectorDimensions(v);
        double out[] = (double[])data.clone();
        for(int i = 0; i < data.length; i++)
            out[i] *= v.getEntry(i);

        return new ArrayRealVector(out, false);
    }

    public ArrayRealVector ebeDivide(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            int dim = vData.length;
            checkVectorDimensions(dim);
            ArrayRealVector result = new ArrayRealVector(dim);
            double resultData[] = result.data;
            for(int i = 0; i < dim; i++)
                resultData[i] = data[i] / vData[i];

            return result;
        }
        checkVectorDimensions(v);
        double out[] = (double[])data.clone();
        for(int i = 0; i < data.length; i++)
            out[i] /= v.getEntry(i);

        return new ArrayRealVector(out, false);
    }

    public double[] getDataRef()
    {
        return data;
    }

    public double dotProduct(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            checkVectorDimensions(vData.length);
            double dot = 0.0D;
            for(int i = 0; i < data.length; i++)
                dot += data[i] * vData[i];

            return dot;
        } else
        {
            return super.dotProduct(v);
        }
    }

    public double getNorm()
    {
        double sum = 0.0D;
        double arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double a = arr$[i$];
            sum += a * a;
        }

        return FastMath.sqrt(sum);
    }

    public double getL1Norm()
    {
        double sum = 0.0D;
        double arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double a = arr$[i$];
            sum += FastMath.abs(a);
        }

        return sum;
    }

    public double getLInfNorm()
    {
        double max = 0.0D;
        double arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double a = arr$[i$];
            max = FastMath.max(max, FastMath.abs(a));
        }

        return max;
    }

    public double getDistance(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            checkVectorDimensions(vData.length);
            double sum = 0.0D;
            for(int i = 0; i < data.length; i++)
            {
                double delta = data[i] - vData[i];
                sum += delta * delta;
            }

            return FastMath.sqrt(sum);
        }
        checkVectorDimensions(v);
        double sum = 0.0D;
        for(int i = 0; i < data.length; i++)
        {
            double delta = data[i] - v.getEntry(i);
            sum += delta * delta;
        }

        return FastMath.sqrt(sum);
    }

    public double getL1Distance(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            checkVectorDimensions(vData.length);
            double sum = 0.0D;
            for(int i = 0; i < data.length; i++)
            {
                double delta = data[i] - vData[i];
                sum += FastMath.abs(delta);
            }

            return sum;
        }
        checkVectorDimensions(v);
        double sum = 0.0D;
        for(int i = 0; i < data.length; i++)
        {
            double delta = data[i] - v.getEntry(i);
            sum += FastMath.abs(delta);
        }

        return sum;
    }

    public double getLInfDistance(RealVector v)
        throws DimensionMismatchException
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            checkVectorDimensions(vData.length);
            double max = 0.0D;
            for(int i = 0; i < data.length; i++)
            {
                double delta = data[i] - vData[i];
                max = FastMath.max(max, FastMath.abs(delta));
            }

            return max;
        }
        checkVectorDimensions(v);
        double max = 0.0D;
        for(int i = 0; i < data.length; i++)
        {
            double delta = data[i] - v.getEntry(i);
            max = FastMath.max(max, FastMath.abs(delta));
        }

        return max;
    }

    public RealMatrix outerProduct(RealVector v)
    {
        if(v instanceof ArrayRealVector)
        {
            double vData[] = ((ArrayRealVector)v).data;
            int m = data.length;
            int n = vData.length;
            RealMatrix out = MatrixUtils.createRealMatrix(m, n);
            for(int i = 0; i < m; i++)
            {
                for(int j = 0; j < n; j++)
                    out.setEntry(i, j, data[i] * vData[j]);

            }

            return out;
        }
        int m = data.length;
        int n = v.getDimension();
        RealMatrix out = MatrixUtils.createRealMatrix(m, n);
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
                out.setEntry(i, j, data[i] * v.getEntry(j));

        }

        return out;
    }

    public double getEntry(int index)
        throws OutOfRangeException
    {
        try
        {
            return data[index];
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(getDimension() - 1));
        }
    }

    public int getDimension()
    {
        return data.length;
    }

    public RealVector append(RealVector v)
    {
        try
        {
            return new ArrayRealVector(this, (ArrayRealVector)v);
        }
        catch(ClassCastException cce)
        {
            return new ArrayRealVector(this, v);
        }
    }

    public ArrayRealVector append(ArrayRealVector v)
    {
        return new ArrayRealVector(this, v);
    }

    public RealVector append(double in)
    {
        double out[] = new double[data.length + 1];
        System.arraycopy(data, 0, out, 0, data.length);
        out[data.length] = in;
        return new ArrayRealVector(out, false);
    }

    public RealVector getSubVector(int index, int n)
        throws OutOfRangeException, NotPositiveException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, Integer.valueOf(n));
        ArrayRealVector out = new ArrayRealVector(n);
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

    public void setEntry(int index, double value)
        throws OutOfRangeException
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

    public void addToEntry(int index, double increment)
        throws OutOfRangeException
    {
        try
        {
            data[index] += increment;
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new OutOfRangeException(LocalizedFormats.INDEX, Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(data.length - 1));
        }
    }

    public void setSubVector(int index, RealVector v)
        throws OutOfRangeException
    {
        if(v instanceof ArrayRealVector)
            setSubVector(index, ((ArrayRealVector)v).data);
        else
            try
            {
                for(int i = index; i < index + v.getDimension(); i++)
                    data[i] = v.getEntry(i - index);

            }
            catch(IndexOutOfBoundsException e)
            {
                checkIndex(index);
                checkIndex((index + v.getDimension()) - 1);
            }
    }

    public void setSubVector(int index, double v[])
        throws OutOfRangeException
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

    public void set(double value)
    {
        Arrays.fill(data, value);
    }

    public double[] toArray()
    {
        return (double[])data.clone();
    }

    public String toString()
    {
        return DEFAULT_FORMAT.format(this);
    }

    protected void checkVectorDimensions(RealVector v)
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

    public boolean isNaN()
    {
        double arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double v = arr$[i$];
            if(Double.isNaN(v))
                return true;
        }

        return false;
    }

    public boolean isInfinite()
    {
        if(isNaN())
            return false;
        double arr$[] = data;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double v = arr$[i$];
            if(Double.isInfinite(v))
                return true;
        }

        return false;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(!(other instanceof RealVector))
            return false;
        RealVector rhs = (RealVector)other;
        if(data.length != rhs.getDimension())
            return false;
        if(rhs.isNaN())
            return isNaN();
        for(int i = 0; i < data.length; i++)
            if(data[i] != rhs.getEntry(i))
                return false;

        return true;
    }

    public int hashCode()
    {
        if(isNaN())
            return 9;
        else
            return MathUtils.hash(data);
    }

    public ArrayRealVector combine(double a, double b, RealVector y)
        throws DimensionMismatchException
    {
        return copy().combineToSelf(a, b, y);
    }

    public ArrayRealVector combineToSelf(double a, double b, RealVector y)
        throws DimensionMismatchException
    {
        if(y instanceof ArrayRealVector)
        {
            double yData[] = ((ArrayRealVector)y).data;
            checkVectorDimensions(yData.length);
            for(int i = 0; i < data.length; i++)
                data[i] = a * data[i] + b * yData[i];

        } else
        {
            checkVectorDimensions(y);
            for(int i = 0; i < data.length; i++)
                data[i] = a * data[i] + b * y.getEntry(i);

        }
        return this;
    }

    public double walkInDefaultOrder(RealVectorPreservingVisitor visitor)
    {
        visitor.start(data.length, 0, data.length - 1);
        for(int i = 0; i < data.length; i++)
            visitor.visit(i, data[i]);

        return visitor.end();
    }

    public double walkInDefaultOrder(RealVectorPreservingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(data.length, start, end);
        for(int i = start; i <= end; i++)
            visitor.visit(i, data[i]);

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
        visitor.start(data.length, 0, data.length - 1);
        for(int i = 0; i < data.length; i++)
            data[i] = visitor.visit(i, data[i]);

        return visitor.end();
    }

    public double walkInDefaultOrder(RealVectorChangingVisitor visitor, int start, int end)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkIndices(start, end);
        visitor.start(data.length, start, end);
        for(int i = start; i <= end; i++)
            data[i] = visitor.visit(i, data[i]);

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

    public volatile RealVector combineToSelf(double x0, double x1, RealVector x2)
        throws DimensionMismatchException
    {
        return combineToSelf(x0, x1, x2);
    }

    public volatile RealVector combine(double x0, double x1, RealVector x2)
        throws DimensionMismatchException
    {
        return combine(x0, x1, x2);
    }

    public volatile RealVector mapToSelf(UnivariateFunction x0)
    {
        return mapToSelf(x0);
    }

    public volatile RealVector map(UnivariateFunction x0)
    {
        return map(x0);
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

    public volatile RealVector subtract(RealVector x0)
        throws DimensionMismatchException
    {
        return subtract(x0);
    }

    public volatile RealVector add(RealVector x0)
        throws DimensionMismatchException
    {
        return add(x0);
    }

    private static final long serialVersionUID = 0xf0c341fa55d225c5L;
    private static final RealVectorFormat DEFAULT_FORMAT = RealVectorFormat.getInstance();
    private double data[];

}
