// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectMap.java

package com.esotericsoftware.kryo.util;

import java.util.*;

public class ObjectMap
    implements Iterable
{
    public static class Keys extends MapIterator
    {

        public boolean hasNext()
        {
            return hasNext;
        }

        public Object next()
        {
            if(!hasNext)
            {
                throw new NoSuchElementException();
            } else
            {
                Object key = map.keyTable[nextIndex];
                currentIndex = nextIndex;
                findNextIndex();
                return key;
            }
        }

        public Keys iterator()
        {
            return this;
        }

        public ArrayList toList()
        {
            return (ArrayList)toList(((List) (new ArrayList(map.size))));
        }

        public List toList(List array)
        {
            while(hasNext) 
                array.add(next());
            return array;
        }

        public volatile void remove()
        {
            super.remove();
        }

        public volatile void reset()
        {
            super.reset();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public Keys(ObjectMap map)
        {
            super(map);
        }
    }

    public static class Values extends MapIterator
    {

        public boolean hasNext()
        {
            return hasNext;
        }

        public Object next()
        {
            if(!hasNext)
            {
                throw new NoSuchElementException();
            } else
            {
                Object value = map.valueTable[nextIndex];
                currentIndex = nextIndex;
                findNextIndex();
                return value;
            }
        }

        public Values iterator()
        {
            return this;
        }

        public ArrayList toList()
        {
            return (ArrayList)toList(((List) (new ArrayList(map.size))));
        }

        public List toList(List array)
        {
            while(hasNext) 
                array.add(next());
            return array;
        }

        public volatile void remove()
        {
            super.remove();
        }

        public volatile void reset()
        {
            super.reset();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public Values(ObjectMap map)
        {
            super(map);
        }
    }

    public static class Entries extends MapIterator
    {

        public ObjectMap.Entry next()
        {
            if(!hasNext)
            {
                throw new NoSuchElementException();
            } else
            {
                Object keyTable[] = map.keyTable;
                entry.key = keyTable[nextIndex];
                entry.value = map.valueTable[nextIndex];
                currentIndex = nextIndex;
                findNextIndex();
                return entry;
            }
        }

        public boolean hasNext()
        {
            return hasNext;
        }

        public Entries iterator()
        {
            return this;
        }

        public volatile void remove()
        {
            super.remove();
        }

        public volatile void reset()
        {
            super.reset();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public volatile Object next()
        {
            return next();
        }

        ObjectMap.Entry entry;

        public Entries(ObjectMap map)
        {
            super(map);
            entry = new ObjectMap.Entry();
        }
    }

    private static abstract class MapIterator
        implements Iterable, Iterator
    {

        public void reset()
        {
            currentIndex = -1;
            nextIndex = -1;
            findNextIndex();
        }

        void findNextIndex()
        {
            Object keyTable[] = map.keyTable;
            for(int n = keyTable.length; ++nextIndex < n;)
                if(keyTable[nextIndex] != null)
                {
                    hasNext = true;
                    return;
                }

            hasNext = false;
        }

        public void remove()
        {
            int i = currentIndex;
            if(i < 0)
                throw new IllegalStateException("next must be called before remove.");
            Object keyTable[] = map.keyTable;
            Object valueTable[] = map.valueTable;
            int mask = map.mask;
            Object key;
            for(int next = i + 1 & mask; (key = keyTable[next]) != null; next = next + 1 & mask)
            {
                int placement = map.place(key);
                if((next - placement & mask) > (i - placement & mask))
                {
                    keyTable[i] = key;
                    valueTable[i] = valueTable[next];
                    i = next;
                }
            }

            keyTable[i] = null;
            valueTable[i] = null;
            map.size--;
            if(i != currentIndex)
                nextIndex--;
            currentIndex = -1;
        }

        public boolean hasNext;
        final ObjectMap map;
        int nextIndex;
        int currentIndex;
        boolean valid;

        public MapIterator(ObjectMap map)
        {
            valid = true;
            this.map = map;
            reset();
        }
    }

    public static class Entry
    {

        public String toString()
        {
            return (new StringBuilder()).append(key).append("=").append(value).toString();
        }

        public Object key;
        public Object value;

        public Entry()
        {
        }
    }


    public ObjectMap()
    {
        this(51, 0.8F);
    }

    public ObjectMap(int initialCapacity)
    {
        this(initialCapacity, 0.8F);
    }

    public ObjectMap(int initialCapacity, float loadFactor)
    {
        if(loadFactor <= 0.0F || loadFactor >= 1.0F)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("loadFactor must be > 0 and < 1: ").append(loadFactor).toString());
        } else
        {
            this.loadFactor = loadFactor;
            int tableSize = tableSize(initialCapacity, loadFactor);
            threshold = (int)((float)tableSize * loadFactor);
            mask = tableSize - 1;
            shift = Long.numberOfLeadingZeros(mask);
            keyTable = new Object[tableSize];
            valueTable = new Object[tableSize];
            return;
        }
    }

    public ObjectMap(ObjectMap map)
    {
        this((int)((float)map.keyTable.length * map.loadFactor), map.loadFactor);
        System.arraycopy(((Object) (map.keyTable)), 0, ((Object) (keyTable)), 0, map.keyTable.length);
        System.arraycopy(((Object) (map.valueTable)), 0, ((Object) (valueTable)), 0, map.valueTable.length);
        size = map.size;
    }

    protected int place(Object item)
    {
        return (int)((long)item.hashCode() * 0x9e3779b97f4a7c15L >>> shift);
    }

    int locateKey(Object key)
    {
        if(key == null)
            throw new IllegalArgumentException("key cannot be null.");
        Object keyTable[] = this.keyTable;
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return -(i + 1);
            if(other.equals(key))
                return i;
            i = i + 1 & mask;
        } while(true);
    }

    public Object put(Object key, Object value)
    {
        int i = locateKey(key);
        if(i >= 0)
        {
            Object oldValue = valueTable[i];
            valueTable[i] = value;
            return oldValue;
        }
        i = -(i + 1);
        keyTable[i] = key;
        valueTable[i] = value;
        if(++size >= threshold)
            resize(keyTable.length << 1);
        return null;
    }

    public void putAll(ObjectMap map)
    {
        ensureCapacity(map.size);
        Object keyTable[] = map.keyTable;
        Object valueTable[] = map.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key != null)
                put(key, valueTable[i]);
        }

    }

    private void putResize(Object key, Object value)
    {
        Object keyTable[] = this.keyTable;
        int i = place(key);
        do
        {
            if(keyTable[i] == null)
            {
                keyTable[i] = key;
                valueTable[i] = value;
                return;
            }
            i = i + 1 & mask;
        } while(true);
    }

    public Object get(Object key)
    {
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return null;
            if(other.equals(key))
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    public Object get(Object key, Object defaultValue)
    {
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return defaultValue;
            if(other.equals(key))
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    public Object remove(Object key)
    {
        int i = locateKey(key);
        if(i < 0)
            return null;
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        Object oldValue = valueTable[i];
        int mask = this.mask;
        for(int next = i + 1 & mask; (key = keyTable[next]) != null; next = next + 1 & mask)
        {
            int placement = place(key);
            if((next - placement & mask) > (i - placement & mask))
            {
                keyTable[i] = key;
                valueTable[i] = valueTable[next];
                i = next;
            }
        }

        keyTable[i] = null;
        valueTable[i] = null;
        size--;
        return oldValue;
    }

    public boolean notEmpty()
    {
        return size > 0;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public void shrink(int maximumCapacity)
    {
        if(maximumCapacity < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("maximumCapacity must be >= 0: ").append(maximumCapacity).toString());
        int tableSize = tableSize(maximumCapacity, loadFactor);
        if(keyTable.length > tableSize)
            resize(tableSize);
    }

    public void clear(int maximumCapacity)
    {
        int tableSize = tableSize(maximumCapacity, loadFactor);
        if(keyTable.length <= tableSize)
        {
            clear();
            return;
        } else
        {
            size = 0;
            resize(tableSize);
            return;
        }
    }

    public void clear()
    {
        if(size == 0)
        {
            return;
        } else
        {
            size = 0;
            Arrays.fill(keyTable, null);
            Arrays.fill(valueTable, null);
            return;
        }
    }

    public boolean containsValue(Object value, boolean identity)
    {
        Object valueTable[] = this.valueTable;
        if(value == null)
        {
            Object keyTable[] = this.keyTable;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(keyTable[i] != null && valueTable[i] == null)
                    return true;

        } else
        if(identity)
        {
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(valueTable[i] == value)
                    return true;

        } else
        {
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(value.equals(valueTable[i]))
                    return true;

        }
        return false;
    }

    public boolean containsKey(Object key)
    {
        return locateKey(key) >= 0;
    }

    public Object findKey(Object value, boolean identity)
    {
        Object valueTable[] = this.valueTable;
        if(value == null)
        {
            Object keyTable[] = this.keyTable;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(keyTable[i] != null && valueTable[i] == null)
                    return keyTable[i];

        } else
        if(identity)
        {
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(valueTable[i] == value)
                    return this.keyTable[i];

        } else
        {
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(value.equals(valueTable[i]))
                    return this.keyTable[i];

        }
        return null;
    }

    public void ensureCapacity(int additionalCapacity)
    {
        int tableSize = tableSize(size + additionalCapacity, loadFactor);
        if(keyTable.length < tableSize)
            resize(tableSize);
    }

    final void resize(int newSize)
    {
        int oldCapacity = keyTable.length;
        threshold = (int)((float)newSize * loadFactor);
        mask = newSize - 1;
        shift = Long.numberOfLeadingZeros(mask);
        Object oldKeyTable[] = keyTable;
        Object oldValueTable[] = valueTable;
        keyTable = new Object[newSize];
        valueTable = new Object[newSize];
        if(size > 0)
        {
            for(int i = 0; i < oldCapacity; i++)
            {
                Object key = oldKeyTable[i];
                if(key != null)
                    putResize(key, oldValueTable[i]);
            }

        }
    }

    public int hashCode()
    {
        int h = size;
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key == null)
                continue;
            h += key.hashCode();
            Object value = valueTable[i];
            if(value != null)
                h += value.hashCode();
        }

        return h;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ObjectMap))
            return false;
        ObjectMap other = (ObjectMap)obj;
        if(other.size != size)
            return false;
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key == null)
                continue;
            Object value = valueTable[i];
            if(value == null)
            {
                if(other.get(key, dummy) != null)
                    return false;
                continue;
            }
            if(!value.equals(other.get(key)))
                return false;
        }

        return true;
    }

    public boolean equalsIdentity(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ObjectMap))
            return false;
        ObjectMap other = (ObjectMap)obj;
        if(other.size != size)
            return false;
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key != null && valueTable[i] != other.get(key, dummy))
                return false;
        }

        return true;
    }

    public String toString(String separator)
    {
        return toString(separator, false);
    }

    public String toString()
    {
        return toString(", ", true);
    }

    private String toString(String separator, boolean braces)
    {
        if(size == 0)
            return braces ? "{}" : "";
        StringBuilder buffer = new StringBuilder(32);
        if(braces)
            buffer.append('{');
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = keyTable.length;
        do
        {
            if(i-- <= 0)
                break;
            Object key = keyTable[i];
            if(key == null)
                continue;
            buffer.append(key != this ? key : "(this)");
            buffer.append('=');
            Object value = valueTable[i];
            buffer.append(value != this ? value : "(this)");
            break;
        } while(true);
        do
        {
            if(i-- <= 0)
                break;
            Object key = keyTable[i];
            if(key != null)
            {
                buffer.append(separator);
                buffer.append(key != this ? key : "(this)");
                buffer.append('=');
                Object value = valueTable[i];
                buffer.append(value != this ? value : "(this)");
            }
        } while(true);
        if(braces)
            buffer.append('}');
        return buffer.toString();
    }

    public Entries iterator()
    {
        return entries();
    }

    public Entries entries()
    {
        return new Entries(this);
    }

    public Values values()
    {
        return new Values(this);
    }

    public Keys keys()
    {
        return new Keys(this);
    }

    public static int tableSize(int capacity, float loadFactor)
    {
        if(capacity < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("capacity must be >= 0: ").append(capacity).toString());
        int tableSize = nextPowerOfTwo(Math.max(2, (int)Math.ceil((float)capacity / loadFactor)));
        if(tableSize > 0x40000000)
            throw new IllegalArgumentException((new StringBuilder()).append("The required capacity is too large: ").append(capacity).toString());
        else
            return tableSize;
    }

    public static int nextPowerOfTwo(int value)
    {
        if(value == 0)
        {
            return 1;
        } else
        {
            value = --value | value >> 1;
            value |= value >> 2;
            value |= value >> 4;
            value |= value >> 8;
            value |= value >> 16;
            return value + 1;
        }
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final Object dummy = new Object();
    public int size;
    Object keyTable[];
    Object valueTable[];
    float loadFactor;
    int threshold;
    protected int shift;
    protected int mask;

}
