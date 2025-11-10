// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Internal.java

package com.google.protobuf;

import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            MessageLite, ByteString, Utf8, CodedInputStream

public final class Internal
{
    public static interface FloatList
        extends ProtobufList
    {

        public abstract float getFloat(int i);

        public abstract void addFloat(float f);

        public abstract float setFloat(int i, float f);

        public abstract FloatList mutableCopyWithCapacity(int i);
    }

    public static interface DoubleList
        extends ProtobufList
    {

        public abstract double getDouble(int i);

        public abstract void addDouble(double d);

        public abstract double setDouble(int i, double d);

        public abstract DoubleList mutableCopyWithCapacity(int i);
    }

    public static interface LongList
        extends ProtobufList
    {

        public abstract long getLong(int i);

        public abstract void addLong(long l);

        public abstract long setLong(int i, long l);

        public abstract LongList mutableCopyWithCapacity(int i);
    }

    public static interface BooleanList
        extends ProtobufList
    {

        public abstract boolean getBoolean(int i);

        public abstract void addBoolean(boolean flag);

        public abstract boolean setBoolean(int i, boolean flag);

        public abstract BooleanList mutableCopyWithCapacity(int i);
    }

    public static interface IntList
        extends ProtobufList
    {

        public abstract int getInt(int i);

        public abstract void addInt(int i);

        public abstract int setInt(int i, int j);

        public abstract IntList mutableCopyWithCapacity(int i);
    }

    public static interface ProtobufList
        extends List, RandomAccess
    {

        public abstract void makeImmutable();

        public abstract boolean isModifiable();

        public abstract ProtobufList mutableCopyWithCapacity(int i);
    }

    public static class MapAdapter extends AbstractMap
    {
        private class EntryAdapter
            implements java.util.Map.Entry
        {

            public Object getKey()
            {
                return realEntry.getKey();
            }

            public Object getValue()
            {
                return valueConverter.doForward(realEntry.getValue());
            }

            public Object setValue(Object value)
            {
                Object oldValue = realEntry.setValue(valueConverter.doBackward(value));
                if(oldValue == null)
                    return null;
                else
                    return valueConverter.doForward(oldValue);
            }

            public boolean equals(Object o)
            {
                if(o == this)
                    return true;
                if(!(o instanceof java.util.Map.Entry))
                {
                    return false;
                } else
                {
                    java.util.Map.Entry other = (java.util.Map.Entry)o;
                    return getKey().equals(other.getKey()) && getValue().equals(getValue());
                }
            }

            public int hashCode()
            {
                return realEntry.hashCode();
            }

            private final java.util.Map.Entry realEntry;
            final MapAdapter this$0;

            public EntryAdapter(java.util.Map.Entry realEntry)
            {
                this$0 = MapAdapter.this;
                super();
                this.realEntry = realEntry;
            }
        }

        private class IteratorAdapter
            implements Iterator
        {

            public boolean hasNext()
            {
                return realIterator.hasNext();
            }

            public java.util.Map.Entry next()
            {
                return new EntryAdapter((java.util.Map.Entry)realIterator.next());
            }

            public void remove()
            {
                realIterator.remove();
            }

            public volatile Object next()
            {
                return next();
            }

            private final Iterator realIterator;
            final MapAdapter this$0;

            public IteratorAdapter(Iterator realIterator)
            {
                this$0 = MapAdapter.this;
                super();
                this.realIterator = realIterator;
            }
        }

        private class SetAdapter extends AbstractSet
        {

            public Iterator iterator()
            {
                return new IteratorAdapter(realSet.iterator());
            }

            public int size()
            {
                return realSet.size();
            }

            private final Set realSet;
            final MapAdapter this$0;

            public SetAdapter(Set realSet)
            {
                this$0 = MapAdapter.this;
                super();
                this.realSet = realSet;
            }
        }

        public static interface Converter
        {

            public abstract Object doForward(Object obj);

            public abstract Object doBackward(Object obj);
        }


        public static Converter newEnumConverter(EnumLiteMap enumMap, EnumLite unrecognizedValue)
        {
            return new Converter(enumMap, unrecognizedValue) {

                public EnumLite doForward(Integer value)
                {
                    EnumLite result = enumMap.findValueByNumber(value.intValue());
                    return result != null ? result : unrecognizedValue;
                }

                public Integer doBackward(EnumLite value)
                {
                    return Integer.valueOf(value.getNumber());
                }

                public volatile Object doBackward(Object obj)
                {
                    return doBackward((EnumLite)obj);
                }

                public volatile Object doForward(Object obj)
                {
                    return doForward((Integer)obj);
                }

                final EnumLiteMap val$enumMap;
                final EnumLite val$unrecognizedValue;

                
                {
                    enumMap = enumlitemap;
                    unrecognizedValue = enumlite;
                    super();
                }
            }
;
        }

        public Object get(Object key)
        {
            Object result = realMap.get(key);
            if(result == null)
                return null;
            else
                return valueConverter.doForward(result);
        }

        public Object put(Object key, Object value)
        {
            Object oldValue = realMap.put(key, valueConverter.doBackward(value));
            if(oldValue == null)
                return null;
            else
                return valueConverter.doForward(oldValue);
        }

        public Set entrySet()
        {
            return new SetAdapter(realMap.entrySet());
        }

        private final Map realMap;
        private final Converter valueConverter;


        public MapAdapter(Map realMap, Converter valueConverter)
        {
            this.realMap = realMap;
            this.valueConverter = valueConverter;
        }
    }

    public static class ListAdapter extends AbstractList
    {
        public static interface Converter
        {

            public abstract Object convert(Object obj);
        }


        public Object get(int index)
        {
            return converter.convert(fromList.get(index));
        }

        public int size()
        {
            return fromList.size();
        }

        private final List fromList;
        private final Converter converter;

        public ListAdapter(List fromList, Converter converter)
        {
            this.fromList = fromList;
            this.converter = converter;
        }
    }

    public static interface EnumVerifier
    {

        public abstract boolean isInRange(int i);
    }

    public static interface EnumLiteMap
    {

        public abstract EnumLite findValueByNumber(int i);
    }

    public static interface EnumLite
    {

        public abstract int getNumber();
    }


    private Internal()
    {
    }

    static Object checkNotNull(Object obj)
    {
        if(obj == null)
            throw new NullPointerException();
        else
            return obj;
    }

    static Object checkNotNull(Object obj, String message)
    {
        if(obj == null)
            throw new NullPointerException(message);
        else
            return obj;
    }

    public static String stringDefaultValue(String bytes)
    {
        return new String(bytes.getBytes(ISO_8859_1), UTF_8);
    }

    public static ByteString bytesDefaultValue(String bytes)
    {
        return ByteString.copyFrom(bytes.getBytes(ISO_8859_1));
    }

    public static byte[] byteArrayDefaultValue(String bytes)
    {
        return bytes.getBytes(ISO_8859_1);
    }

    public static ByteBuffer byteBufferDefaultValue(String bytes)
    {
        return ByteBuffer.wrap(byteArrayDefaultValue(bytes));
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer source)
    {
        ByteBuffer temp = source.duplicate();
        temp.clear();
        ByteBuffer result = ByteBuffer.allocate(temp.capacity());
        result.put(temp);
        result.clear();
        return result;
    }

    public static boolean isValidUtf8(ByteString byteString)
    {
        return byteString.isValidUtf8();
    }

    public static boolean isValidUtf8(byte byteArray[])
    {
        return Utf8.isValidUtf8(byteArray);
    }

    public static byte[] toByteArray(String value)
    {
        return value.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte bytes[])
    {
        return new String(bytes, UTF_8);
    }

    public static int hashLong(long n)
    {
        return (int)(n ^ n >>> 32);
    }

    public static int hashBoolean(boolean b)
    {
        return b ? 1231 : '\u04D5';
    }

    public static int hashEnum(EnumLite e)
    {
        return e.getNumber();
    }

    public static int hashEnumList(List list)
    {
        int hash = 1;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            EnumLite e = (EnumLite)iterator.next();
            hash = 31 * hash + hashEnum(e);
        }

        return hash;
    }

    public static boolean equals(List a, List b)
    {
        if(a.size() != b.size())
            return false;
        for(int i = 0; i < a.size(); i++)
            if(!Arrays.equals((byte[])a.get(i), (byte[])b.get(i)))
                return false;

        return true;
    }

    public static int hashCode(List list)
    {
        int hash = 1;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            byte bytes[] = (byte[])iterator.next();
            hash = 31 * hash + hashCode(bytes);
        }

        return hash;
    }

    public static int hashCode(byte bytes[])
    {
        return hashCode(bytes, 0, bytes.length);
    }

    static int hashCode(byte bytes[], int offset, int length)
    {
        int h = partialHash(length, bytes, offset, length);
        return h != 0 ? h : 1;
    }

    static int partialHash(int h, byte bytes[], int offset, int length)
    {
        for(int i = offset; i < offset + length; i++)
            h = h * 31 + bytes[i];

        return h;
    }

    public static boolean equalsByteBuffer(ByteBuffer a, ByteBuffer b)
    {
        if(a.capacity() != b.capacity())
            return false;
        else
            return a.duplicate().clear().equals(b.duplicate().clear());
    }

    public static boolean equalsByteBuffer(List a, List b)
    {
        if(a.size() != b.size())
            return false;
        for(int i = 0; i < a.size(); i++)
            if(!equalsByteBuffer((ByteBuffer)a.get(i), (ByteBuffer)b.get(i)))
                return false;

        return true;
    }

    public static int hashCodeByteBuffer(List list)
    {
        int hash = 1;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            ByteBuffer bytes = (ByteBuffer)iterator.next();
            hash = 31 * hash + hashCodeByteBuffer(bytes);
        }

        return hash;
    }

    public static int hashCodeByteBuffer(ByteBuffer bytes)
    {
        if(bytes.hasArray())
        {
            int h = partialHash(bytes.capacity(), bytes.array(), bytes.arrayOffset(), bytes.capacity());
            return h != 0 ? h : 1;
        }
        int bufferSize = bytes.capacity() <= 4096 ? bytes.capacity() : 4096;
        byte buffer[] = new byte[bufferSize];
        ByteBuffer duplicated = bytes.duplicate();
        duplicated.clear();
        int h;
        int length;
        for(h = bytes.capacity(); duplicated.remaining() > 0; h = partialHash(h, buffer, 0, length))
        {
            length = duplicated.remaining() > bufferSize ? bufferSize : duplicated.remaining();
            duplicated.get(buffer, 0, length);
        }

        return h != 0 ? h : 1;
    }

    public static MessageLite getDefaultInstance(Class clazz)
    {
        try
        {
            Method method = clazz.getMethod("getDefaultInstance", new Class[0]);
            return (MessageLite)method.invoke(method, new Object[0]);
        }
        catch(Exception e)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to get default instance for ").append(clazz).toString(), e);
        }
    }

    static Object mergeMessage(Object destination, Object source)
    {
        return ((MessageLite)destination).toBuilder().mergeFrom((MessageLite)source).buildPartial();
    }

    static final Charset US_ASCII = Charset.forName("US-ASCII");
    static final Charset UTF_8 = Charset.forName("UTF-8");
    static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte EMPTY_BYTE_ARRAY[];
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final CodedInputStream EMPTY_CODED_INPUT_STREAM;

    static 
    {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(EMPTY_BYTE_ARRAY);
        EMPTY_CODED_INPUT_STREAM = CodedInputStream.newInstance(EMPTY_BYTE_ARRAY);
    }
}
