// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapField.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            Message, MutabilityOracle, MapFieldLite, MapEntry, 
//            Internal

public class MapField
    implements MutabilityOracle
{
    private static class MutabilityAwareMap
        implements Map
    {
        private static class MutabilityAwareIterator
            implements Iterator
        {

            public boolean hasNext()
            {
                return _flddelegate.hasNext();
            }

            public Object next()
            {
                return _flddelegate.next();
            }

            public void remove()
            {
                mutabilityOracle.ensureMutable();
                _flddelegate.remove();
            }

            public boolean equals(Object obj)
            {
                return _flddelegate.equals(obj);
            }

            public int hashCode()
            {
                return _flddelegate.hashCode();
            }

            public String toString()
            {
                return _flddelegate.toString();
            }

            private final MutabilityOracle mutabilityOracle;
            private final Iterator _flddelegate;

            MutabilityAwareIterator(MutabilityOracle mutabilityOracle, Iterator delegate)
            {
                this.mutabilityOracle = mutabilityOracle;
                _flddelegate = delegate;
            }
        }

        private static class MutabilityAwareSet
            implements Set
        {

            public int size()
            {
                return _flddelegate.size();
            }

            public boolean isEmpty()
            {
                return _flddelegate.isEmpty();
            }

            public boolean contains(Object o)
            {
                return _flddelegate.contains(o);
            }

            public Iterator iterator()
            {
                return new MutabilityAwareIterator(mutabilityOracle, _flddelegate.iterator());
            }

            public Object[] toArray()
            {
                return _flddelegate.toArray();
            }

            public Object[] toArray(Object a[])
            {
                return _flddelegate.toArray(a);
            }

            public boolean add(Object e)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.add(e);
            }

            public boolean remove(Object o)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.remove(o);
            }

            public boolean containsAll(Collection c)
            {
                return _flddelegate.containsAll(c);
            }

            public boolean addAll(Collection c)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.addAll(c);
            }

            public boolean retainAll(Collection c)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.retainAll(c);
            }

            public boolean removeAll(Collection c)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.removeAll(c);
            }

            public void clear()
            {
                mutabilityOracle.ensureMutable();
                _flddelegate.clear();
            }

            public boolean equals(Object o)
            {
                return _flddelegate.equals(o);
            }

            public int hashCode()
            {
                return _flddelegate.hashCode();
            }

            public String toString()
            {
                return _flddelegate.toString();
            }

            private final MutabilityOracle mutabilityOracle;
            private final Set _flddelegate;

            MutabilityAwareSet(MutabilityOracle mutabilityOracle, Set delegate)
            {
                this.mutabilityOracle = mutabilityOracle;
                _flddelegate = delegate;
            }
        }

        private static class MutabilityAwareCollection
            implements Collection
        {

            public int size()
            {
                return _flddelegate.size();
            }

            public boolean isEmpty()
            {
                return _flddelegate.isEmpty();
            }

            public boolean contains(Object o)
            {
                return _flddelegate.contains(o);
            }

            public Iterator iterator()
            {
                return new MutabilityAwareIterator(mutabilityOracle, _flddelegate.iterator());
            }

            public Object[] toArray()
            {
                return _flddelegate.toArray();
            }

            public Object[] toArray(Object a[])
            {
                return _flddelegate.toArray(a);
            }

            public boolean add(Object e)
            {
                throw new UnsupportedOperationException();
            }

            public boolean remove(Object o)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.remove(o);
            }

            public boolean containsAll(Collection c)
            {
                return _flddelegate.containsAll(c);
            }

            public boolean addAll(Collection c)
            {
                throw new UnsupportedOperationException();
            }

            public boolean removeAll(Collection c)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.removeAll(c);
            }

            public boolean retainAll(Collection c)
            {
                mutabilityOracle.ensureMutable();
                return _flddelegate.retainAll(c);
            }

            public void clear()
            {
                mutabilityOracle.ensureMutable();
                _flddelegate.clear();
            }

            public boolean equals(Object o)
            {
                return _flddelegate.equals(o);
            }

            public int hashCode()
            {
                return _flddelegate.hashCode();
            }

            public String toString()
            {
                return _flddelegate.toString();
            }

            private final MutabilityOracle mutabilityOracle;
            private final Collection _flddelegate;

            MutabilityAwareCollection(MutabilityOracle mutabilityOracle, Collection delegate)
            {
                this.mutabilityOracle = mutabilityOracle;
                _flddelegate = delegate;
            }
        }


        public int size()
        {
            return _flddelegate.size();
        }

        public boolean isEmpty()
        {
            return _flddelegate.isEmpty();
        }

        public boolean containsKey(Object key)
        {
            return _flddelegate.containsKey(key);
        }

        public boolean containsValue(Object value)
        {
            return _flddelegate.containsValue(value);
        }

        public Object get(Object key)
        {
            return _flddelegate.get(key);
        }

        public Object put(Object key, Object value)
        {
            mutabilityOracle.ensureMutable();
            Internal.checkNotNull(key);
            Internal.checkNotNull(value);
            return _flddelegate.put(key, value);
        }

        public Object remove(Object key)
        {
            mutabilityOracle.ensureMutable();
            return _flddelegate.remove(key);
        }

        public void putAll(Map m)
        {
            mutabilityOracle.ensureMutable();
            Object key;
            for(Iterator iterator = m.keySet().iterator(); iterator.hasNext(); Internal.checkNotNull(m.get(key)))
            {
                key = iterator.next();
                Internal.checkNotNull(key);
            }

            _flddelegate.putAll(m);
        }

        public void clear()
        {
            mutabilityOracle.ensureMutable();
            _flddelegate.clear();
        }

        public Set keySet()
        {
            return new MutabilityAwareSet(mutabilityOracle, _flddelegate.keySet());
        }

        public Collection values()
        {
            return new MutabilityAwareCollection(mutabilityOracle, _flddelegate.values());
        }

        public Set entrySet()
        {
            return new MutabilityAwareSet(mutabilityOracle, _flddelegate.entrySet());
        }

        public boolean equals(Object o)
        {
            return _flddelegate.equals(o);
        }

        public int hashCode()
        {
            return _flddelegate.hashCode();
        }

        public String toString()
        {
            return _flddelegate.toString();
        }

        private final MutabilityOracle mutabilityOracle;
        private final Map _flddelegate;

        MutabilityAwareMap(MutabilityOracle mutabilityOracle, Map delegate)
        {
            this.mutabilityOracle = mutabilityOracle;
            _flddelegate = delegate;
        }
    }

    private static class ImmutableMessageConverter
        implements Converter
    {

        public Message convertKeyAndValueToMessage(Object key, Object value)
        {
            return defaultEntry.newBuilderForType().setKey(key).setValue(value).buildPartial();
        }

        public void convertMessageToKeyAndValue(Message message, Map map)
        {
            MapEntry entry = (MapEntry)message;
            map.put(entry.getKey(), entry.getValue());
        }

        public Message getMessageDefaultInstance()
        {
            return defaultEntry;
        }

        private final MapEntry defaultEntry;

        public ImmutableMessageConverter(MapEntry defaultEntry)
        {
            this.defaultEntry = defaultEntry;
        }
    }

    private static interface Converter
    {

        public abstract Message convertKeyAndValueToMessage(Object obj, Object obj1);

        public abstract void convertMessageToKeyAndValue(Message message, Map map);

        public abstract Message getMessageDefaultInstance();
    }

    private static final class StorageMode extends Enum
    {

        public static StorageMode[] values()
        {
            return (StorageMode[])$VALUES.clone();
        }

        public static StorageMode valueOf(String name)
        {
            return (StorageMode)Enum.valueOf(com/google/protobuf/MapField$StorageMode, name);
        }

        public static final StorageMode MAP;
        public static final StorageMode LIST;
        public static final StorageMode BOTH;
        private static final StorageMode $VALUES[];

        static 
        {
            MAP = new StorageMode("MAP", 0);
            LIST = new StorageMode("LIST", 1);
            BOTH = new StorageMode("BOTH", 2);
            $VALUES = (new StorageMode[] {
                MAP, LIST, BOTH
            });
        }

        private StorageMode(String s, int i)
        {
            super(s, i);
        }
    }


    private MapField(Converter converter, StorageMode mode, Map mapData)
    {
        this.converter = converter;
        isMutable = true;
        this.mode = mode;
        this.mapData = new MutabilityAwareMap(this, mapData);
        listData = null;
    }

    private MapField(MapEntry defaultEntry, StorageMode mode, Map mapData)
    {
        this(((Converter) (new ImmutableMessageConverter(defaultEntry))), mode, mapData);
    }

    public static MapField emptyMapField(MapEntry defaultEntry)
    {
        return new MapField(defaultEntry, StorageMode.MAP, Collections.emptyMap());
    }

    public static MapField newMapField(MapEntry defaultEntry)
    {
        return new MapField(defaultEntry, StorageMode.MAP, new LinkedHashMap());
    }

    private Message convertKeyAndValueToMessage(Object key, Object value)
    {
        return converter.convertKeyAndValueToMessage(key, value);
    }

    private void convertMessageToKeyAndValue(Message message, Map map)
    {
        converter.convertMessageToKeyAndValue(message, map);
    }

    private List convertMapToList(MutabilityAwareMap mapData)
    {
        List listData = new ArrayList();
        java.util.Map.Entry entry;
        for(Iterator iterator = mapData.entrySet().iterator(); iterator.hasNext(); listData.add(convertKeyAndValueToMessage(entry.getKey(), entry.getValue())))
            entry = (java.util.Map.Entry)iterator.next();

        return listData;
    }

    private MutabilityAwareMap convertListToMap(List listData)
    {
        Map mapData = new LinkedHashMap();
        Message item;
        for(Iterator iterator = listData.iterator(); iterator.hasNext(); convertMessageToKeyAndValue(item, mapData))
            item = (Message)iterator.next();

        return new MutabilityAwareMap(this, mapData);
    }

    public Map getMap()
    {
        if(mode == StorageMode.LIST)
            synchronized(this)
            {
                if(mode == StorageMode.LIST)
                {
                    mapData = convertListToMap(listData);
                    mode = StorageMode.BOTH;
                }
            }
        return Collections.unmodifiableMap(mapData);
    }

    public Map getMutableMap()
    {
        if(mode != StorageMode.MAP)
        {
            if(mode == StorageMode.LIST)
                mapData = convertListToMap(listData);
            listData = null;
            mode = StorageMode.MAP;
        }
        return mapData;
    }

    public void mergeFrom(MapField other)
    {
        getMutableMap().putAll(MapFieldLite.copy(other.getMap()));
    }

    public void clear()
    {
        mapData = new MutabilityAwareMap(this, new LinkedHashMap());
        mode = StorageMode.MAP;
    }

    public boolean equals(Object object)
    {
        if(!(object instanceof MapField))
        {
            return false;
        } else
        {
            MapField other = (MapField)object;
            return MapFieldLite.equals(getMap(), other.getMap());
        }
    }

    public int hashCode()
    {
        return MapFieldLite.calculateHashCodeForMap(getMap());
    }

    public MapField copy()
    {
        return new MapField(converter, StorageMode.MAP, MapFieldLite.copy(getMap()));
    }

    List getList()
    {
        if(mode == StorageMode.MAP)
            synchronized(this)
            {
                if(mode == StorageMode.MAP)
                {
                    listData = convertMapToList(mapData);
                    mode = StorageMode.BOTH;
                }
            }
        return Collections.unmodifiableList(listData);
    }

    List getMutableList()
    {
        if(mode != StorageMode.LIST)
        {
            if(mode == StorageMode.MAP)
                listData = convertMapToList(mapData);
            mapData = null;
            mode = StorageMode.LIST;
        }
        return listData;
    }

    Message getMapEntryMessageDefaultInstance()
    {
        return converter.getMessageDefaultInstance();
    }

    public void makeImmutable()
    {
        isMutable = false;
    }

    public boolean isMutable()
    {
        return isMutable;
    }

    public void ensureMutable()
    {
        if(!isMutable())
            throw new UnsupportedOperationException();
        else
            return;
    }

    private volatile boolean isMutable;
    private volatile StorageMode mode;
    private MutabilityAwareMap mapData;
    private List listData;
    private final Converter converter;
}
