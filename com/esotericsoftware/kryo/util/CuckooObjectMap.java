// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CuckooObjectMap.java

package com.esotericsoftware.kryo.util;

import java.util.*;

/**
 * @deprecated Class CuckooObjectMap is deprecated
 */

public class CuckooObjectMap
{
    public static class Keys extends MapIterator
        implements Iterable, Iterator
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
                advance();
                return key;
            }
        }

        public Iterator iterator()
        {
            return this;
        }

        public ArrayList toArray()
        {
            ArrayList array = new ArrayList(map.size);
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

        public Keys(CuckooObjectMap map)
        {
            super(map);
        }
    }

    public static class Values extends MapIterator
        implements Iterable, Iterator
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
                advance();
                return value;
            }
        }

        public Iterator iterator()
        {
            return this;
        }

        public ArrayList toArray()
        {
            ArrayList array = new ArrayList(map.size);
            while(hasNext) 
                array.add(next());
            return array;
        }

        public void toArray(ArrayList array)
        {
            while(hasNext) 
                array.add(next());
        }

        public volatile void remove()
        {
            super.remove();
        }

        public volatile void reset()
        {
            super.reset();
        }

        public Values(CuckooObjectMap map)
        {
            super(map);
        }
    }

    public static class Entries extends MapIterator
        implements Iterable, Iterator
    {

        public CuckooObjectMap.Entry next()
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
                advance();
                return entry;
            }
        }

        public boolean hasNext()
        {
            return hasNext;
        }

        public Iterator iterator()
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

        public volatile Object next()
        {
            return next();
        }

        CuckooObjectMap.Entry entry;

        public Entries(CuckooObjectMap map)
        {
            super(map);
            entry = new CuckooObjectMap.Entry();
        }
    }

    private static class MapIterator
    {

        public void reset()
        {
            currentIndex = -1;
            nextIndex = -1;
            advance();
        }

        void advance()
        {
            hasNext = false;
            Object keyTable[] = map.keyTable;
            int n = map.capacity + map.stashSize;
            do
            {
                if(++nextIndex >= n)
                    break;
                if(keyTable[nextIndex] == null)
                    continue;
                hasNext = true;
                break;
            } while(true);
        }

        public void remove()
        {
            if(currentIndex < 0)
                throw new IllegalStateException("next must be called before remove.");
            if(currentIndex >= map.capacity)
            {
                map.removeStashIndex(currentIndex);
                nextIndex = currentIndex - 1;
                advance();
            } else
            {
                map.keyTable[currentIndex] = null;
                map.valueTable[currentIndex] = null;
            }
            currentIndex = -1;
            map.size--;
        }

        public boolean hasNext;
        final CuckooObjectMap map;
        int nextIndex;
        int currentIndex;

        public MapIterator(CuckooObjectMap map)
        {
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


    public CuckooObjectMap()
    {
        this(32, 0.8F);
    }

    public CuckooObjectMap(int initialCapacity)
    {
        this(initialCapacity, 0.8F);
    }

    public CuckooObjectMap(int initialCapacity, float loadFactor)
    {
        if(initialCapacity < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("initialCapacity must be >= 0: ").append(initialCapacity).toString());
        if(initialCapacity > 0x40000000)
            throw new IllegalArgumentException((new StringBuilder()).append("initialCapacity is too large: ").append(initialCapacity).toString());
        capacity = nextPowerOfTwo(initialCapacity);
        if(loadFactor <= 0.0F)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("loadFactor must be > 0: ").append(loadFactor).toString());
        } else
        {
            this.loadFactor = loadFactor;
            isBigTable = capacity >>> 16 != 0;
            threshold = (int)((float)capacity * loadFactor);
            mask = capacity - 1;
            hashShift = 31 - Integer.numberOfTrailingZeros(capacity);
            stashCapacity = Math.max(3, (int)Math.ceil(Math.log(capacity)) * 2);
            pushIterations = Math.max(Math.min(capacity, 8), (int)Math.sqrt(capacity) / 8);
            keyTable = new Object[capacity + stashCapacity];
            valueTable = new Object[keyTable.length];
            return;
        }
    }

    public CuckooObjectMap(CuckooObjectMap map)
    {
        this(map.capacity, map.loadFactor);
        stashSize = map.stashSize;
        System.arraycopy(((Object) (map.keyTable)), 0, ((Object) (keyTable)), 0, map.keyTable.length);
        System.arraycopy(((Object) (map.valueTable)), 0, ((Object) (valueTable)), 0, map.valueTable.length);
        size = map.size;
    }

    public Object put(Object key, Object value)
    {
        if(key == null)
            throw new IllegalArgumentException("key cannot be null.");
        else
            return put_internal(key, value);
    }

    private Object put_internal(Object key, Object value)
    {
        Object keyTable[] = this.keyTable;
        int mask = this.mask;
        boolean isBigTable = this.isBigTable;
        int hashCode = key.hashCode();
        int index1 = hashCode & mask;
        Object key1 = keyTable[index1];
        if(key.equals(key1))
        {
            Object oldValue = valueTable[index1];
            valueTable[index1] = value;
            return oldValue;
        }
        int index2 = hash2(hashCode);
        Object key2 = keyTable[index2];
        if(key.equals(key2))
        {
            Object oldValue = valueTable[index2];
            valueTable[index2] = value;
            return oldValue;
        }
        int index3 = hash3(hashCode);
        Object key3 = keyTable[index3];
        if(key.equals(key3))
        {
            Object oldValue = valueTable[index3];
            valueTable[index3] = value;
            return oldValue;
        }
        int index4 = -1;
        Object key4 = null;
        if(isBigTable)
        {
            index4 = hash4(hashCode);
            key4 = keyTable[index4];
            if(key.equals(key4))
            {
                Object oldValue = valueTable[index4];
                valueTable[index4] = value;
                return oldValue;
            }
        }
        int i = capacity;
        for(int n = i + stashSize; i < n; i++)
            if(key.equals(keyTable[i]))
            {
                Object oldValue = valueTable[i];
                valueTable[i] = value;
                return oldValue;
            }

        if(key1 == null)
        {
            keyTable[index1] = key;
            valueTable[index1] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return null;
        }
        if(key2 == null)
        {
            keyTable[index2] = key;
            valueTable[index2] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return null;
        }
        if(key3 == null)
        {
            keyTable[index3] = key;
            valueTable[index3] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return null;
        }
        if(isBigTable && key4 == null)
        {
            keyTable[index4] = key;
            valueTable[index4] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return null;
        } else
        {
            push(key, value, index1, key1, index2, key2, index3, key3, index4, key4);
            return null;
        }
    }

    public void putAll(CuckooObjectMap map)
    {
        ensureCapacity(map.size);
        Entry entry;
        for(Iterator iterator = map.entries().iterator(); iterator.hasNext(); put(entry.key, entry.value))
            entry = (Entry)iterator.next();

    }

    private void putResize(Object key, Object value)
    {
        int hashCode = key.hashCode();
        int index1 = hashCode & mask;
        Object key1 = keyTable[index1];
        if(key1 == null)
        {
            keyTable[index1] = key;
            valueTable[index1] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return;
        }
        int index2 = hash2(hashCode);
        Object key2 = keyTable[index2];
        if(key2 == null)
        {
            keyTable[index2] = key;
            valueTable[index2] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return;
        }
        int index3 = hash3(hashCode);
        Object key3 = keyTable[index3];
        if(key3 == null)
        {
            keyTable[index3] = key;
            valueTable[index3] = value;
            if(size++ >= threshold)
                resize(capacity << 1);
            return;
        }
        int index4 = -1;
        Object key4 = null;
        if(isBigTable)
        {
            index4 = hash4(hashCode);
            key4 = keyTable[index4];
            if(key4 == null)
            {
                keyTable[index4] = key;
                valueTable[index4] = value;
                if(size++ >= threshold)
                    resize(capacity << 1);
                return;
            }
        }
        push(key, value, index1, key1, index2, key2, index3, key3, index4, key4);
    }

    private void push(Object insertKey, Object insertValue, int index1, Object key1, int index2, Object key2, int index3, 
            Object key3, int index4, Object key4)
    {
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int mask = this.mask;
        boolean isBigTable = this.isBigTable;
        int i = 0;
        int pushIterations = this.pushIterations;
        int n = isBigTable ? 4 : 3;
        do
        {
            Object evictedKey;
            Object evictedValue;
            switch(random.nextInt(n))
            {
            case 0: // '\0'
                evictedKey = key1;
                evictedValue = valueTable[index1];
                keyTable[index1] = insertKey;
                valueTable[index1] = insertValue;
                break;

            case 1: // '\001'
                evictedKey = key2;
                evictedValue = valueTable[index2];
                keyTable[index2] = insertKey;
                valueTable[index2] = insertValue;
                break;

            case 2: // '\002'
                evictedKey = key3;
                evictedValue = valueTable[index3];
                keyTable[index3] = insertKey;
                valueTable[index3] = insertValue;
                break;

            default:
                evictedKey = key4;
                evictedValue = valueTable[index4];
                keyTable[index4] = insertKey;
                valueTable[index4] = insertValue;
                break;
            }
            int hashCode = evictedKey.hashCode();
            index1 = hashCode & mask;
            key1 = keyTable[index1];
            if(key1 == null)
            {
                keyTable[index1] = evictedKey;
                valueTable[index1] = evictedValue;
                if(size++ >= threshold)
                    resize(capacity << 1);
                return;
            }
            index2 = hash2(hashCode);
            key2 = keyTable[index2];
            if(key2 == null)
            {
                keyTable[index2] = evictedKey;
                valueTable[index2] = evictedValue;
                if(size++ >= threshold)
                    resize(capacity << 1);
                return;
            }
            index3 = hash3(hashCode);
            key3 = keyTable[index3];
            if(key3 == null)
            {
                keyTable[index3] = evictedKey;
                valueTable[index3] = evictedValue;
                if(size++ >= threshold)
                    resize(capacity << 1);
                return;
            }
            if(isBigTable)
            {
                index4 = hash4(hashCode);
                key4 = keyTable[index4];
                if(key4 == null)
                {
                    keyTable[index4] = evictedKey;
                    valueTable[index4] = evictedValue;
                    if(size++ >= threshold)
                        resize(capacity << 1);
                    return;
                }
            }
            if(++i != pushIterations)
            {
                insertKey = evictedKey;
                insertValue = evictedValue;
            } else
            {
                putStash(evictedKey, evictedValue);
                return;
            }
        } while(true);
    }

    private void putStash(Object key, Object value)
    {
        if(stashSize == stashCapacity)
        {
            resize(capacity << 1);
            put_internal(key, value);
            return;
        } else
        {
            int index = capacity + stashSize;
            keyTable[index] = key;
            valueTable[index] = value;
            stashSize++;
            size++;
            return;
        }
    }

    public Object get(Object key)
    {
        int hashCode = key.hashCode();
        int index = hashCode & mask;
        if(!key.equals(keyTable[index]))
        {
            index = hash2(hashCode);
            if(!key.equals(keyTable[index]))
            {
                index = hash3(hashCode);
                if(!key.equals(keyTable[index]))
                    if(isBigTable)
                    {
                        index = hash4(hashCode);
                        if(!key.equals(keyTable[index]))
                            return getStash(key);
                    } else
                    {
                        return getStash(key);
                    }
            }
        }
        return valueTable[index];
    }

    private Object getStash(Object key)
    {
        Object keyTable[] = this.keyTable;
        int i = capacity;
        for(int n = i + stashSize; i < n; i++)
            if(key.equals(keyTable[i]))
                return valueTable[i];

        return null;
    }

    public Object get(Object key, Object defaultValue)
    {
        int hashCode = key.hashCode();
        int index = hashCode & mask;
        if(!key.equals(keyTable[index]))
        {
            index = hash2(hashCode);
            if(!key.equals(keyTable[index]))
            {
                index = hash3(hashCode);
                if(!key.equals(keyTable[index]))
                    if(isBigTable)
                    {
                        index = hash4(hashCode);
                        if(!key.equals(keyTable[index]))
                            return getStash(key, defaultValue);
                    } else
                    {
                        return getStash(key, defaultValue);
                    }
            }
        }
        return valueTable[index];
    }

    private Object getStash(Object key, Object defaultValue)
    {
        Object keyTable[] = this.keyTable;
        int i = capacity;
        for(int n = i + stashSize; i < n; i++)
            if(key.equals(keyTable[i]))
                return valueTable[i];

        return defaultValue;
    }

    public Object remove(Object key)
    {
        int hashCode = key.hashCode();
        int index = hashCode & mask;
        if(key.equals(keyTable[index]))
        {
            keyTable[index] = null;
            Object oldValue = valueTable[index];
            valueTable[index] = null;
            size--;
            return oldValue;
        }
        index = hash2(hashCode);
        if(key.equals(keyTable[index]))
        {
            keyTable[index] = null;
            Object oldValue = valueTable[index];
            valueTable[index] = null;
            size--;
            return oldValue;
        }
        index = hash3(hashCode);
        if(key.equals(keyTable[index]))
        {
            keyTable[index] = null;
            Object oldValue = valueTable[index];
            valueTable[index] = null;
            size--;
            return oldValue;
        }
        if(isBigTable)
        {
            index = hash4(hashCode);
            if(key.equals(keyTable[index]))
            {
                keyTable[index] = null;
                Object oldValue = valueTable[index];
                valueTable[index] = null;
                size--;
                return oldValue;
            }
        }
        return removeStash(key);
    }

    Object removeStash(Object key)
    {
        Object keyTable[] = this.keyTable;
        int i = capacity;
        for(int n = i + stashSize; i < n; i++)
            if(key.equals(keyTable[i]))
            {
                Object oldValue = valueTable[i];
                removeStashIndex(i);
                size--;
                return oldValue;
            }

        return null;
    }

    void removeStashIndex(int index)
    {
        stashSize--;
        int lastIndex = capacity + stashSize;
        if(index < lastIndex)
        {
            keyTable[index] = keyTable[lastIndex];
            valueTable[index] = valueTable[lastIndex];
            valueTable[lastIndex] = null;
        } else
        {
            valueTable[index] = null;
        }
    }

    public void shrink(int maximumCapacity)
    {
        if(maximumCapacity < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("maximumCapacity must be >= 0: ").append(maximumCapacity).toString());
        if(size > maximumCapacity)
            maximumCapacity = size;
        if(capacity <= maximumCapacity)
        {
            return;
        } else
        {
            maximumCapacity = nextPowerOfTwo(maximumCapacity);
            resize(maximumCapacity);
            return;
        }
    }

    public void clear(int maximumCapacity)
    {
        if(capacity <= maximumCapacity)
        {
            clear();
            return;
        } else
        {
            size = 0;
            resize(maximumCapacity);
            return;
        }
    }

    public void clear()
    {
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        for(int i = capacity + stashSize; i-- > 0;)
        {
            keyTable[i] = null;
            valueTable[i] = null;
        }

        size = 0;
        stashSize = 0;
    }

    public boolean containsValue(Object value, boolean identity)
    {
label0:
        {
            Object valueTable[] = this.valueTable;
            if(value == null)
            {
                Object keyTable[] = this.keyTable;
                int i = capacity + stashSize;
                do
                    if(i-- <= 0)
                        break label0;
                while(keyTable[i] == null || valueTable[i] != null);
                return true;
            }
            int i;
            if(identity)
            {
                i = capacity + stashSize;
                do
                    if(i-- <= 0)
                        break label0;
                while(valueTable[i] != value);
                return true;
            }
            i = capacity + stashSize;
            do
                if(i-- <= 0)
                    break label0;
            while(!value.equals(valueTable[i]));
            return true;
        }
        return false;
    }

    public boolean containsKey(Object key)
    {
        int hashCode = key.hashCode();
        int index = hashCode & mask;
        if(!key.equals(keyTable[index]))
        {
            index = hash2(hashCode);
            if(!key.equals(keyTable[index]))
            {
                index = hash3(hashCode);
                if(!key.equals(keyTable[index]))
                    if(isBigTable)
                    {
                        index = hash4(hashCode);
                        if(!key.equals(keyTable[index]))
                            return containsKeyStash(key);
                    } else
                    {
                        return containsKeyStash(key);
                    }
            }
        }
        return true;
    }

    private boolean containsKeyStash(Object key)
    {
        Object keyTable[] = this.keyTable;
        int i = capacity;
        for(int n = i + stashSize; i < n; i++)
            if(key.equals(keyTable[i]))
                return true;

        return false;
    }

    public Object findKey(Object value, boolean identity)
    {
label0:
        {
            Object valueTable[] = this.valueTable;
            if(value == null)
            {
                Object keyTable[] = this.keyTable;
                int i = capacity + stashSize;
                do
                    if(i-- <= 0)
                        break label0;
                while(keyTable[i] == null || valueTable[i] != null);
                return keyTable[i];
            }
            int i;
            if(identity)
            {
                i = capacity + stashSize;
                do
                    if(i-- <= 0)
                        break label0;
                while(valueTable[i] != value);
                return this.keyTable[i];
            }
            i = capacity + stashSize;
            do
                if(i-- <= 0)
                    break label0;
            while(!value.equals(valueTable[i]));
            return this.keyTable[i];
        }
        return null;
    }

    public void ensureCapacity(int additionalCapacity)
    {
        int sizeNeeded = size + additionalCapacity;
        if(sizeNeeded >= threshold)
            resize(nextPowerOfTwo((int)((float)sizeNeeded / loadFactor)));
    }

    private void resize(int newSize)
    {
        int oldEndIndex = capacity + stashSize;
        capacity = newSize;
        threshold = (int)((float)newSize * loadFactor);
        mask = newSize - 1;
        hashShift = 31 - Integer.numberOfTrailingZeros(newSize);
        stashCapacity = Math.max(3, (int)Math.ceil(Math.log(newSize)) * 2);
        pushIterations = Math.max(Math.min(newSize, 8), (int)Math.sqrt(newSize) / 8);
        isBigTable = capacity >>> 16 != 0;
        Object oldKeyTable[] = keyTable;
        Object oldValueTable[] = valueTable;
        keyTable = new Object[newSize + stashCapacity];
        valueTable = new Object[newSize + stashCapacity];
        int oldSize = size;
        size = 0;
        stashSize = 0;
        if(oldSize > 0)
        {
            for(int i = 0; i < oldEndIndex; i++)
            {
                Object key = oldKeyTable[i];
                if(key != null)
                    putResize(key, oldValueTable[i]);
            }

        }
    }

    private int hash2(int h)
    {
        h *= 0xbe1f14b1;
        return (h ^ h >>> hashShift) & mask;
    }

    private int hash3(int h)
    {
        h *= 0xb4b82e39;
        return (h ^ h >>> hashShift) & mask;
    }

    private int hash4(int h)
    {
        h *= 0xced1c241;
        return (h ^ h >>> hashShift) & mask;
    }

    public String toString()
    {
        if(size == 0)
            return "{}";
        StringBuilder buffer = new StringBuilder(32);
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
                buffer.append(", ");
                buffer.append(key);
                buffer.append('=');
                buffer.append(valueTable[i]);
            }
        } while(true);
        buffer.append('}');
        return buffer.toString();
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

    private static final int PRIME2 = 0xbe1f14b1;
    private static final int PRIME3 = 0xb4b82e39;
    private static final int PRIME4 = 0xced1c241;
    static Random random = new Random();
    public int size;
    Object keyTable[];
    Object valueTable[];
    int capacity;
    int stashSize;
    private float loadFactor;
    private int hashShift;
    private int mask;
    private int threshold;
    private int stashCapacity;
    private int pushIterations;
    private boolean isBigTable;

}
