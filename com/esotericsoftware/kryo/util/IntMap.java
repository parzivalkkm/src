// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.KryoException;
import java.util.*;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            ObjectMap, IntArray

public class IntMap
    implements Iterable
{
    public static class Keys extends MapIterator
    {

        public int next()
        {
            if(!hasNext)
            {
                throw new NoSuchElementException();
            } else
            {
                int key = nextIndex != -1 ? map.keyTable[nextIndex] : 0;
                currentIndex = nextIndex;
                findNextIndex();
                return key;
            }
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

        public Keys(IntMap map)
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
                throw new NoSuchElementException();
            Object value;
            if(nextIndex == -1)
                value = map.zeroValue;
            else
                value = map.valueTable[nextIndex];
            currentIndex = nextIndex;
            findNextIndex();
            return value;
        }

        public Iterator iterator()
        {
            return this;
        }

        public ArrayList toList()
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

        public Values(IntMap map)
        {
            super(map);
        }
    }

    public static class Entries extends MapIterator
        implements Iterable, Iterator
    {

        public IntMap.Entry next()
        {
            if(!hasNext)
                throw new NoSuchElementException();
            if(!valid)
                throw new KryoException("#iterator() cannot be used nested.");
            int keyTable[] = map.keyTable;
            if(nextIndex == -1)
            {
                entry.key = 0;
                entry.value = map.zeroValue;
            } else
            {
                entry.key = keyTable[nextIndex];
                entry.value = map.valueTable[nextIndex];
            }
            currentIndex = nextIndex;
            findNextIndex();
            return entry;
        }

        public boolean hasNext()
        {
            if(!valid)
                throw new KryoException("#iterator() cannot be used nested.");
            else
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

        private final IntMap.Entry entry = new IntMap.Entry();

        public Entries(IntMap map)
        {
            super(map);
        }
    }

    private static class MapIterator
    {

        public void reset()
        {
            currentIndex = -2;
            nextIndex = -1;
            if(map.hasZeroValue)
                hasNext = true;
            else
                findNextIndex();
        }

        void findNextIndex()
        {
            int keyTable[] = map.keyTable;
            for(int n = keyTable.length; ++nextIndex < n;)
                if(keyTable[nextIndex] != 0)
                {
                    hasNext = true;
                    return;
                }

            hasNext = false;
        }

        public void remove()
        {
            int i = currentIndex;
            if(i == -1 && map.hasZeroValue)
            {
                map.hasZeroValue = false;
            } else
            {
                if(i < 0)
                    throw new IllegalStateException("next must be called before remove.");
                int keyTable[] = map.keyTable;
                Object valueTable[] = map.valueTable;
                int mask = map.mask;
                int key;
                for(int next = i + 1 & mask; (key = keyTable[next]) != 0; next = next + 1 & mask)
                {
                    int placement = map.place(key);
                    if((next - placement & mask) > (i - placement & mask))
                    {
                        keyTable[i] = key;
                        valueTable[i] = valueTable[next];
                        i = next;
                    }
                }

                keyTable[i] = 0;
                if(i != currentIndex)
                    nextIndex--;
            }
            currentIndex = -2;
            map.size--;
        }

        private static final int INDEX_ILLEGAL = -2;
        static final int INDEX_ZERO = -1;
        public boolean hasNext;
        final IntMap map;
        int nextIndex;
        int currentIndex;
        boolean valid;

        public MapIterator(IntMap map)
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

        public int key;
        public Object value;

        public Entry()
        {
        }
    }


    public IntMap()
    {
        this(51, 0.8F);
    }

    public IntMap(int initialCapacity)
    {
        this(initialCapacity, 0.8F);
    }

    public IntMap(int initialCapacity, float loadFactor)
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
            keyTable = new int[tableSize];
            valueTable = new Object[tableSize];
            return;
        }
    }

    public IntMap(IntMap map)
    {
        this((int)((float)map.keyTable.length * map.loadFactor), map.loadFactor);
        System.arraycopy(map.keyTable, 0, keyTable, 0, map.keyTable.length);
        System.arraycopy(((Object) (map.valueTable)), 0, ((Object) (valueTable)), 0, map.valueTable.length);
        size = map.size;
        zeroValue = map.zeroValue;
        hasZeroValue = map.hasZeroValue;
    }

    protected int place(int item)
    {
        return (int)((long)item * 0x9e3779b97f4a7c15L >>> shift);
    }

    private int locateKey(int key)
    {
        int keyTable[] = this.keyTable;
        int i = place(key);
        do
        {
            int other = keyTable[i];
            if(other == 0)
                return -(i + 1);
            if(other == key)
                return i;
            i = i + 1 & mask;
        } while(true);
    }

    public Object put(int key, Object value)
    {
        if(key == 0)
        {
            Object oldValue = zeroValue;
            zeroValue = value;
            if(!hasZeroValue)
            {
                hasZeroValue = true;
                size++;
            }
            return oldValue;
        }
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

    public void putAll(IntMap map)
    {
        ensureCapacity(map.size);
        if(map.hasZeroValue)
            put(0, map.zeroValue);
        int keyTable[] = map.keyTable;
        Object valueTable[] = map.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            int key = keyTable[i];
            if(key != 0)
                put(key, valueTable[i]);
        }

    }

    private void putResize(int key, Object value)
    {
        int keyTable[] = this.keyTable;
        int i = place(key);
        do
        {
            if(keyTable[i] == 0)
            {
                keyTable[i] = key;
                valueTable[i] = value;
                return;
            }
            i = i + 1 & mask;
        } while(true);
    }

    public Object get(int key)
    {
        if(key == 0)
            return hasZeroValue ? zeroValue : null;
        int i = place(key);
        do
        {
            int other = keyTable[i];
            if(other == 0)
                return null;
            if(other == key)
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    public Object get(int key, Object defaultValue)
    {
        if(key == 0)
            return hasZeroValue ? zeroValue : null;
        int i = place(key);
        do
        {
            int other = keyTable[i];
            if(other == 0)
                return defaultValue;
            if(other == key)
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    public Object remove(int key)
    {
        if(key == 0)
            if(!hasZeroValue)
            {
                return null;
            } else
            {
                hasZeroValue = false;
                Object oldValue = zeroValue;
                zeroValue = null;
                size--;
                return oldValue;
            }
        int i = locateKey(key);
        if(i < 0)
            return null;
        int keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        Object oldValue = valueTable[i];
        int mask = this.mask;
        for(int next = i + 1 & mask; (key = keyTable[next]) != 0; next = next + 1 & mask)
        {
            int placement = place(key);
            if((next - placement & mask) > (i - placement & mask))
            {
                keyTable[i] = key;
                valueTable[i] = valueTable[next];
                i = next;
            }
        }

        keyTable[i] = 0;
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
            hasZeroValue = false;
            zeroValue = null;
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
            Arrays.fill(keyTable, 0);
            Arrays.fill(valueTable, null);
            zeroValue = null;
            hasZeroValue = false;
            return;
        }
    }

    public boolean containsValue(Object value, boolean identity)
    {
        Object valueTable[] = this.valueTable;
        if(value == null)
        {
            if(hasZeroValue && zeroValue == null)
                return true;
            int keyTable[] = this.keyTable;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(keyTable[i] != 0 && valueTable[i] == null)
                    return true;

        } else
        if(identity)
        {
            if(value == zeroValue)
                return true;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(valueTable[i] == value)
                    return true;

        } else
        {
            if(hasZeroValue && value.equals(zeroValue))
                return true;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(value.equals(valueTable[i]))
                    return true;

        }
        return false;
    }

    public boolean containsKey(int key)
    {
        if(key == 0)
            return hasZeroValue;
        else
            return locateKey(key) >= 0;
    }

    public int findKey(Object value, boolean identity, int notFound)
    {
        Object valueTable[] = this.valueTable;
        if(value == null)
        {
            if(hasZeroValue && zeroValue == null)
                return 0;
            int keyTable[] = this.keyTable;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(keyTable[i] != 0 && valueTable[i] == null)
                    return keyTable[i];

        } else
        if(identity)
        {
            if(value == zeroValue)
                return 0;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(valueTable[i] == value)
                    return this.keyTable[i];

        } else
        {
            if(hasZeroValue && value.equals(zeroValue))
                return 0;
            for(int i = valueTable.length - 1; i >= 0; i--)
                if(value.equals(valueTable[i]))
                    return this.keyTable[i];

        }
        return notFound;
    }

    public void ensureCapacity(int additionalCapacity)
    {
        int tableSize = ObjectMap.tableSize(size + additionalCapacity, loadFactor);
        if(keyTable.length < tableSize)
            resize(tableSize);
    }

    private void resize(int newSize)
    {
        int oldCapacity = keyTable.length;
        threshold = (int)((float)newSize * loadFactor);
        mask = newSize - 1;
        shift = Long.numberOfLeadingZeros(mask);
        int oldKeyTable[] = keyTable;
        Object oldValueTable[] = valueTable;
        keyTable = new int[newSize];
        valueTable = new Object[newSize];
        if(size > 0)
        {
            for(int i = 0; i < oldCapacity; i++)
            {
                int key = oldKeyTable[i];
                if(key != 0)
                    putResize(key, oldValueTable[i]);
            }

        }
    }

    public int hashCode()
    {
        int h = size;
        if(hasZeroValue && zeroValue != null)
            h += zeroValue.hashCode();
        int keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            int key = keyTable[i];
            if(key == 0)
                continue;
            h += key * 31;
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
        if(!(obj instanceof IntMap))
            return false;
        IntMap other = (IntMap)obj;
        if(other.size != size)
            return false;
        if(other.hasZeroValue != hasZeroValue)
            return false;
        if(hasZeroValue)
            if(other.zeroValue == null)
            {
                if(zeroValue != null)
                    return false;
            } else
            if(!other.zeroValue.equals(zeroValue))
                return false;
        int keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            int key = keyTable[i];
            if(key == 0)
                continue;
            Object value = valueTable[i];
            if(value == null)
            {
                if(other.get(key, ObjectMap.dummy) != null)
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
        if(!(obj instanceof IntMap))
            return false;
        IntMap other = (IntMap)obj;
        if(other.size != size)
            return false;
        if(other.hasZeroValue != hasZeroValue)
            return false;
        if(hasZeroValue && zeroValue != other.zeroValue)
            return false;
        int keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            int key = keyTable[i];
            if(key != 0 && valueTable[i] != other.get(key, ObjectMap.dummy))
                return false;
        }

        return true;
    }

    public String toString()
    {
        if(size == 0)
            return "[]";
        StringBuilder buffer = new StringBuilder(32);
        buffer.append('[');
        int keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = keyTable.length;
        int key;
        if(hasZeroValue)
        {
            buffer.append("0=");
            buffer.append(zeroValue);
        } else
        {
            do
            {
                if(i-- <= 0)
                    break;
                key = keyTable[i];
                if(key == 0)
                    continue;
                buffer.append(key);
                buffer.append('=');
                buffer.append(valueTable[i]);
                break;
            } while(true);
        }
        do
        {
            if(i-- <= 0)
                break;
            key = keyTable[i];
            if(key != 0)
            {
                buffer.append(", ");
                buffer.append(key);
                buffer.append('=');
                buffer.append(valueTable[i]);
            }
        } while(true);
        buffer.append(']');
        return buffer.toString();
    }

    public Iterator iterator()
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

    public int size;
    int keyTable[];
    Object valueTable[];
    Object zeroValue;
    boolean hasZeroValue;
    private final float loadFactor;
    private int threshold;
    protected int shift;
    protected int mask;
}
