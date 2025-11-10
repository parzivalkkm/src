// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Floats.java

package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package com.google.common.primitives:
//            Doubles

public final class Floats
{
    private static class FloatArrayAsList extends AbstractList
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

        public Float get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Float.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Float) && Floats.indexOf(array, ((Float)target).floatValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Float)
            {
                int i = Floats.indexOf(array, ((Float)target).floatValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Float)
            {
                int i = Floats.lastIndexOf(array, ((Float)target).floatValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Float set(int index, Float element)
        {
            Preconditions.checkElementIndex(index, size());
            float oldValue = array[start + index];
            array[start + index] = ((Float)Preconditions.checkNotNull(element)).floatValue();
            return Float.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new FloatArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof FloatArrayAsList)
            {
                FloatArrayAsList that = (FloatArrayAsList)object;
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
                result = 31 * result + Floats.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 12);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        float[] toFloatArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Float)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final float array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        FloatArrayAsList(float array[])
        {
            this(array, 0, array.length);
        }

        FloatArrayAsList(float array[], int start, int end)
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
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Floats$LexicographicalComparator, name);
        }

        public int compare(float left[], float right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Float.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Floats.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((float[])obj, (float[])obj1);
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

    private static final class FloatConverter extends Converter
        implements Serializable
    {

        protected Float doForward(String value)
        {
            return Float.valueOf(value);
        }

        protected String doBackward(Float value)
        {
            return value.toString();
        }

        public String toString()
        {
            return "Floats.stringConverter()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Float)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        static final FloatConverter INSTANCE = new FloatConverter();
        private static final long serialVersionUID = 1L;


        private FloatConverter()
        {
        }
    }


    private Floats()
    {
    }

    public static int hashCode(float value)
    {
        return Float.valueOf(value).hashCode();
    }

    public static int compare(float a, float b)
    {
        return Float.compare(a, b);
    }

    public static boolean isFinite(float value)
    {
        return (-1.0F / 0.0F) < value && value < (1.0F / 0.0F);
    }

    public static boolean contains(float array[], float target)
    {
        float af[] = array;
        int i = af.length;
        for(int j = 0; j < i; j++)
        {
            float value = af[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(float array[], float target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(float array[], float target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(float array[], float target[])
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

    public static int lastIndexOf(float array[], float target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(float array[], float target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient float min(float array[])
    {
        Preconditions.checkArgument(array.length > 0);
        float min = array[0];
        for(int i = 1; i < array.length; i++)
            min = Math.min(min, array[i]);

        return min;
    }

    public static transient float max(float array[])
    {
        Preconditions.checkArgument(array.length > 0);
        float max = array[0];
        for(int i = 1; i < array.length; i++)
            max = Math.max(max, array[i]);

        return max;
    }

    public static float constrainToRange(float value, float min, float max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", Float.valueOf(min), Float.valueOf(max));
        return Math.min(Math.max(value, min), max);
    }

    public static transient float[] concat(float arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            float array[] = obj[i];
            length += array.length;
        }

        float result[] = new float[length];
        pos = 0;
        float af[][] = arrays;
        int j = af.length;
        for(int k = 0; k < j; k++)
        {
            float array[] = af[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static Converter stringConverter()
    {
        return FloatConverter.INSTANCE;
    }

    public static float[] ensureCapacity(float array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, float array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 12);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sortDescending(float array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(float array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(float array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(float array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            float tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static float[] toArray(Collection collection)
    {
        if(collection instanceof FloatArrayAsList)
            return ((FloatArrayAsList)collection).toFloatArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        float array[] = new float[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).floatValue();

        return array;
    }

    public static transient List asList(float backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new FloatArrayAsList(backingArray);
    }

    public static Float tryParse(String string)
    {
        if(Doubles.FLOATING_POINT_PATTERN.matcher(string).matches())
            try
            {
                return Float.valueOf(Float.parseFloat(string));
            }
            catch(NumberFormatException numberformatexception) { }
        return null;
    }

    public static final int BYTES = 4;


}
