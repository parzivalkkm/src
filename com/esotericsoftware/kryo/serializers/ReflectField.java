// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectField.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Generics;
import java.lang.reflect.Field;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            FieldSerializer

class ReflectField extends FieldSerializer.CachedField
{
    static final class DoubleReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeDouble(field.getDouble(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (double)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setDouble(object, input.readDouble());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (double)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setDouble(copy, field.getDouble(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (double)").toString());
                throw ex;
            }
        }

        public DoubleReflectField(Field field)
        {
            super(field);
        }
    }

    static final class LongReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                if(varEncoding)
                    output.writeVarLong(field.getLong(object), false);
                else
                    output.writeLong(field.getLong(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (long)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                if(varEncoding)
                    field.setLong(object, input.readVarLong(false));
                else
                    field.setLong(object, input.readLong());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (long)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setLong(copy, field.getLong(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (long)").toString());
                throw ex;
            }
        }

        public LongReflectField(Field field)
        {
            super(field);
        }
    }

    static final class CharReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeChar(field.getChar(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (char)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setChar(object, input.readChar());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (char)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setChar(copy, field.getChar(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (char)").toString());
                throw ex;
            }
        }

        public CharReflectField(Field field)
        {
            super(field);
        }
    }

    static final class BooleanReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeBoolean(field.getBoolean(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (boolean)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setBoolean(object, input.readBoolean());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (boolean)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setBoolean(copy, field.getBoolean(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (boolean)").toString());
                throw ex;
            }
        }

        public BooleanReflectField(Field field)
        {
            super(field);
        }
    }

    static final class ByteReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeByte(field.getByte(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (byte)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setByte(object, input.readByte());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (byte)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setByte(copy, field.getByte(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (byte)").toString());
                throw ex;
            }
        }

        public ByteReflectField(Field field)
        {
            super(field);
        }
    }

    static final class ShortReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeShort(field.getShort(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (short)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setShort(object, input.readShort());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (short)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setShort(copy, field.getShort(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (short)").toString());
                throw ex;
            }
        }

        public ShortReflectField(Field field)
        {
            super(field);
        }
    }

    static final class FloatReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                output.writeFloat(field.getFloat(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (float)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                field.setFloat(object, input.readFloat());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (float)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setFloat(copy, field.getFloat(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (float)").toString());
                throw ex;
            }
        }

        public FloatReflectField(Field field)
        {
            super(field);
        }
    }

    static final class IntReflectField extends FieldSerializer.CachedField
    {

        public void write(Output output, Object object)
        {
            try
            {
                if(varEncoding)
                    output.writeVarInt(field.getInt(object), false);
                else
                    output.writeInt(field.getInt(object));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (int)").toString());
                throw ex;
            }
        }

        public void read(Input input, Object object)
        {
            try
            {
                if(varEncoding)
                    field.setInt(object, input.readVarInt(false));
                else
                    field.setInt(object, input.readInt());
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (int)").toString());
                throw ex;
            }
        }

        public void copy(Object original, Object copy)
        {
            try
            {
                field.setInt(copy, field.getInt(original));
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (int)").toString());
                throw ex;
            }
        }

        public IntReflectField(Field field)
        {
            super(field);
        }
    }


    ReflectField(Field field, FieldSerializer fieldSerializer, com.esotericsoftware.kryo.util.Generics.GenericType genericType)
    {
        super(field);
        this.fieldSerializer = fieldSerializer;
        this.genericType = genericType;
    }

    public Object get(Object object)
        throws IllegalAccessException
    {
        return field.get(object);
    }

    public void set(Object object, Object value)
        throws IllegalAccessException
    {
        field.set(object, value);
    }

    public void write(Output output, Object object)
    {
        {
            Kryo kryo = fieldSerializer.kryo;
            Object value;
            Serializer serializer;
            Class concreteType;
            Registration registration;
            try
            {
                value = get(object);
                serializer = this.serializer;
                concreteType = resolveFieldClass();
                if(concreteType != null)
                    break MISSING_BLOCK_LABEL_94;
                if(value == null)
                {
                    kryo.writeClass(output, null);
                    return;
                }
            }
            catch(IllegalAccessException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error accessing field: ").append(name).append(" (").append(object.getClass().getName()).append(")").toString(), ex);
            }
            catch(KryoException ex)
            {
                ex.addTrace((new StringBuilder()).append(name).append(" (").append(object.getClass().getName()).append(")").toString());
                throw ex;
            }
            catch(StackOverflowError ex)
            {
                throw new KryoException((new StringBuilder()).append("A StackOverflow occurred. The most likely cause is that your data has a circular reference resulting in infinite recursion. Try enabling references with Kryo.setReferences(true). If your data structure is really more than ").append(kryo.getDepth()).append(" levels deep then try increasing your Java stack size.").toString(), ex);
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (").append(object.getClass().getName()).append(")").toString());
                throw ex;
            }
        }
        registration = kryo.writeClass(output, value.getClass());
        if(serializer == null)
            serializer = registration.getSerializer();
        kryo.getGenerics().pushGenericType(genericType);
        kryo.writeObject(output, value, serializer);
        break MISSING_BLOCK_LABEL_223;
        if(serializer == null)
        {
            serializer = kryo.getSerializer(concreteType);
            if(valueClass != null && reuseSerializer)
                this.serializer = serializer;
        }
        kryo.getGenerics().pushGenericType(genericType);
        if(canBeNull)
        {
            kryo.writeObjectOrNull(output, value, serializer);
        } else
        {
            if(value == null)
                throw new KryoException((new StringBuilder()).append("Field value cannot be null when canBeNull is false: ").append(name).append(" (").append(object.getClass().getName()).append(")").toString());
            kryo.writeObject(output, value, serializer);
        }
        kryo.getGenerics().popGenericType();
        break MISSING_BLOCK_LABEL_433;
    }

    public void read(Input input, Object object)
    {
        {
            Kryo kryo = fieldSerializer.kryo;
            Object value;
            Serializer serializer;
            Class concreteType;
            Registration registration;
            try
            {
                serializer = this.serializer;
                concreteType = resolveFieldClass();
                if(concreteType != null)
                    break MISSING_BLOCK_LABEL_86;
                registration = kryo.readClass(input);
                if(registration == null)
                {
                    set(object, null);
                    return;
                }
            }
            catch(IllegalAccessException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error accessing field: ").append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString(), ex);
            }
            catch(KryoException ex)
            {
                ex.addTrace((new StringBuilder()).append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
                throw ex;
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
                throw ex;
            }
        }
        if(serializer == null)
            serializer = registration.getSerializer();
        kryo.getGenerics().pushGenericType(genericType);
        value = kryo.readObject(input, registration.getType(), serializer);
        break MISSING_BLOCK_LABEL_164;
        if(serializer == null)
        {
            serializer = kryo.getSerializer(concreteType);
            if(valueClass != null && reuseSerializer)
                this.serializer = serializer;
        }
        kryo.getGenerics().pushGenericType(genericType);
        if(canBeNull)
            value = kryo.readObjectOrNull(input, concreteType, serializer);
        else
            value = kryo.readObject(input, concreteType, serializer);
        kryo.getGenerics().popGenericType();
        set(object, value);
        break MISSING_BLOCK_LABEL_351;
    }

    Class resolveFieldClass()
    {
        if(valueClass == null)
        {
            Class fieldClass = genericType.resolve(fieldSerializer.kryo.getGenerics());
            if(fieldClass != null && fieldSerializer.kryo.isFinal(fieldClass))
                return fieldClass;
        }
        return valueClass;
    }

    public void copy(Object original, Object copy)
    {
        try
        {
            set(copy, fieldSerializer.kryo.copy(get(original)));
        }
        catch(IllegalAccessException ex)
        {
            throw new KryoException((new StringBuilder()).append("Error accessing field: ").append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString(), ex);
        }
        catch(KryoException ex)
        {
            ex.addTrace((new StringBuilder()).append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
            throw ex;
        }
        catch(Throwable t)
        {
            KryoException ex = new KryoException(t);
            ex.addTrace((new StringBuilder()).append(name).append(" (").append(fieldSerializer.type.getName()).append(")").toString());
            throw ex;
        }
    }

    final FieldSerializer fieldSerializer;
    final com.esotericsoftware.kryo.util.Generics.GenericType genericType;
}
