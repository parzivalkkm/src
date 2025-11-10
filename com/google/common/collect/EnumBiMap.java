// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumBiMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractBiMap, EnumHashBiMap, Serialization, BiMap

public final class EnumBiMap extends AbstractBiMap
{

    public static EnumBiMap create(Class keyType, Class valueType)
    {
        return new EnumBiMap(keyType, valueType);
    }

    public static EnumBiMap create(Map map)
    {
        EnumBiMap bimap = create(inferKeyType(map), inferValueType(map));
        bimap.putAll(map);
        return bimap;
    }

    private EnumBiMap(Class keyType, Class valueType)
    {
        super(new EnumMap(keyType), new EnumMap(valueType));
        this.keyType = keyType;
        this.valueType = valueType;
    }

    static Class inferKeyType(Map map)
    {
        if(map instanceof EnumBiMap)
            return ((EnumBiMap)map).keyType();
        if(map instanceof EnumHashBiMap)
        {
            return ((EnumHashBiMap)map).keyType();
        } else
        {
            Preconditions.checkArgument(!map.isEmpty());
            return ((Enum)map.keySet().iterator().next()).getDeclaringClass();
        }
    }

    private static Class inferValueType(Map map)
    {
        if(map instanceof EnumBiMap)
        {
            return ((EnumBiMap)map).valueType;
        } else
        {
            Preconditions.checkArgument(!map.isEmpty());
            return ((Enum)map.values().iterator().next()).getDeclaringClass();
        }
    }

    public Class keyType()
    {
        return keyType;
    }

    public Class valueType()
    {
        return valueType;
    }

    Enum checkKey(Enum key)
    {
        return (Enum)Preconditions.checkNotNull(key);
    }

    Enum checkValue(Enum value)
    {
        return (Enum)Preconditions.checkNotNull(value);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(keyType);
        stream.writeObject(valueType);
        Serialization.writeMap(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        keyType = (Class)stream.readObject();
        valueType = (Class)stream.readObject();
        setDelegates(new EnumMap(keyType), new EnumMap(valueType));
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

    public volatile boolean containsValue(Object obj)
    {
        return super.containsValue(obj);
    }

    volatile Object checkValue(Object obj)
    {
        return checkValue((Enum)obj);
    }

    volatile Object checkKey(Object obj)
    {
        return checkKey((Enum)obj);
    }

    private transient Class keyType;
    private transient Class valueType;
    private static final long serialVersionUID = 0L;
}
