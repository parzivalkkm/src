// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeField.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.unsafe.UnsafeUtil;
import com.esotericsoftware.kryo.util.Generics;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            ReflectField, FieldSerializer

class UnsafeField extends ReflectField
{
    static final class StringUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeString((String)UnsafeUtil.unsafe.getObject(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putObject(object, offset, input.readString());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putObject(copy, offset, UnsafeUtil.unsafe.getObject(original, offset));
        }

        public StringUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class DoubleUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeDouble(UnsafeUtil.unsafe.getDouble(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putDouble(object, offset, input.readDouble());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putDouble(copy, offset, UnsafeUtil.unsafe.getDouble(original, offset));
        }

        public DoubleUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class LongUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            if(varEncoding)
                output.writeVarLong(UnsafeUtil.unsafe.getLong(object, offset), false);
            else
                output.writeLong(UnsafeUtil.unsafe.getLong(object, offset));
        }

        public void read(Input input, Object object)
        {
            if(varEncoding)
                UnsafeUtil.unsafe.putLong(object, offset, input.readVarLong(false));
            else
                UnsafeUtil.unsafe.putLong(object, offset, input.readLong());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putLong(copy, offset, UnsafeUtil.unsafe.getLong(original, offset));
        }

        public LongUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class CharUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeChar(UnsafeUtil.unsafe.getChar(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putChar(object, offset, input.readChar());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putChar(copy, offset, UnsafeUtil.unsafe.getChar(original, offset));
        }

        public CharUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class BooleanUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeBoolean(UnsafeUtil.unsafe.getBoolean(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putBoolean(object, offset, input.readBoolean());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putBoolean(copy, offset, UnsafeUtil.unsafe.getBoolean(original, offset));
        }

        public BooleanUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class ByteUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeByte(UnsafeUtil.unsafe.getByte(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putByte(object, offset, input.readByte());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putByte(copy, offset, UnsafeUtil.unsafe.getByte(original, offset));
        }

        public ByteUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class ShortUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeShort(UnsafeUtil.unsafe.getShort(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putShort(object, offset, input.readShort());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putShort(copy, offset, UnsafeUtil.unsafe.getShort(original, offset));
        }

        public ShortUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class FloatUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            output.writeFloat(UnsafeUtil.unsafe.getFloat(object, offset));
        }

        public void read(Input input, Object object)
        {
            UnsafeUtil.unsafe.putFloat(object, offset, input.readFloat());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putFloat(copy, offset, UnsafeUtil.unsafe.getFloat(original, offset));
        }

        public FloatUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }

    static final class IntUnsafeField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            if(varEncoding)
                output.writeVarInt(UnsafeUtil.unsafe.getInt(object, offset), false);
            else
                output.writeInt(UnsafeUtil.unsafe.getInt(object, offset));
        }

        public void read(Input input, Object object)
        {
            if(varEncoding)
                UnsafeUtil.unsafe.putInt(object, offset, input.readVarInt(false));
            else
                UnsafeUtil.unsafe.putInt(object, offset, input.readInt());
        }

        public void copy(Object original, Object copy)
        {
            UnsafeUtil.unsafe.putInt(copy, offset, UnsafeUtil.unsafe.getInt(original, offset));
        }

        public IntUnsafeField(Field field)
        {
            super(field);
            offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
    }


    public UnsafeField(Field field, FieldSerializer serializer, com.esotericsoftware.kryo.util.Generics.GenericType genericType)
    {
        super(field, serializer, genericType);
        offset = UnsafeUtil.unsafe.objectFieldOffset(field);
    }

    public Object get(Object object)
        throws IllegalAccessException
    {
        return UnsafeUtil.unsafe.getObject(object, offset);
    }

    public void set(Object object, Object value)
        throws IllegalAccessException
    {
        UnsafeUtil.unsafe.putObject(object, offset, value);
    }

    public void copy(Object original, Object copy)
    {
        try
        {
            UnsafeUtil.unsafe.putObject(copy, offset, fieldSerializer.kryo.copy(UnsafeUtil.unsafe.getObject(original, offset)));
        }
        catch(KryoException ex)
        {
            ex.addTrace((new StringBuilder()).append(this).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
            throw ex;
        }
        catch(Throwable t)
        {
            KryoException ex = new KryoException(t);
            ex.addTrace((new StringBuilder()).append(this).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
            throw ex;
        }
    }
}
