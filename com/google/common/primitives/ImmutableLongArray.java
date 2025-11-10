// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableLongArray.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.primitives:
//            Longs

public final class ImmutableLongArray
    implements Serializable
{
    static class AsList extends AbstractList
        implements RandomAccess, Serializable
    {

        public int size()
        {
            return parent.length();
        }

        public Long get(int index)
        {
            return Long.valueOf(parent.get(index));
        }

        public boolean contains(Object target)
        {
            return indexOf(target) >= 0;
        }

        public int indexOf(Object target)
        {
            return (target instanceof Long) ? parent.indexOf(((Long)target).longValue()) : -1;
        }

        public int lastIndexOf(Object target)
        {
            return (target instanceof Long) ? parent.lastIndexOf(((Long)target).longValue()) : -1;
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
                if(!(element instanceof Long) || parent.array[i++] != ((Long)element).longValue())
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

        private final ImmutableLongArray parent;

        private AsList(ImmutableLongArray parent)
        {
            this.parent = parent;
        }

    }

    public static final class Builder
    {

        public Builder add(long value)
        {
            ensureRoomFor(1);
            array[count] = value;
            count++;
            return this;
        }

        public Builder addAll(long values[])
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
            Long value;
            for(Iterator iterator = values.iterator(); iterator.hasNext(); add(value.longValue()))
                value = (Long)iterator.next();

            return this;
        }

        public Builder addAll(Collection values)
        {
            ensureRoomFor(values.size());
            for(Iterator iterator = values.iterator(); iterator.hasNext();)
            {
                Long value = (Long)iterator.next();
                array[count++] = value.longValue();
            }

            return this;
        }

        public Builder addAll(ImmutableLongArray values)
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
                long newArray[] = new long[expandedCapacity(array.length, newCount)];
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

        public ImmutableLongArray build()
        {
            return count != 0 ? new ImmutableLongArray(array, 0, count) : ImmutableLongArray.EMPTY;
        }

        private long array[];
        private int count;

        Builder(int initialCapacity)
        {
            count = 0;
            array = new long[initialCapacity];
        }
    }


    public static ImmutableLongArray of()
    {
        return EMPTY;
    }

    public static ImmutableLongArray of(long e0)
    {
        return new ImmutableLongArray(new long[] {
            e0
        });
    }

    public static ImmutableLongArray of(long e0, long e1)
    {
        return new ImmutableLongArray(new long[] {
            e0, e1
        });
    }

    public static ImmutableLongArray of(long e0, long e1, long e2)
    {
        return new ImmutableLongArray(new long[] {
            e0, e1, e2
        });
    }

    public static ImmutableLongArray of(long e0, long e1, long e2, long e3)
    {
        return new ImmutableLongArray(new long[] {
            e0, e1, e2, e3
        });
    }

    public static ImmutableLongArray of(long e0, long e1, long e2, long e3, 
            long e4)
    {
        return new ImmutableLongArray(new long[] {
            e0, e1, e2, e3, e4
        });
    }

    public static ImmutableLongArray of(long e0, long e1, long e2, long e3, 
            long e4, long e5)
    {
        return new ImmutableLongArray(new long[] {
            e0, e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableLongArray of(long first, long rest[])
    {
        Preconditions.checkArgument(rest.length <= 0x7ffffffe, "the total number of elements must fit in an int");
        long array[] = new long[rest.length + 1];
        array[0] = first;
        System.arraycopy(rest, 0, array, 1, rest.length);
        return new ImmutableLongArray(array);
    }

    public static ImmutableLongArray copyOf(long values[])
    {
        return values.length != 0 ? new ImmutableLongArray(Arrays.copyOf(values, values.length)) : EMPTY;
    }

    public static ImmutableLongArray copyOf(Collection values)
    {
        return values.isEmpty() ? EMPTY : new ImmutableLongArray(Longs.toArray(values));
    }

    public static ImmutableLongArray copyOf(Iterable values)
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

    private ImmutableLongArray(long array[])
    {
        this(array, 0, array.length);
    }

    private ImmutableLongArray(long array[], int start, int end)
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

    public long get(int index)
    {
        Preconditions.checkElementIndex(index, length());
        return array[start + index];
    }

    public int indexOf(long target)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i - start;

        return -1;
    }

    public int lastIndexOf(long target)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i - start;

        return -1;
    }

    public boolean contains(long target)
    {
        return indexOf(target) >= 0;
    }

    public long[] toArray()
    {
        return Arrays.copyOfRange(array, start, end);
    }

    public ImmutableLongArray subArray(int startIndex, int endIndex)
    {
        Preconditions.checkPositionIndexes(startIndex, endIndex, length());
        return startIndex != endIndex ? new ImmutableLongArray(array, start + startIndex, start + endIndex) : EMPTY;
    }

    public List asList()
    {
        return new AsList(this);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof ImmutableLongArray))
            return false;
        ImmutableLongArray that = (ImmutableLongArray)object;
        if(length() != that.length())
            return false;
        for(int i = 0; i < length(); i++)
            if(get(i) != that.get(i))
                return false;

        return true;
    }

    public int hashCode()
    {
        int hash = 1;
        for(int i = start; i < end; i++)
        {
            hash *= 31;
            hash += Longs.hashCode(array[i]);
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

    public ImmutableLongArray trimmed()
    {
        return isPartialView() ? new ImmutableLongArray(toArray()) : this;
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


    private static final ImmutableLongArray EMPTY = new ImmutableLongArray(new long[0]);
    private final long array[];
    private final transient int start;
    private final int end;




}
