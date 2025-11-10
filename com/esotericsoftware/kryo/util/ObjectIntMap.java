// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectIntMap.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.KryoException;
import java.util.*;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            ObjectMap, IntArray

public class ObjectIntMap
    implements Iterable
{
    public static class Keys extends MapIterator
        implements Iterable, Iterator
    {

        public boolean hasNext()
        {
            if(!valid)
                throw new KryoException("#iterator() cannot be used nested.");
            else
                return hasNext;
        }

        public Object next()
        {
            if(!hasNext)
                throw new NoSuchElementException();
            if(!valid)
            {
                throw new KryoException("#iterator() cannot be used nested.");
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

        public Keys(ObjectIntMap map)
        {
            super(map);
        }
    }

    public static class Values extends MapIterator
    {

        public boolean hasNext()
        {
            if(!valid)
                throw new KryoException("#iterator() cannot be used nested.");
            else
                return hasNext;
        }

        public int next()
        {
            if(!hasNext)
                throw new NoSuchElementException();
            if(!valid)
            {
                throw new KryoException("#iterator() cannot be used nested.");
            } else
            {
                int value = map.valueTable[nextIndex];
                currentIndex = nextIndex;
                findNextIndex();
                return value;
            }
        }

        public Values iterator()
        {
            return this;
        }

        public IntArray toArray()
        {
            IntArray array = new IntArray(true, map.size);
            while(hasNext) 
                array.add(next());
            return array;
        }

        public IntArray toArray(IntArray array)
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

        public Values(ObjectIntMap map)
        {
            super(map);
        }
    }

    public static class Entries extends MapIterator
        implements Iterable, Iterator
    {

        public ObjectIntMap.Entry next()
        {
            if(!hasNext)
                throw new NoSuchElementException();
            if(!valid)
            {
                throw new KryoException("#iterator() cannot be used nested.");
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
            if(!valid)
                throw new KryoException("#iterator() cannot be used nested.");
            else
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

        ObjectIntMap.Entry entry;

        public Entries(ObjectIntMap map)
        {
            super(map);
            entry = new ObjectIntMap.Entry();
        }
    }

    private static class MapIterator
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
            int valueTable[] = map.valueTable;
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
            map.size--;
            if(i != currentIndex)
                nextIndex--;
            currentIndex = -1;
        }

        public boolean hasNext;
        final ObjectIntMap map;
        int nextIndex;
        int currentIndex;
        boolean valid;

        public MapIterator(ObjectIntMap map)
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
        public int value;

        public Entry()
        {
        }
    }


    public ObjectIntMap()
    {
        this(51, 0.8F);
    }

    public ObjectIntMap(int initialCapacity)
    {
        this(initialCapacity, 0.8F);
    }

    public ObjectIntMap(int initialCapacity, float loadFactor)
    {
        if(loadFactor <= 0.0F || loadFactor >= 1.0F)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("loadFactor must be > 0 and < 1: ").append(loadFactor).toString());
        } else
        {
            this.loadFactor = loadFactor;
            int tableSize = ObjectMap.tableSize(initialCapacity, loadFactor);
            threshold = (int)((float)tableSize * loadFactor);
            mask = tableSize - 1;
            shift = Long.numberOfLeadingZeros(mask);
            keyTable = new Object[tableSize];
            valueTable = new int[tableSize];
            return;
        }
    }

    public ObjectIntMap(ObjectIntMap map)
    {
        this((int)((float)map.keyTable.length * map.loadFactor), map.loadFactor);
        System.arraycopy(((Object) (map.keyTable)), 0, ((Object) (keyTable)), 0, map.keyTable.length);
        System.arraycopy(map.valueTable, 0, valueTable, 0, map.valueTable.length);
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

    public void put(Object key, int value)
    {
        int i = locateKey(key);
        if(i >= 0)
        {
            valueTable[i] = value;
            return;
        }
        i = -(i + 1);
        keyTable[i] = key;
        valueTable[i] = value;
        if(++size >= threshold)
            resize(keyTable.length << 1);
    }

    public void putAll(ObjectIntMap map)
    {
        ensureCapacity(map.size);
        Object keyTable[] = map.keyTable;
        int valueTable[] = map.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key != null)
                put(key, valueTable[i]);
        }

    }

    private void putResize(Object key, int value)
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

    public int get(Object key, int defaultValue)
    {
        int i = locateKey(key);
        return i >= 0 ? valueTable[i] : defaultValue;
    }

    public int getAndIncrement(Object key, int defaultValue, int increment)
    {
        int i = locateKey(key);
        if(i >= 0)
        {
            int oldValue = valueTable[i];
            valueTable[i] += increment;
            return oldValue;
        }
        i = -(i + 1);
        keyTable[i] = key;
        valueTable[i] = defaultValue + increment;
        if(++size >= threshold)
            resize(keyTable.length << 1);
        return defaultValue;
    }

    public int remove(Object key, int defaultValue)
    {
        int i = locateKey(key);
        if(i < 0)
            return defaultValue;
        Object keyTable[] = this.keyTable;
        int valueTable[] = this.valueTable;
        int oldValue = valueTable[i];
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
        int tableSize = ObjectMap.tableSize(maximumCapacity, loadFactor);
        if(keyTable.length > tableSize)
            resize(tableSize);
    }

    public void clear(int maximumCapacity)
    {
        int tableSize = ObjectMap.tableSize(maximumCapacity, loadFactor);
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
            return;
        }
    }

    public boolean containsValue(int value)
    {
        Object keyTable[] = this.keyTable;
        int valueTable[] = this.valueTable;
        for(int i = valueTable.length - 1; i >= 0; i--)
            if(keyTable[i] != null && valueTable[i] == value)
                return true;

        return false;
    }

    public boolean containsKey(Object key)
    {
        return locateKey(key) >= 0;
    }

    public Object findKey(int value)
    {
        Object keyTable[] = this.keyTable;
        int valueTable[] = this.valueTable;
        for(int i = valueTable.length - 1; i >= 0; i--)
        {
            Object key = keyTable[i];
            if(key != null && valueTable[i] == value)
                return key;
        }

        return null;
    }

    public void ensureCapacity(int additionalCapacity)
    {
        int tableSize = ObjectMap.tableSize(size + additionalCapacity, loadFactor);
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
        int oldValueTable[] = valueTable;
        keyTable = new Object[newSize];
        valueTable = new int[newSize];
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
        int valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key != null)
                h += key.hashCode() + valueTable[i];
        }

        return h;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ObjectIntMap))
            return false;
        ObjectIntMap other = (ObjectIntMap)obj;
        if(other.size != size)
            return false;
        Object keyTable[] = this.keyTable;
        int valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key == null)
                continue;
            int otherValue = other.get(key, 0);
            if(otherValue == 0 && !other.containsKey(key))
                return false;
            if(otherValue != valueTable[i])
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
        int valueTable[] = this.valueTable;
        int i = keyTable.length;
        do
        {
            if(i-- <= 0)
                break;
            Object key = keyTable[i];
            if(key == null)
                continue;
            buffer.append(key);
            buffer.append('=');
            buffer.append(valueTable[i]);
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
                buffer.append(key);
                buffer.append('=');
                buffer.append(valueTable[i]);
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

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public int size;
    Object keyTable[];
    int valueTable[];
    float loadFactor;
    int threshold;
    protected int shift;
    protected int mask;
}
