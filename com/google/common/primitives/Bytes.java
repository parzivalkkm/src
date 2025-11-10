// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Bytes.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

public final class Bytes
{
    private static class ByteArrayAsList extends AbstractList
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

        public Byte get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Byte.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Byte) && Bytes.indexOf(array, ((Byte)target).byteValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Byte)
            {
                int i = Bytes.indexOf(array, ((Byte)target).byteValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Byte)
            {
                int i = Bytes.lastIndexOf(array, ((Byte)target).byteValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Byte set(int index, Byte element)
        {
            Preconditions.checkElementIndex(index, size());
            byte oldValue = array[start + index];
            array[start + index] = ((Byte)Preconditions.checkNotNull(element)).byteValue();
            return Byte.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new ByteArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof ByteArrayAsList)
            {
                ByteArrayAsList that = (ByteArrayAsList)object;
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
                result = 31 * result + Bytes.hashCode(array[i]);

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

        byte[] toByteArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Byte)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final byte array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        ByteArrayAsList(byte array[])
        {
            this(array, 0, array.length);
        }

        ByteArrayAsList(byte array[], int start, int end)
        {
            this.array = array;
            this.start = start;
            this.end = end;
        }
    }


    private Bytes()
    {
    }

    public static int hashCode(byte value)
    {
        return value;
    }

    public static boolean contains(byte array[], byte target)
    {
        byte abyte0[] = array;
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
        {
            byte value = abyte0[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(byte array[], byte target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(byte array[], byte target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(byte array[], byte target[])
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

    public static int lastIndexOf(byte array[], byte target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(byte array[], byte target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient byte[] concat(byte arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            byte array[] = obj[i];
            length += array.length;
        }

        byte result[] = new byte[length];
        pos = 0;
        byte abyte0[][] = arrays;
        int j = abyte0.length;
        for(int k = 0; k < j; k++)
        {
            byte array[] = abyte0[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static byte[] ensureCapacity(byte array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static byte[] toArray(Collection collection)
    {
        if(collection instanceof ByteArrayAsList)
            return ((ByteArrayAsList)collection).toByteArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        byte array[] = new byte[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).byteValue();

        return array;
    }

    public static transient List asList(byte backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new ByteArrayAsList(backingArray);
    }

    public static void reverse(byte array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(byte array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            byte tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }


}
