// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ints.java

package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.primitives:
//            Longs

public final class Ints
{
    private static class IntArrayAsList extends AbstractList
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

        public Integer get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Integer.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Integer) && Ints.indexOf(array, ((Integer)target).intValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Integer)
            {
                int i = Ints.indexOf(array, ((Integer)target).intValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Integer)
            {
                int i = Ints.lastIndexOf(array, ((Integer)target).intValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Integer set(int index, Integer element)
        {
            Preconditions.checkElementIndex(index, size());
            int oldValue = array[start + index];
            array[start + index] = ((Integer)Preconditions.checkNotNull(element)).intValue();
            return Integer.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new IntArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof IntArrayAsList)
            {
                IntArrayAsList that = (IntArrayAsList)object;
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
                result = 31 * result + Ints.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 5);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        int[] toIntArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Integer)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final int array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        IntArrayAsList(int array[])
        {
            this(array, 0, array.length);
        }

        IntArrayAsList(int array[], int start, int end)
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
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Ints$LexicographicalComparator, name);
        }

        public int compare(int left[], int right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Ints.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Ints.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((int[])obj, (int[])obj1);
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

    private static final class IntConverter extends Converter
        implements Serializable
    {

        protected Integer doForward(String value)
        {
            return Integer.decode(value);
        }

        protected String doBackward(Integer value)
        {
            return value.toString();
        }

        public String toString()
        {
            return "Ints.stringConverter()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Integer)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        static final IntConverter INSTANCE = new IntConverter();
        private static final long serialVersionUID = 1L;


        private IntConverter()
        {
        }
    }


    private Ints()
    {
    }

    public static int hashCode(int value)
    {
        return value;
    }

    public static int checkedCast(long value)
    {
        int result = (int)value;
        Preconditions.checkArgument((long)result == value, "Out of range: %s", value);
        return result;
    }

    public static int saturatedCast(long value)
    {
        if(value > 0x7fffffffL)
            return 0x7fffffff;
        if(value < 0xffffffff80000000L)
            return 0x80000000;
        else
            return (int)value;
    }

    public static int compare(int a, int b)
    {
        return a >= b ? ((int) (a <= b ? 0 : 1)) : -1;
    }

    public static boolean contains(int array[], int target)
    {
        int ai[] = array;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int value = ai[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(int array[], int target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(int array[], int target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(int array[], int target[])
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

    public static int lastIndexOf(int array[], int target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(int array[], int target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient int min(int array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int min = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] < min)
                min = array[i];

        return min;
    }

    public static transient int max(int array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int max = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] > max)
                max = array[i];

        return max;
    }

    public static int constrainToRange(int value, int min, int max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static transient int[] concat(int arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            int array[] = obj[i];
            length += array.length;
        }

        int result[] = new int[length];
        pos = 0;
        int ai[][] = arrays;
        int j = ai.length;
        for(int k = 0; k < j; k++)
        {
            int array[] = ai[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static byte[] toByteArray(int value)
    {
        return (new byte[] {
            (byte)(value >> 24), (byte)(value >> 16), (byte)(value >> 8), (byte)value
        });
    }

    public static int fromByteArray(byte bytes[])
    {
        Preconditions.checkArgument(bytes.length >= 4, "array too small: %s < %s", bytes.length, 4);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3]);
    }

    public static int fromBytes(byte b1, byte b2, byte b3, byte b4)
    {
        return b1 << 24 | (b2 & 0xff) << 16 | (b3 & 0xff) << 8 | b4 & 0xff;
    }

    public static Converter stringConverter()
    {
        return IntConverter.INSTANCE;
    }

    public static int[] ensureCapacity(int array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, int array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 5);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sortDescending(int array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(int array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(int array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(int array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            int tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static int[] toArray(Collection collection)
    {
        if(collection instanceof IntArrayAsList)
            return ((IntArrayAsList)collection).toIntArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        int array[] = new int[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).intValue();

        return array;
    }

    public static transient List asList(int backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new IntArrayAsList(backingArray);
    }

    public static Integer tryParse(String string)
    {
        return tryParse(string, 10);
    }

    public static Integer tryParse(String string, int radix)
    {
        Long result = Longs.tryParse(string, radix);
        if(result == null || result.longValue() != (long)result.intValue())
            return null;
        else
            return Integer.valueOf(result.intValue());
    }

    public static final int BYTES = 4;
    public static final int MAX_POWER_OF_TWO = 0x40000000;


}
