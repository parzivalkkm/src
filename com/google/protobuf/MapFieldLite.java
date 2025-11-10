// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFieldLite.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            Internal

public final class MapFieldLite extends LinkedHashMap
{

    private MapFieldLite()
    {
        isMutable = true;
    }

    private MapFieldLite(Map mapData)
    {
        super(mapData);
        isMutable = true;
    }

    public static MapFieldLite emptyMapField()
    {
        return EMPTY_MAP_FIELD;
    }

    public void mergeFrom(MapFieldLite other)
    {
        ensureMutable();
        if(!other.isEmpty())
            putAll(other);
    }

    public Set entrySet()
    {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    public void clear()
    {
        ensureMutable();
        super.clear();
    }

    public Object put(Object key, Object value)
    {
        ensureMutable();
        Internal.checkNotNull(key);
        Internal.checkNotNull(value);
        return super.put(key, value);
    }

    public Object put(java.util.Map.Entry entry)
    {
        return put(entry.getKey(), entry.getValue());
    }

    public void putAll(Map m)
    {
        ensureMutable();
        checkForNullKeysAndValues(m);
        super.putAll(m);
    }

    public Object remove(Object key)
    {
        ensureMutable();
        return super.remove(key);
    }

    private static void checkForNullKeysAndValues(Map m)
    {
        Object key;
        for(Iterator iterator = m.keySet().iterator(); iterator.hasNext(); Internal.checkNotNull(m.get(key)))
        {
            key = iterator.next();
            Internal.checkNotNull(key);
        }

    }

    private static boolean equals(Object a, Object b)
    {
        if((a instanceof byte[]) && (b instanceof byte[]))
            return Arrays.equals((byte[])(byte[])a, (byte[])(byte[])b);
        else
            return a.equals(b);
    }

    static boolean equals(Map a, Map b)
    {
        if(a == b)
            return true;
        if(a.size() != b.size())
            return false;
        for(Iterator iterator = a.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            if(!b.containsKey(entry.getKey()))
                return false;
            if(!equals(entry.getValue(), b.get(entry.getKey())))
                return false;
        }

        return true;
    }

    public boolean equals(Object object)
    {
        return (object instanceof Map) && equals(((Map) (this)), (Map)object);
    }

    private static int calculateHashCodeForObject(Object a)
    {
        if(a instanceof byte[])
            return Internal.hashCode((byte[])(byte[])a);
        if(a instanceof Internal.EnumLite)
            throw new UnsupportedOperationException();
        else
            return a.hashCode();
    }

    static int calculateHashCodeForMap(Map a)
    {
        int result = 0;
        for(Iterator iterator = a.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            result += calculateHashCodeForObject(entry.getKey()) ^ calculateHashCodeForObject(entry.getValue());
        }

        return result;
    }

    public int hashCode()
    {
        return calculateHashCodeForMap(this);
    }

    private static Object copy(Object object)
    {
        if(object instanceof byte[])
        {
            byte data[] = (byte[])(byte[])object;
            return Arrays.copyOf(data, data.length);
        } else
        {
            return object;
        }
    }

    static Map copy(Map map)
    {
        Map result = new LinkedHashMap();
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); result.put(entry.getKey(), copy(entry.getValue())))
            entry = (java.util.Map.Entry)iterator.next();

        return result;
    }

    public MapFieldLite mutableCopy()
    {
        return isEmpty() ? new MapFieldLite() : new MapFieldLite(this);
    }

    public void makeImmutable()
    {
        isMutable = false;
    }

    public boolean isMutable()
    {
        return isMutable;
    }

    private void ensureMutable()
    {
        if(!isMutable())
            throw new UnsupportedOperationException();
        else
            return;
    }

    private boolean isMutable;
    private static final MapFieldLite EMPTY_MAP_FIELD;

    static 
    {
        EMPTY_MAP_FIELD = new MapFieldLite();
        EMPTY_MAP_FIELD.makeImmutable();
    }
}
