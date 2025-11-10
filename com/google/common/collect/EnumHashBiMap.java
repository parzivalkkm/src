// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumHashBiMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractBiMap, EnumBiMap, Maps, Serialization, 
//            BiMap

public final class EnumHashBiMap extends AbstractBiMap
{

    public static EnumHashBiMap create(Class keyType)
    {
        return new EnumHashBiMap(keyType);
    }

    public static EnumHashBiMap create(Map map)
    {
        EnumHashBiMap bimap = create(EnumBiMap.inferKeyType(map));
        bimap.putAll(map);
        return bimap;
    }

    private EnumHashBiMap(Class keyType)
    {
        super(new EnumMap(keyType), Maps.newHashMapWithExpectedSize(((Enum[])keyType.getEnumConstants()).length));
        this.keyType = keyType;
    }

    Enum checkKey(Enum key)
    {
        return (Enum)Preconditions.checkNotNull(key);
    }

    public Object put(Enum key, Object value)
    {
        return super.put(key, value);
    }

    public Object forcePut(Enum key, Object value)
    {
        return super.forcePut(key, value);
    }

    public Class keyType()
    {
        return keyType;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(keyType);
        Serialization.writeMap(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        keyType = (Class)stream.readObject();
        setDelegates(new EnumMap(keyType), new HashMap((((Enum[])keyType.getEnumConstants()).length * 3) / 2));
        Serialization.populateMap(this, stream);
    }

    public volatile Set entrySet()
    {
        return super.entrySet();
    }

    public volatile Set values()
    {
        return super.values();
    }

    public volatile Set keySet()
    {
        return super.keySet();
    }

    public volatile BiMap inverse()
    {
        return super.inverse();
    }

    public volatile void clear()
    {
        super.clear();
    }

    public volatile void putAll(Map map)
    {
        super.putAll(map);
    }

    public volatile Object remove(Object obj)
    {
        return super.remove(obj);
    }

    public volatile Object forcePut(Object obj, Object obj1)
    {
        return forcePut((Enum)obj, obj1);
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((Enum)obj, obj1);
    }

    public volatile boolean containsValue(Object obj)
    {
        return super.containsValue(obj);
    }

    volatile Object checkKey(Object obj)
    {
        return checkKey((Enum)obj);
    }

    private transient Class keyType;
    private static final long serialVersionUID = 0L;
}
