// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableDoubleArray.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.primitives:
//            Doubles

public final class ImmutableDoubleArray
    implements Serializable
{
    static class AsList extends AbstractList
        implements RandomAccess, Serializable
    {

        public int size()
        {
            return parent.length();
        }

        public Double get(int index)
        {
            return Double.valueOf(parent.get(index));
        }

        public boolean contains(Object target)
        {
            return indexOf(target) >= 0;
        }

        public int indexOf(Object target)
        {
            return (target instanceof Double) ? parent.indexOf(((Double)target).doubleValue()) : -1;
        }

        public int lastIndexOf(Object target)
        {
            return (target instanceof Double) ? parent.lastIndexOf(((Double)target).doubleValue()) : -1;
        }

        public List subList(int fromIndex, int toIndex)
        {
            return parent.subArray(fromIndex, toIndex).asList();
        }

        public boolean equals(Object object)
        {
            List that;
            if(object instanceof AsList)
            {
                that = (AsList)object;
                return parent.equals(((AsList) (that)).parent);
            }
            if(!(object instanceof List))
                return false;
            that = (List)object;
            if(size() != that.size())
                return false;
            int i = parent.start;
            for(Iterator iterator = that.iterator(); iterator.hasNext();)
            {
                Object element = iterator.next();
                if(!(element instanceof Double) || !ImmutableDoubleArray.areEqual(parent.array[i++], ((Double)element).doubleValue()))
                    return false;
            }

            return true;
        }

        public int hashCode()
        {
            return parent.hashCode();
        }

        public String toString()
        {
            return parent.toString();
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final ImmutableDoubleArray parent;

        private AsList(ImmutableDoubleArray parent)
        {
            this.parent = parent;
        }

    }

    public static final class Builder
    {

        public Builder add(double value)
        {
            ensureRoomFor(1);
            array[count] = value;
            count++;
            return this;
        }

        public Builder addAll(double values[])
        {
            ensureRoomFor(values.length);
            System.arraycopy(values, 0, array, count, values.length);
            count += values.length;
            return this;
        }

        public Builder addAll(Iterable values)
        {
            if(values instanceof Collection)
                return addAll((Collection)values);
            Double value;
            for(Iterator iterator = values.iterator(); iterator.hasNext(); add(value.doubleValue()))
                value = (Double)iterator.next();

            return this;
        }

        public Builder addAll(Collection values)
        {
            ensureRoomFor(values.size());
            for(Iterator iterator = values.iterator(); iterator.hasNext();)
            {
                Double value = (Double)iterator.next();
                array[count++] = value.doubleValue();
            }

            return this;
        }

        public Builder addAll(ImmutableDoubleArray values)
        {
            ensureRoomFor(values.length());
            System.arraycopy(values.array, values.start, array, count, values.length());
            count += values.length();
            return this;
        }

        private void ensureRoomFor(int numberToAdd)
        {
            int newCount = count + numberToAdd;
            if(newCount > array.length)
            {
                double newArray[] = new double[expandedCapacity(array.length, newCount)];
                System.arraycopy(array, 0, newArray, 0, count);
                array = newArray;
            }
        }

        private static int expandedCapacity(int oldCapacity, int minCapacity)
        {
            if(minCapacity < 0)
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            int newCapacity = oldCapacity + (oldCapacity >> 1) + 1;
            if(newCapacity < minCapacity)
                newCapacity = Integer.highestOneBit(minCapacity - 1) << 1;
            if(newCapacity < 0)
                newCapacity = 0x7fffffff;
            return newCapacity;
        }

        public ImmutableDoubleArray build()
        {
            return count != 0 ? new ImmutableDoubleArray(array, 0, count) : ImmutableDoubleArray.EMPTY;
        }

        private double array[];
        private int count;

        Builder(int initialCapacity)
        {
            count = 0;
            array = new double[initialCapacity];
        }
    }


    public static ImmutableDoubleArray of()
    {
        return EMPTY;
    }

    public static ImmutableDoubleArray of(double e0)
    {
        return new ImmutableDoubleArray(new double[] {
            e0
        });
    }

    public static ImmutableDoubleArray of(double e0, double e1)
    {
        return new ImmutableDoubleArray(new double[] {
            e0, e1
        });
    }

    public static ImmutableDoubleArray of(double e0, double e1, double e2)
    {
        return new ImmutableDoubleArray(new double[] {
            e0, e1, e2
        });
    }

    public static ImmutableDoubleArray of(double e0, double e1, double e2, double e3)
    {
        return new ImmutableDoubleArray(new double[] {
            e0, e1, e2, e3
        });
    }

    public static ImmutableDoubleArray of(double e0, double e1, double e2, double e3, 
            double e4)
    {
        return new ImmutableDoubleArray(new double[] {
            e0, e1, e2, e3, e4
        });
    }

    public static ImmutableDoubleArray of(double e0, double e1, double e2, double e3, 
            double e4, double e5)
    {
        return new ImmutableDoubleArray(new double[] {
            e0, e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableDoubleArray of(double first, double rest[])
    {
        Preconditions.checkArgument(rest.length <= 0x7ffffffe, "the total number of elements must fit in an int");
        double array[] = new double[rest.length + 1];
        array[0] = first;
        System.arraycopy(rest, 0, array, 1, rest.length);
        return new ImmutableDoubleArray(array);
    }

    public static ImmutableDoubleArray copyOf(double values[])
    {
        return values.length != 0 ? new ImmutableDoubleArray(Arrays.copyOf(values, values.length)) : EMPTY;
    }

    public static ImmutableDoubleArray copyOf(Collection values)
    {
        return values.isEmpty() ? EMPTY : new ImmutableDoubleArray(Doubles.toArray(values));
    }

    public static ImmutableDoubleArray copyOf(Iterable values)
    {
        if(values instanceof Collection)
            return copyOf((Collection)values);
        else
            return builder().addAll(values).build();
    }

    public static Builder builder(int initialCapacity)
    {
        Preconditions.checkArgument(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new Builder(initialCapacity);
    }

    public static Builder builder()
    {
        return new Builder(10);
    }

    private ImmutableDoubleArray(double array[])
    {
        this(array, 0, array.length);
    }

    private ImmutableDoubleArray(double array[], int start, int end)
    {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public int length()
    {
        return end - start;
    }

    public boolean isEmpty()
    {
        return end == start;
    }

    public double get(int index)
    {
        Preconditions.checkElementIndex(index, length());
        return array[start + index];
    }

    public int indexOf(double target)
    {
        for(int i = start; i < end; i++)
            if(areEqual(array[i], target))
                return i - start;

        return -1;
    }

    public int lastIndexOf(double target)
    {
        for(int i = end - 1; i >= start; i--)
            if(areEqual(array[i], target))
                return i - start;

        return -1;
    }

    public boolean contains(double target)
    {
        return indexOf(target) >= 0;
    }

    public double[] toArray()
    {
        return Arrays.copyOfRange(array, start, end);
    }

    public ImmutableDoubleArray subArray(int startIndex, int endIndex)
    {
        Preconditions.checkPositionIndexes(startIndex, endIndex, length());
        return startIndex != endIndex ? new ImmutableDoubleArray(array, start + startIndex, start + endIndex) : EMPTY;
    }

    public List asList()
    {
        return new AsList(this);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof ImmutableDoubleArray))
            return false;
        ImmutableDoubleArray that = (ImmutableDoubleArray)object;
        if(length() != that.length())
            return false;
        for(int i = 0; i < length(); i++)
            if(!areEqual(get(i), that.get(i)))
                return false;

        return true;
    }

    private static boolean areEqual(double a, double b)
    {
        return Double.doubleToLongBits(a) == Double.doubleToLongBits(b);
    }

    public int hashCode()
    {
        int hash = 1;
        for(int i = start; i < end; i++)
        {
            hash *= 31;
            hash += Doubles.hashCode(array[i]);
        }

        return hash;
    }

    public String toString()
    {
        if(isEmpty())
            return "[]";
        StringBuilder builder = new StringBuilder(length() * 5);
        builder.append('[').append(array[start]);
        for(int i = start + 1; i < end; i++)
            builder.append(", ").append(array[i]);

        builder.append(']');
        return builder.toString();
    }

    public ImmutableDoubleArray trimmed()
    {
        return isPartialView() ? new ImmutableDoubleArray(toArray()) : this;
    }

    private boolean isPartialView()
    {
        return start > 0 || end < array.length;
    }

    Object writeReplace()
    {
        return trimmed();
    }

    Object readResolve()
    {
        return isEmpty() ? EMPTY : this;
    }


    private static final ImmutableDoubleArray EMPTY = new ImmutableDoubleArray(new double[0]);
    private final double array[];
    private final transient int start;
    private final int end;





}
