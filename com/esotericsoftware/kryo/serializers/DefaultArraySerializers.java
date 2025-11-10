// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultArraySerializers.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import java.lang.reflect.Array;
import java.lang.reflect.Modifier;

public class DefaultArraySerializers
{
    public static class ObjectArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, Object object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            }
            int n = object.length;
            output.writeVarInt(n + 1, true);
            Class elementClass = ((Object) (object)).getClass().getComponentType();
            if(elementsAreSameType || kryo.isFinal(elementClass))
            {
                Serializer elementSerializer = kryo.getSerializer(elementClass);
                if(elementsCanBeNull)
                {
                    for(int i = 0; i < n; i++)
                        kryo.writeObjectOrNull(output, object[i], elementSerializer);

                } else
                {
                    for(int i = 0; i < n; i++)
                        kryo.writeObject(output, object[i], elementSerializer);

                }
            } else
            {
                for(int i = 0; i < n; i++)
                    kryo.writeClassAndObject(output, object[i]);

            }
        }

        public Object[] read(Kryo kryo, Input input, Class type)
        {
            int n = input.readVarInt(true);
            if(n == 0)
                return null;
            n--;
            Object object[] = (Object[])Array.newInstance(type.getComponentType(), n);
            kryo.reference(((Object) (object)));
            Class elementClass = type.getComponentType();
            if(elementsAreSameType || kryo.isFinal(elementClass))
            {
                Serializer elementSerializer = kryo.getSerializer(elementClass);
                if(elementsCanBeNull)
                {
                    for(int i = 0; i < n; i++)
                        object[i] = kryo.readObjectOrNull(input, elementClass, elementSerializer);

                } else
                {
                    for(int i = 0; i < n; i++)
                        object[i] = kryo.readObject(input, elementClass, elementSerializer);

                }
            } else
            {
                for(int i = 0; i < n; i++)
                    object[i] = kryo.readClassAndObject(input);

            }
            return object;
        }

        public Object[] copy(Kryo kryo, Object original[])
        {
            int n = original.length;
            Object copy[] = (Object[])Array.newInstance(((Object) (original)).getClass().getComponentType(), n);
            kryo.reference(((Object) (copy)));
            for(int i = 0; i < n; i++)
                copy[i] = kryo.copy(original[i]);

            return copy;
        }

        public void setElementsCanBeNull(boolean elementsCanBeNull)
        {
            this.elementsCanBeNull = elementsCanBeNull;
        }

        public void setElementsAreSameType(boolean elementsAreSameType)
        {
            this.elementsAreSameType = elementsAreSameType;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return ((Object) (copy(kryo, (Object[])obj)));
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return ((Object) (read(kryo, input, class1)));
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Object[])obj);
        }

        private boolean elementsAreSameType;
        private boolean elementsCanBeNull;
        private final Class type;

        public ObjectArraySerializer(Kryo kryo, Class type)
        {
            elementsCanBeNull = true;
            setAcceptsNull(true);
            this.type = type;
            Class componentType = type.getComponentType();
            boolean isFinal = 0 != (componentType.getModifiers() & 0x10);
            if(isFinal)
                setElementsAreSameType(true);
        }
    }

    public static class StringArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, String object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            if(kryo.getReferences() && kryo.getReferenceResolver().useReferences(java/lang/String))
            {
                Serializer serializer = kryo.getSerializer(java/lang/String);
                int i = 0;
                for(int n = object.length; i < n; i++)
                    kryo.writeObjectOrNull(output, object[i], serializer);

            } else
            {
                int i = 0;
                for(int n = object.length; i < n; i++)
                    output.writeString(object[i]);

            }
        }

        public String[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            String array[] = new String[--length];
            if(kryo.getReferences() && kryo.getReferenceResolver().useReferences(java/lang/String))
            {
                Serializer serializer = kryo.getSerializer(java/lang/String);
                for(int i = 0; i < length; i++)
                    array[i] = (String)kryo.readObjectOrNull(input, java/lang/String, serializer);

            } else
            {
                for(int i = 0; i < length; i++)
                    array[i] = input.readString();

            }
            return array;
        }

        public String[] copy(Kryo kryo, String original[])
        {
            String copy[] = new String[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (String[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (String[])obj);
        }

        public StringArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class BooleanArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, boolean object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            int i = 0;
            for(int n = object.length; i < n; i++)
                output.writeBoolean(object[i]);

        }

        public boolean[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            boolean array[] = new boolean[--length];
            for(int i = 0; i < length; i++)
                array[i] = input.readBoolean();

            return array;
        }

        public boolean[] copy(Kryo kryo, boolean original[])
        {
            boolean copy[] = new boolean[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (boolean[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (boolean[])obj);
        }

        public BooleanArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class DoubleArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, double object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeDoubles(object, 0, object.length);
                return;
            }
        }

        public double[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readDoubles(length - 1);
        }

        public double[] copy(Kryo kryo, double original[])
        {
            double copy[] = new double[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (double[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (double[])obj);
        }

        public DoubleArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class CharArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, char object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeChars(object, 0, object.length);
                return;
            }
        }

        public char[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readChars(length - 1);
        }

        public char[] copy(Kryo kryo, char original[])
        {
            char copy[] = new char[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (char[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (char[])obj);
        }

        public CharArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class ShortArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, short object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeShorts(object, 0, object.length);
                return;
            }
        }

        public short[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readShorts(length - 1);
        }

        public short[] copy(Kryo kryo, short original[])
        {
            short copy[] = new short[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (short[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (short[])obj);
        }

        public ShortArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class LongArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, long object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeLongs(object, 0, object.length, false);
                return;
            }
        }

        public long[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readLongs(length - 1, false);
        }

        public long[] copy(Kryo kryo, long original[])
        {
            long copy[] = new long[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (long[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (long[])obj);
        }

        public LongArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class FloatArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, float object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeFloats(object, 0, object.length);
                return;
            }
        }

        public float[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readFloats(length - 1);
        }

        public float[] copy(Kryo kryo, float original[])
        {
            float copy[] = new float[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (float[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (float[])obj);
        }

        public FloatArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class IntArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, int object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeInts(object, 0, object.length, false);
                return;
            }
        }

        public int[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readInts(length - 1, false);
        }

        public int[] copy(Kryo kryo, int original[])
        {
            int copy[] = new int[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (int[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (int[])obj);
        }

        public IntArraySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class ByteArraySerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, byte object[])
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            } else
            {
                output.writeVarInt(object.length + 1, true);
                output.writeBytes(object);
                return;
            }
        }

        public byte[] read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            else
                return input.readBytes(length - 1);
        }

        public byte[] copy(Kryo kryo, byte original[])
        {
            byte copy[] = new byte[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (byte[])obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (byte[])obj);
        }

        public ByteArraySerializer()
        {
            setAcceptsNull(true);
        }
    }


    public DefaultArraySerializers()
    {
    }
}
