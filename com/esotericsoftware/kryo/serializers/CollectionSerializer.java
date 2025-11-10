// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Generics;
import java.lang.annotation.Annotation;
import java.util.*;

public class CollectionSerializer extends Serializer
{
    public static interface BindCollection
        extends Annotation
    {

        public abstract Class elementClass();

        public abstract Class elementSerializer();

        public abstract Class elementSerializerFactory();

        public abstract boolean elementsCanBeNull();
    }


    public CollectionSerializer()
    {
        elementsCanBeNull = true;
        setAcceptsNull(true);
    }

    public void setElementsCanBeNull(boolean elementsCanBeNull)
    {
        this.elementsCanBeNull = elementsCanBeNull;
    }

    public void setElementClass(Class elementClass)
    {
        this.elementClass = elementClass;
    }

    public Class getElementClass()
    {
        return elementClass;
    }

    public void setElementClass(Class elementClass, Serializer serializer)
    {
        this.elementClass = elementClass;
        elementSerializer = serializer;
    }

    public void setElementSerializer(Serializer elementSerializer)
    {
        this.elementSerializer = elementSerializer;
    }

    public Serializer getElementSerializer()
    {
        return elementSerializer;
    }

    public void write(Kryo kryo, Output output, Collection collection)
    {
        int length;
        boolean elementsCanBeNull;
        Serializer elementSerializer;
        if(collection == null)
        {
            output.writeByte((byte)0);
            return;
        }
        length = collection.size();
        if(length == 0)
        {
            output.writeByte(1);
            writeHeader(kryo, output, collection);
            return;
        }
        elementsCanBeNull = this.elementsCanBeNull;
        elementSerializer = this.elementSerializer;
        if(elementSerializer == null)
        {
            Class genericClass = kryo.getGenerics().nextGenericClass();
            if(genericClass != null && kryo.isFinal(genericClass))
                elementSerializer = kryo.getSerializer(genericClass);
        }
        Class elementType;
        boolean hasNull;
label0:
        {
label1:
            {
label2:
                {
                    if(elementSerializer == null)
                        break label1;
                    if(elementsCanBeNull)
                    {
                        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
                        {
                            Object element = iterator.next();
                            if(element == null)
                            {
                                output.writeVarIntFlag(true, length + 1, true);
                                break label2;
                            }
                        }

                        output.writeVarIntFlag(false, length + 1, true);
                        elementsCanBeNull = false;
                    } else
                    {
                        output.writeVarInt(length + 1, true);
                    }
                }
                writeHeader(kryo, output, collection);
                break MISSING_BLOCK_LABEL_344;
            }
            elementType = null;
            hasNull = false;
            Object element;
label3:
            do
            {
                for(Iterator iterator4 = collection.iterator(); iterator4.hasNext();)
                {
                    element = iterator4.next();
                    if(element == null)
                    {
                        hasNull = true;
                    } else
                    {
                        if(elementType != null)
                            continue label3;
                        elementType = element.getClass();
                    }
                }

                break label0;
            } while(element.getClass() == elementType);
            output.writeVarIntFlag(false, length + 1, true);
            writeHeader(kryo, output, collection);
            break MISSING_BLOCK_LABEL_344;
        }
        output.writeVarIntFlag(true, length + 1, true);
        writeHeader(kryo, output, collection);
        if(elementType != null)
            break MISSING_BLOCK_LABEL_313;
        output.writeByte((byte)0);
        kryo.getGenerics().popGenericType();
        return;
        kryo.writeClass(output, elementType);
        elementSerializer = kryo.getSerializer(elementType);
        if(elementsCanBeNull)
        {
            output.writeBoolean(hasNull);
            elementsCanBeNull = hasNull;
        }
        if(elementSerializer != null)
        {
            if(elementsCanBeNull)
            {
                Object element;
                for(Iterator iterator1 = collection.iterator(); iterator1.hasNext(); kryo.writeObjectOrNull(output, element, elementSerializer))
                    element = iterator1.next();

            } else
            {
                Object element;
                for(Iterator iterator2 = collection.iterator(); iterator2.hasNext(); kryo.writeObject(output, element, elementSerializer))
                    element = iterator2.next();

            }
        } else
        {
            Object element;
            for(Iterator iterator3 = collection.iterator(); iterator3.hasNext(); kryo.writeClassAndObject(output, element))
                element = iterator3.next();

        }
        kryo.getGenerics().popGenericType();
        break MISSING_BLOCK_LABEL_501;
        Exception exception;
        exception;
        kryo.getGenerics().popGenericType();
        throw exception;
    }

    protected void writeHeader(Kryo kryo1, Output output1, Collection collection1)
    {
    }

    protected Collection create(Kryo kryo, Input input, Class type, int size)
    {
        if(type == java/util/ArrayList)
            return new ArrayList(size);
        if(type == java/util/HashSet)
            return new HashSet(Math.max((int)((float)size / 0.75F) + 1, 16));
        Collection collection = (Collection)kryo.newInstance(type);
        if(collection instanceof ArrayList)
            ((ArrayList)collection).ensureCapacity(size);
        return collection;
    }

    public Collection read(Kryo kryo, Input input, Class type)
    {
        Class elementClass;
        Serializer elementSerializer;
        elementClass = this.elementClass;
        elementSerializer = this.elementSerializer;
        if(elementSerializer == null)
        {
            Class genericClass = kryo.getGenerics().nextGenericClass();
            if(genericClass != null && kryo.isFinal(genericClass))
            {
                elementSerializer = kryo.getSerializer(genericClass);
                elementClass = genericClass;
            }
        }
        int length;
        boolean elementsCanBeNull;
        Collection collection1;
        elementsCanBeNull = this.elementsCanBeNull;
        if(elementSerializer == null)
            break MISSING_BLOCK_LABEL_154;
        if(elementsCanBeNull)
        {
            elementsCanBeNull = input.readVarIntFlag();
            length = input.readVarIntFlag(true);
        } else
        {
            length = input.readVarInt(true);
        }
        if(length != 0)
            break MISSING_BLOCK_LABEL_113;
        collection1 = null;
        kryo.getGenerics().popGenericType();
        return collection1;
        Collection collection;
        length--;
        collection = create(kryo, input, type, length);
        kryo.reference(collection);
        if(length != 0)
            break MISSING_BLOCK_LABEL_321;
        collection1 = collection;
        kryo.getGenerics().popGenericType();
        return collection1;
        boolean sameType;
        Registration registration;
        sameType = input.readVarIntFlag();
        length = input.readVarIntFlag(true);
        if(length != 0)
            break MISSING_BLOCK_LABEL_187;
        registration = null;
        kryo.getGenerics().popGenericType();
        return registration;
        length--;
        collection = create(kryo, input, type, length);
        kryo.reference(collection);
        if(length != 0)
            break MISSING_BLOCK_LABEL_228;
        registration = collection;
        kryo.getGenerics().popGenericType();
        return registration;
        Collection collection2;
        if(!sameType)
            break MISSING_BLOCK_LABEL_321;
        registration = kryo.readClass(input);
        if(registration != null)
            break MISSING_BLOCK_LABEL_295;
        for(int i = 0; i < length; i++)
            collection.add(null);

        kryo.getGenerics().popGenericType();
        collection2 = collection;
        kryo.getGenerics().popGenericType();
        return collection2;
        elementClass = registration.getType();
        elementSerializer = kryo.getSerializer(elementClass);
        if(elementsCanBeNull)
            elementsCanBeNull = input.readBoolean();
        if(elementSerializer != null)
        {
            if(elementsCanBeNull)
            {
                for(int i = 0; i < length; i++)
                    collection.add(kryo.readObjectOrNull(input, elementClass, elementSerializer));

            } else
            {
                for(int i = 0; i < length; i++)
                    collection.add(kryo.readObject(input, elementClass, elementSerializer));

            }
        } else
        {
            for(int i = 0; i < length; i++)
                collection.add(kryo.readClassAndObject(input));

        }
        i = collection;
        kryo.getGenerics().popGenericType();
        return i;
        Exception exception;
        exception;
        kryo.getGenerics().popGenericType();
        throw exception;
    }

    protected Collection createCopy(Kryo kryo, Collection original)
    {
        return (Collection)kryo.newInstance(original.getClass());
    }

    public Collection copy(Kryo kryo, Collection original)
    {
        Collection copy = createCopy(kryo, original);
        kryo.reference(copy);
        Object element;
        for(Iterator iterator = original.iterator(); iterator.hasNext(); copy.add(kryo.copy(element)))
            element = iterator.next();

        return copy;
    }

    public volatile Object copy(Kryo kryo, Object obj)
    {
        return copy(kryo, (Collection)obj);
    }

    public volatile Object read(Kryo kryo, Input input, Class class1)
    {
        return read(kryo, input, class1);
    }

    public volatile void write(Kryo kryo, Output output, Object obj)
    {
        write(kryo, output, (Collection)obj);
    }

    private boolean elementsCanBeNull;
    private Serializer elementSerializer;
    private Class elementClass;
}
