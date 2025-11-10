// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableIntArray.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.primitives:
//            Ints

public final class ImmutableIntArray
    implements Serializable
{
    static class AsList extends AbstractList
        implements RandomAccess, Serializable
    {

        public int size()
        {
            return parent.length();
        }

        public Integer get(int index)
        {
            return Integer.valueOf(parent.get(index));
        }

        public boolean contains(Object target)
        {
            return indexOf(target) >= 0;
        }

        public int indexOf(Object target)
        {
            return (target instanceof Integer) ? parent.indexOf(((Integer)target).intValue()) : -1;
        }

        public int lastIndexOf(Object target)
        {
            return (target instanceof Integer) ? parent.lastIndexOf(((Integer)target).intValue()) : -1;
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
                if(!(element instanceof Integer) || parent.array[i++] != ((Integer)element).intValue())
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

        private final ImmutableIntArray parent;

        private AsList(ImmutableIntArray parent)
        {
            this.parent = parent;
        }

    }

    public static final class Builder
    {

        public Builder add(int value)
        {
            ensureRoomFor(1);
            array[count] = value;
            count++;
            return this;
        }

        public Builder addAll(int values[])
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
            Integer value;
            for(Iterator iterator = values.iterator(); iterator.hasNext(); add(value.intValue()))
                value = (Integer)iterator.next();

            return this;
        }

        public Builder addAll(Collection values)
        {
            ensureRoomFor(values.size());
            for(Iterator iterator = values.iterator(); iterator.hasNext();)
            {
                Integer value = (Integer)iterator.next();
                array[count++] = value.intValue();
            }

            return this;
        }

        public Builder addAll(ImmutableIntArray values)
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
                int newArray[] = new int[expandedCapacity(array.length, newCount)];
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

        public ImmutableIntArray build()
        {
            return count != 0 ? new ImmutableIntArray(array, 0, count) : ImmutableIntArray.EMPTY;
        }

        private int array[];
        private int count;

        Builder(int initialCapacity)
        {
            count = 0;
            array = new int[initialCapacity];
        }
    }


    public static ImmutableIntArray of()
    {
        return EMPTY;
    }

    public static ImmutableIntArray of(int e0)
    {
        return new ImmutableIntArray(new int[] {
            e0
        });
    }

    public static ImmutableIntArray of(int e0, int e1)
    {
        return new ImmutableIntArray(new int[] {
            e0, e1
        });
    }

    public static ImmutableIntArray of(int e0, int e1, int e2)
    {
        return new ImmutableIntArray(new int[] {
            e0, e1, e2
        });
    }

    public static ImmutableIntArray of(int e0, int e1, int e2, int e3)
    {
        return new ImmutableIntArray(new int[] {
            e0, e1, e2, e3
        });
    }

    public static ImmutableIntArray of(int e0, int e1, int e2, int e3, int e4)
    {
        return new ImmutableIntArray(new int[] {
            e0, e1, e2, e3, e4
        });
    }

    public static ImmutableIntArray of(int e0, int e1, int e2, int e3, int e4, int e5)
    {
        return new ImmutableIntArray(new int[] {
            e0, e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableIntArray of(int first, int rest[])
    {
        Preconditions.checkArgument(rest.length <= 0x7ffffffe, "the total number of elements must fit in an int");
        int array[] = new int[rest.length + 1];
        array[0] = first;
        System.arraycopy(rest, 0, array, 1, rest.length);
        return new ImmutableIntArray(array);
    }

    public static ImmutableIntArray copyOf(int values[])
    {
        return values.length != 0 ? new ImmutableIntArray(Arrays.copyOf(values, values.length)) : EMPTY;
    }

    public static ImmutableIntArray copyOf(Collection values)
    {
        return values.isEmpty() ? EMPTY : new ImmutableIntArray(Ints.toArray(values));
    }

    public static ImmutableIntArray copyOf(Iterable values)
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

    private ImmutableIntArray(int array[])
    {
        this(array, 0, array.length);
    }

    private ImmutableIntArray(int array[], int start, int end)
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

    public int get(int index)
    {
        Preconditions.checkElementIndex(index, length());
        return array[start + index];
    }

    public int indexOf(int target)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i - start;

        return -1;
    }

    public int lastIndexOf(int target)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i - start;

        return -1;
    }

    public boolean contains(int target)
    {
        return indexOf(target) >= 0;
    }

    public int[] toArray()
    {
        return Arrays.copyOfRange(array, start, end);
    }

    public ImmutableIntArray subArray(int startIndex, int endIndex)
    {
        Preconditions.checkPositionIndexes(startIndex, endIndex, length());
        return startIndex != endIndex ? new ImmutableIntArray(array, start + startIndex, start + endIndex) : EMPTY;
    }

    public List asList()
    {
        return new AsList(this);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof ImmutableIntArray))
            return false;
        ImmutableIntArray that = (ImmutableIntArray)object;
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
            hash += Ints.hashCode(array[i]);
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

    public ImmutableIntArray trimmed()
    {
        return isPartialView() ? new ImmutableIntArray(toArray()) : this;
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


    private static final ImmutableIntArray EMPTY = new ImmutableIntArray(new int[0]);
    private final int array[];
    private final transient int start;
    private final int end;




}
