// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Booleans.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

public final class Booleans
{
    private static class BooleanArrayAsList extends AbstractList
        implements RandomAccess, Serializable
    {

        public int size()
        {
            return end - start;
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Boolean get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Boolean.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Boolean) && Booleans.indexOf(array, ((Boolean)target).booleanValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Boolean)
            {
                int i = Booleans.indexOf(array, ((Boolean)target).booleanValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Boolean)
            {
                int i = Booleans.lastIndexOf(array, ((Boolean)target).booleanValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Boolean set(int index, Boolean element)
        {
            Preconditions.checkElementIndex(index, size());
            boolean oldValue = array[start + index];
            array[start + index] = ((Boolean)Preconditions.checkNotNull(element)).booleanValue();
            return Boolean.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new BooleanArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof BooleanArrayAsList)
            {
                BooleanArrayAsList that = (BooleanArrayAsList)object;
                int size = size();
                if(that.size() != size)
                    return false;
                for(int i = 0; i < size; i++)
                    if(array[start + i] != that.array[that.start + i])
                        return false;

                return true;
            } else
            {
                return super.equals(object);
            }
        }

        public int hashCode()
        {
            int result = 1;
            for(int i = start; i < end; i++)
                result = 31 * result + Booleans.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 7);
            builder.append(array[start] ? "[true" : "[false");
            for(int i = start + 1; i < end; i++)
                builder.append(array[i] ? ", true" : ", false");

            return builder.append(']').toString();
        }

        boolean[] toBooleanArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Boolean)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final boolean array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        BooleanArrayAsList(boolean array[])
        {
            this(array, 0, array.length);
        }

        BooleanArrayAsList(boolean array[], int start, int end)
        {
            this.array = array;
            this.start = start;
            this.end = end;
        }
    }

    private static final class LexicographicalComparator extends Enum
        implements Comparator
    {

        public static LexicographicalComparator[] values()
        {
            return (LexicographicalComparator[])$VALUES.clone();
        }

        public static LexicographicalComparator valueOf(String name)
        {
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Booleans$LexicographicalComparator, name);
        }

        public int compare(boolean left[], boolean right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Booleans.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Booleans.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((boolean[])obj, (boolean[])obj1);
        }

        public static final LexicographicalComparator INSTANCE;
        private static final LexicographicalComparator $VALUES[];

        static 
        {
            INSTANCE = new LexicographicalComparator("INSTANCE", 0);
            $VALUES = (new LexicographicalComparator[] {
                INSTANCE
            });
        }

        private LexicographicalComparator(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class BooleanComparator extends Enum
        implements Comparator
    {

        public static BooleanComparator[] values()
        {
            return (BooleanComparator[])$VALUES.clone();
        }

        public static BooleanComparator valueOf(String name)
        {
            return (BooleanComparator)Enum.valueOf(com/google/common/primitives/Booleans$BooleanComparator, name);
        }

        public int compare(Boolean a, Boolean b)
        {
            int aVal = a.booleanValue() ? trueValue : 0;
            int bVal = b.booleanValue() ? trueValue : 0;
            return bVal - aVal;
        }

        public String toString()
        {
            return toString;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Boolean)obj, (Boolean)obj1);
        }

        public static final BooleanComparator TRUE_FIRST;
        public static final BooleanComparator FALSE_FIRST;
        private final int trueValue;
        private final String toString;
        private static final BooleanComparator $VALUES[];

        static 
        {
            TRUE_FIRST = new BooleanComparator("TRUE_FIRST", 0, 1, "Booleans.trueFirst()");
            FALSE_FIRST = new BooleanComparator("FALSE_FIRST", 1, -1, "Booleans.falseFirst()");
            $VALUES = (new BooleanComparator[] {
                TRUE_FIRST, FALSE_FIRST
            });
        }

        private BooleanComparator(String s, int i, int trueValue, String toString)
        {
            super(s, i);
            this.trueValue = trueValue;
            this.toString = toString;
        }
    }


    private Booleans()
    {
    }

    public static Comparator trueFirst()
    {
        return BooleanComparator.TRUE_FIRST;
    }

    public static Comparator falseFirst()
    {
        return BooleanComparator.FALSE_FIRST;
    }

    public static int hashCode(boolean value)
    {
        return value ? 1231 : '\u04D5';
    }

    public static int compare(boolean a, boolean b)
    {
        return a != b ? a ? 1 : -1 : 0;
    }

    public static boolean contains(boolean array[], boolean target)
    {
        boolean aflag[] = array;
        int i = aflag.length;
        for(int j = 0; j < i; j++)
        {
            boolean value = aflag[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(boolean array[], boolean target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(boolean array[], boolean target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(boolean array[], boolean target[])
    {
        Preconditions.checkNotNull(array, "array");
        Preconditions.checkNotNull(target, "target");
        if(target.length == 0)
            return 0;
        int i = 0;
label0:
        do
        {
label1:
            {
                if(i >= (array.length - target.length) + 1)
                    break label0;
                for(int j = 0; j < target.length; j++)
                    if(array[i + j] != target[j])
                        break label1;

                return i;
            }
            i++;
        } while(true);
        return -1;
    }

    public static int lastIndexOf(boolean array[], boolean target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(boolean array[], boolean target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient boolean[] concat(boolean arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            boolean array[] = obj[i];
            length += array.length;
        }

        boolean result[] = new boolean[length];
        pos = 0;
        boolean aflag[][] = arrays;
        int j = aflag.length;
        for(int k = 0; k < j; k++)
        {
            boolean array[] = aflag[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static boolean[] ensureCapacity(boolean array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, boolean array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 7);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static boolean[] toArray(Collection collection)
    {
        if(collection instanceof BooleanArrayAsList)
            return ((BooleanArrayAsList)collection).toBooleanArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        boolean array[] = new boolean[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Boolean)Preconditions.checkNotNull(boxedArray[i])).booleanValue();

        return array;
    }

    public static transient List asList(boolean backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new BooleanArrayAsList(backingArray);
    }

    public static transient int countTrue(boolean values[])
    {
        int count = 0;
        boolean aflag[] = values;
        int i = aflag.length;
        for(int j = 0; j < i; j++)
        {
            boolean value = aflag[j];
            if(value)
                count++;
        }

        return count;
    }

    public static void reverse(boolean array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(boolean array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            boolean tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }


}
