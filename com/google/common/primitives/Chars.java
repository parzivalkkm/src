// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Chars.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

public final class Chars
{
    private static class CharArrayAsList extends AbstractList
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

        public Character get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Character.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Character) && Chars.indexOf(array, ((Character)target).charValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Character)
            {
                int i = Chars.indexOf(array, ((Character)target).charValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Character)
            {
                int i = Chars.lastIndexOf(array, ((Character)target).charValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Character set(int index, Character element)
        {
            Preconditions.checkElementIndex(index, size());
            char oldValue = array[start + index];
            array[start + index] = ((Character)Preconditions.checkNotNull(element)).charValue();
            return Character.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new CharArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof CharArrayAsList)
            {
                CharArrayAsList that = (CharArrayAsList)object;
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
                result = 31 * result + Chars.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 3);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        char[] toCharArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Character)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final char array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        CharArrayAsList(char array[])
        {
            this(array, 0, array.length);
        }

        CharArrayAsList(char array[], int start, int end)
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
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Chars$LexicographicalComparator, name);
        }

        public int compare(char left[], char right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Chars.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Chars.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((char[])obj, (char[])obj1);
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


    private Chars()
    {
    }

    public static int hashCode(char value)
    {
        return value;
    }

    public static char checkedCast(long value)
    {
        char result = (char)(int)value;
        Preconditions.checkArgument((long)result == value, "Out of range: %s", value);
        return result;
    }

    public static char saturatedCast(long value)
    {
        if(value > 65535L)
            return '\uFFFF';
        if(value < 0L)
            return '\0';
        else
            return (char)(int)value;
    }

    public static int compare(char a, char b)
    {
        return a - b;
    }

    public static boolean contains(char array[], char target)
    {
        char ac[] = array;
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char value = ac[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(char array[], char target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(char array[], char target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(char array[], char target[])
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

    public static int lastIndexOf(char array[], char target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(char array[], char target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient char min(char array[])
    {
        Preconditions.checkArgument(array.length > 0);
        char min = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] < min)
                min = array[i];

        return min;
    }

    public static transient char max(char array[])
    {
        Preconditions.checkArgument(array.length > 0);
        char max = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] > max)
                max = array[i];

        return max;
    }

    public static char constrainToRange(char value, char min, char max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return value >= min ? value >= max ? max : value : min;
    }

    public static transient char[] concat(char arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            char array[] = obj[i];
            length += array.length;
        }

        char result[] = new char[length];
        pos = 0;
        char ac[][] = arrays;
        int j = ac.length;
        for(int k = 0; k < j; k++)
        {
            char array[] = ac[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static byte[] toByteArray(char value)
    {
        return (new byte[] {
            (byte)(value >> 8), (byte)value
        });
    }

    public static char fromByteArray(byte bytes[])
    {
        Preconditions.checkArgument(bytes.length >= 2, "array too small: %s < %s", bytes.length, 2);
        return fromBytes(bytes[0], bytes[1]);
    }

    public static char fromBytes(byte b1, byte b2)
    {
        return (char)(b1 << 8 | b2 & 0xff);
    }

    public static char[] ensureCapacity(char array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, char array[])
    {
        Preconditions.checkNotNull(separator);
        int len = array.length;
        if(len == 0)
            return "";
        StringBuilder builder = new StringBuilder(len + separator.length() * (len - 1));
        builder.append(array[0]);
        for(int i = 1; i < len; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static char[] toArray(Collection collection)
    {
        if(collection instanceof CharArrayAsList)
            return ((CharArrayAsList)collection).toCharArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        char array[] = new char[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Character)Preconditions.checkNotNull(boxedArray[i])).charValue();

        return array;
    }

    public static void sortDescending(char array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(char array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(char array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(char array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            char tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static transient List asList(char backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new CharArrayAsList(backingArray);
    }

    public static final int BYTES = 2;


}
