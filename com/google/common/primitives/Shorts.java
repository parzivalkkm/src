// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shorts.java

package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

public final class Shorts
{
    private static class ShortArrayAsList extends AbstractList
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

        public Short get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Short.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Short) && Shorts.indexOf(array, ((Short)target).shortValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Short)
            {
                int i = Shorts.indexOf(array, ((Short)target).shortValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Short)
            {
                int i = Shorts.lastIndexOf(array, ((Short)target).shortValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Short set(int index, Short element)
        {
            Preconditions.checkElementIndex(index, size());
            short oldValue = array[start + index];
            array[start + index] = ((Short)Preconditions.checkNotNull(element)).shortValue();
            return Short.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new ShortArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof ShortArrayAsList)
            {
                ShortArrayAsList that = (ShortArrayAsList)object;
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
                result = 31 * result + Shorts.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 6);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        short[] toShortArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Short)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final short array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        ShortArrayAsList(short array[])
        {
            this(array, 0, array.length);
        }

        ShortArrayAsList(short array[], int start, int end)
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
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Shorts$LexicographicalComparator, name);
        }

        public int compare(short left[], short right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Shorts.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Shorts.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((short[])obj, (short[])obj1);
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

    private static final class ShortConverter extends Converter
        implements Serializable
    {

        protected Short doForward(String value)
        {
            return Short.decode(value);
        }

        protected String doBackward(Short value)
        {
            return value.toString();
        }

        public String toString()
        {
            return "Shorts.stringConverter()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Short)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        static final ShortConverter INSTANCE = new ShortConverter();
        private static final long serialVersionUID = 1L;


        private ShortConverter()
        {
        }
    }


    private Shorts()
    {
    }

    public static int hashCode(short value)
    {
        return value;
    }

    public static short checkedCast(long value)
    {
        short result = (short)(int)value;
        Preconditions.checkArgument((long)result == value, "Out of range: %s", value);
        return result;
    }

    public static short saturatedCast(long value)
    {
        if(value > 32767L)
            return 32767;
        if(value < -32768L)
            return -32768;
        else
            return (short)(int)value;
    }

    public static int compare(short a, short b)
    {
        return a - b;
    }

    public static boolean contains(short array[], short target)
    {
        short aword0[] = array;
        int i = aword0.length;
        for(int j = 0; j < i; j++)
        {
            short value = aword0[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(short array[], short target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(short array[], short target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(short array[], short target[])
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

    public static int lastIndexOf(short array[], short target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(short array[], short target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient short min(short array[])
    {
        Preconditions.checkArgument(array.length > 0);
        short min = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] < min)
                min = array[i];

        return min;
    }

    public static transient short max(short array[])
    {
        Preconditions.checkArgument(array.length > 0);
        short max = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] > max)
                max = array[i];

        return max;
    }

    public static short constrainToRange(short value, short min, short max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return value >= min ? value >= max ? max : value : min;
    }

    public static transient short[] concat(short arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            short array[] = obj[i];
            length += array.length;
        }

        short result[] = new short[length];
        pos = 0;
        short aword0[][] = arrays;
        int j = aword0.length;
        for(int k = 0; k < j; k++)
        {
            short array[] = aword0[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static byte[] toByteArray(short value)
    {
        return (new byte[] {
            (byte)(value >> 8), (byte)value
        });
    }

    public static short fromByteArray(byte bytes[])
    {
        Preconditions.checkArgument(bytes.length >= 2, "array too small: %s < %s", bytes.length, 2);
        return fromBytes(bytes[0], bytes[1]);
    }

    public static short fromBytes(byte b1, byte b2)
    {
        return (short)(b1 << 8 | b2 & 0xff);
    }

    public static Converter stringConverter()
    {
        return ShortConverter.INSTANCE;
    }

    public static short[] ensureCapacity(short array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, short array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 6);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sortDescending(short array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(short array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(short array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(short array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            short tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static short[] toArray(Collection collection)
    {
        if(collection instanceof ShortArrayAsList)
            return ((ShortArrayAsList)collection).toShortArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        short array[] = new short[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).shortValue();

        return array;
    }

    public static transient List asList(short backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new ShortArrayAsList(backingArray);
    }

    public static final int BYTES = 2;
    public static final short MAX_POWER_OF_TWO = 16384;


}
