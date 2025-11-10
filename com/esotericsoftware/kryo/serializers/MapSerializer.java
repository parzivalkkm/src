// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.Serializer;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Generics;
import java.lang.annotation.Annotation;
import java.util.*;

public class MapSerializer extends Serializer
{
    public static interface BindMap
        extends Annotation
    {

        public abstract Class keyClass();

        public abstract Class keySerializer();

        public abstract Class keySerializerFactory();

        public abstract Class valueClass();

        public abstract Class valueSerializer();

        public abstract Class valueSerializerFactory();

        public abstract boolean keysCanBeNull();

        public abstract boolean valuesCanBeNull();
    }


    public MapSerializer()
    {
        keysCanBeNull = true;
        valuesCanBeNull = true;
        setAcceptsNull(true);
    }

    public void setKeysCanBeNull(boolean keysCanBeNull)
    {
        this.keysCanBeNull = keysCanBeNull;
    }

    public void setKeyClass(Class keyClass)
    {
        this.keyClass = keyClass;
    }

    public Class getKeyClass()
    {
        return keyClass;
    }

    public void setKeyClass(Class keyClass, Serializer keySerializer)
    {
        this.keyClass = keyClass;
        this.keySerializer = keySerializer;
    }

    public void setKeySerializer(Serializer keySerializer)
    {
        this.keySerializer = keySerializer;
    }

    public Serializer getKeySerializer()
    {
        return keySerializer;
    }

    public void setValueClass(Class valueClass)
    {
        this.valueClass = valueClass;
    }

    public Class getValueClass()
    {
        return valueClass;
    }

    public void setValueClass(Class valueClass, Serializer valueSerializer)
    {
        this.valueClass = valueClass;
        this.valueSerializer = valueSerializer;
    }

    public void setValueSerializer(Serializer valueSerializer)
    {
        this.valueSerializer = valueSerializer;
    }

    public Serializer getValueSerializer()
    {
        return valueSerializer;
    }

    public void setValuesCanBeNull(boolean valuesCanBeNull)
    {
        this.valuesCanBeNull = valuesCanBeNull;
    }

    public void write(Kryo kryo, Output output, Map map)
    {
        if(map == null)
        {
            output.writeByte(0);
            return;
        }
        int size = map.size();
        if(size == 0)
        {
            output.writeByte(1);
            writeHeader(kryo, output, map);
            return;
        }
        output.writeVarInt(size + 1, true);
        writeHeader(kryo, output, map);
        Serializer keySerializer = this.keySerializer;
        Serializer valueSerializer = this.valueSerializer;
        com.esotericsoftware.kryo.util.Generics.GenericType genericTypes[] = kryo.getGenerics().nextGenericTypes();
        if(genericTypes != null)
        {
            if(keySerializer == null)
            {
                Class keyType = genericTypes[0].resolve(kryo.getGenerics());
                if(keyType != null && kryo.isFinal(keyType))
                    keySerializer = kryo.getSerializer(keyType);
            }
            if(valueSerializer == null)
            {
                Class valueType = genericTypes[1].resolve(kryo.getGenerics());
                if(valueType != null && kryo.isFinal(valueType))
                    valueSerializer = kryo.getSerializer(valueType);
            }
        }
        for(Iterator iter = map.entrySet().iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            if(genericTypes != null)
                kryo.getGenerics().pushGenericType(genericTypes[0]);
            if(keySerializer != null)
            {
                if(keysCanBeNull)
                    kryo.writeObjectOrNull(output, entry.getKey(), keySerializer);
                else
                    kryo.writeObject(output, entry.getKey(), keySerializer);
            } else
            {
                kryo.writeClassAndObject(output, entry.getKey());
            }
            if(genericTypes != null)
                kryo.getGenerics().popGenericType();
            if(valueSerializer != null)
            {
                if(valuesCanBeNull)
                    kryo.writeObjectOrNull(output, entry.getValue(), valueSerializer);
                else
                    kryo.writeObject(output, entry.getValue(), valueSerializer);
            } else
            {
                kryo.writeClassAndObject(output, entry.getValue());
            }
        }

        kryo.getGenerics().popGenericType();
    }

    protected void writeHeader(Kryo kryo1, Output output1, Map map1)
    {
    }

    protected Map create(Kryo kryo, Input input, Class type, int size)
    {
        if(type == java/util/HashMap)
        {
            if(size < 3)
                size++;
            else
            if(size < 0x40000000)
                size = (int)((float)size / 0.75F + 1.0F);
            return new HashMap(size);
        } else
        {
            return (Map)kryo.newInstance(type);
        }
    }

    public Map read(Kryo kryo, Input input, Class type)
    {
        int length = input.readVarInt(true);
        if(length == 0)
            return null;
        length--;
        Map map = create(kryo, input, type, length);
        kryo.reference(map);
        if(length == 0)
            return map;
        Class keyClass = this.keyClass;
        Class valueClass = this.valueClass;
        Serializer keySerializer = this.keySerializer;
        Serializer valueSerializer = this.valueSerializer;
        com.esotericsoftware.kryo.util.Generics.GenericType genericTypes[] = kryo.getGenerics().nextGenericTypes();
        if(genericTypes != null)
        {
            if(keySerializer == null)
            {
                Class genericClass = genericTypes[0].resolve(kryo.getGenerics());
                if(genericClass != null && kryo.isFinal(genericClass))
                {
                    keySerializer = kryo.getSerializer(genericClass);
                    keyClass = genericClass;
                }
            }
            if(valueSerializer == null)
            {
                Class genericClass = genericTypes[1].resolve(kryo.getGenerics());
                if(genericClass != null && kryo.isFinal(genericClass))
                {
                    valueSerializer = kryo.getSerializer(genericClass);
                    valueClass = genericClass;
                }
            }
        }
        for(int i = 0; i < length; i++)
        {
            if(genericTypes != null)
                kryo.getGenerics().pushGenericType(genericTypes[0]);
            Object key;
            if(keySerializer != null)
            {
                if(keysCanBeNull)
                    key = kryo.readObjectOrNull(input, keyClass, keySerializer);
                else
                    key = kryo.readObject(input, keyClass, keySerializer);
            } else
            {
                key = kryo.readClassAndObject(input);
            }
            if(genericTypes != null)
                kryo.getGenerics().popGenericType();
            Object value;
            if(valueSerializer != null)
            {
                if(valuesCanBeNull)
                    value = kryo.readObjectOrNull(input, valueClass, valueSerializer);
                else
                    value = kryo.readObject(input, valueClass, valueSerializer);
            } else
            {
                value = kryo.readClassAndObject(input);
            }
            map.put(key, value);
        }

        kryo.getGenerics().popGenericType();
        return map;
    }

    protected Map createCopy(Kryo kryo, Map original)
    {
        return (Map)kryo.newInstance(original.getClass());
    }

    public Map copy(Kryo kryo, Map original)
    {
        Map copy = createCopy(kryo, original);
        java.util.Map.Entry entry;
        for(Iterator iter = original.entrySet().iterator(); iter.hasNext(); copy.put(kryo.copy(entry.getKey()), kryo.copy(entry.getValue())))
            entry = (java.util.Map.Entry)iter.next();

        return copy;
    }

    public volatile Object copy(Kryo kryo, Object obj)
    {
        return copy(kryo, (Map)obj);
    }

    public volatile Object read(Kryo kryo, Input input, Class class1)
    {
        return read(kryo, input, class1);
    }

    public volatile void write(Kryo kryo, Output output, Object obj)
    {
        write(kryo, output, (Map)obj);
    }

    private Class keyClass;
    private Class valueClass;
    private Serializer keySerializer;
    private Serializer valueSerializer;
    private boolean keysCanBeNull;
    private boolean valuesCanBeNull;
}
