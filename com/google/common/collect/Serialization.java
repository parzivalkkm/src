// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Serialization.java

package com.google.common.collect;

import java.io.*;
import java.lang.reflect.Field;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Multimap, Multiset

final class Serialization
{
    static final class FieldSetter
    {

        void set(Object instance, Object value)
        {
            try
            {
                field.set(instance, value);
            }
            catch(IllegalAccessException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        void set(Object instance, int value)
        {
            try
            {
                field.set(instance, Integer.valueOf(value));
            }
            catch(IllegalAccessException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        private final Field field;

        private FieldSetter(Field field)
        {
            this.field = field;
            field.setAccessible(true);
        }

    }


    private Serialization()
    {
    }

    static int readCount(ObjectInputStream stream)
        throws IOException
    {
        return stream.readInt();
    }

    static void writeMap(Map map, ObjectOutputStream stream)
        throws IOException
    {
        stream.writeInt(map.size());
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); stream.writeObject(entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            stream.writeObject(entry.getKey());
        }

    }

    static void populateMap(Map map, ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        int size = stream.readInt();
        populateMap(map, stream, size);
    }

    static void populateMap(Map map, ObjectInputStream stream, int size)
        throws IOException, ClassNotFoundException
    {
        for(int i = 0; i < size; i++)
        {
            Object key = stream.readObject();
            Object value = stream.readObject();
            map.put(key, value);
        }

    }

    static void writeMultiset(Multiset multiset, ObjectOutputStream stream)
        throws IOException
    {
        int entryCount = multiset.entrySet().size();
        stream.writeInt(entryCount);
        Multiset.Entry entry;
        for(Iterator iterator = multiset.entrySet().iterator(); iterator.hasNext(); stream.writeInt(entry.getCount()))
        {
            entry = (Multiset.Entry)iterator.next();
            stream.writeObject(entry.getElement());
        }

    }

    static void populateMultiset(Multiset multiset, ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        int distinctElements = stream.readInt();
        populateMultiset(multiset, stream, distinctElements);
    }

    static void populateMultiset(Multiset multiset, ObjectInputStream stream, int distinctElements)
        throws IOException, ClassNotFoundException
    {
        for(int i = 0; i < distinctElements; i++)
        {
            Object element = stream.readObject();
            int count = stream.readInt();
            multiset.add(element, count);
        }

    }

    static void writeMultimap(Multimap multimap, ObjectOutputStream stream)
        throws IOException
    {
        stream.writeInt(multimap.asMap().size());
        for(Iterator iterator = multimap.asMap().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            stream.writeObject(entry.getKey());
            stream.writeInt(((Collection)entry.getValue()).size());
            Iterator iterator1 = ((Collection)entry.getValue()).iterator();
            while(iterator1.hasNext()) 
            {
                Object value = iterator1.next();
                stream.writeObject(value);
            }
        }

    }

    static void populateMultimap(Multimap multimap, ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        int distinctKeys = stream.readInt();
        populateMultimap(multimap, stream, distinctKeys);
    }

    static void populateMultimap(Multimap multimap, ObjectInputStream stream, int distinctKeys)
        throws IOException, ClassNotFoundException
    {
        for(int i = 0; i < distinctKeys; i++)
        {
            Object key = stream.readObject();
            Collection values = multimap.get(key);
            int valueCount = stream.readInt();
            for(int j = 0; j < valueCount; j++)
            {
                Object value = stream.readObject();
                values.add(value);
            }

        }

    }

    static FieldSetter getFieldSetter(Class clazz, String fieldName)
    {
        try
        {
            Field field = clazz.getDeclaredField(fieldName);
            return new FieldSetter(field);
        }
        catch(NoSuchFieldException e)
        {
            throw new AssertionError(e);
        }
    }
}
