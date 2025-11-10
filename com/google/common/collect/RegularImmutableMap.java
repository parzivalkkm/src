// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMap, CollectPreconditions, ImmutableSet, Hashing, 
//            ImmutableCollection, ImmutableList, UnmodifiableIterator

final class RegularImmutableMap extends ImmutableMap
{
    static final class KeySet extends ImmutableSet
    {

        public UnmodifiableIterator iterator()
        {
            return asList().iterator();
        }

        int copyIntoArray(Object dst[], int offset)
        {
            return asList().copyIntoArray(dst, offset);
        }

        public ImmutableList asList()
        {
            return list;
        }

        public boolean contains(Object object)
        {
            return map.get(object) != null;
        }

        boolean isPartialView()
        {
            return true;
        }

        public int size()
        {
            return map.size();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableMap map;
        private final transient ImmutableList list;

        KeySet(ImmutableMap map, ImmutableList list)
        {
            this.map = map;
            this.list = list;
        }
    }

    static final class KeysOrValuesAsList extends ImmutableList
    {

        public Object get(int index)
        {
            Preconditions.checkElementIndex(index, size);
            return alternatingKeysAndValues[2 * index + offset];
        }

        boolean isPartialView()
        {
            return true;
        }

        public int size()
        {
            return size;
        }

        private final transient Object alternatingKeysAndValues[];
        private final transient int offset;
        private final transient int size;

        KeysOrValuesAsList(Object alternatingKeysAndValues[], int offset, int size)
        {
            this.alternatingKeysAndValues = alternatingKeysAndValues;
            this.offset = offset;
            this.size = size;
        }
    }

    static class EntrySet extends ImmutableSet
    {

        public UnmodifiableIterator iterator()
        {
            return asList().iterator();
        }

        int copyIntoArray(Object dst[], int offset)
        {
            return asList().copyIntoArray(dst, offset);
        }

        ImmutableList createAsList()
        {
            return new ImmutableList() {

                public java.util.Map.Entry get(int index)
                {
                    Preconditions.checkElementIndex(index, EntrySet.this.size);
                    Object key = alternatingKeysAndValues[2 * index + keyOffset];
                    Object value = alternatingKeysAndValues[2 * index + (keyOffset ^ 1)];
                    return new java.util.AbstractMap.SimpleImmutableEntry(key, value);
                }

                public int size()
                {
                    return EntrySet.this.size;
                }

                public boolean isPartialView()
                {
                    return true;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final EntrySet this$0;

                
                {
                    this.this$0 = EntrySet.this;
                    super();
                }
            }
;
        }

        public boolean contains(Object object)
        {
            if(object instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)object;
                Object k = entry.getKey();
                Object v = entry.getValue();
                return v != null && v.equals(map.get(k));
            } else
            {
                return false;
            }
        }

        boolean isPartialView()
        {
            return true;
        }

        public int size()
        {
            return size;
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableMap map;
        private final transient Object alternatingKeysAndValues[];
        private final transient int keyOffset;
        private final transient int size;




        EntrySet(ImmutableMap map, Object alternatingKeysAndValues[], int keyOffset, int size)
        {
            this.map = map;
            this.alternatingKeysAndValues = alternatingKeysAndValues;
            this.keyOffset = keyOffset;
            this.size = size;
        }
    }


    static RegularImmutableMap create(int n, Object alternatingKeysAndValues[])
    {
        if(n == 0)
            return (RegularImmutableMap)EMPTY;
        if(n == 1)
        {
            CollectPreconditions.checkEntryNotNull(alternatingKeysAndValues[0], alternatingKeysAndValues[1]);
            return new RegularImmutableMap(null, alternatingKeysAndValues, 1);
        } else
        {
            Preconditions.checkPositionIndex(n, alternatingKeysAndValues.length >> 1);
            int tableSize = ImmutableSet.chooseTableSize(n);
            int hashTable[] = createHashTable(alternatingKeysAndValues, n, tableSize, 0);
            return new RegularImmutableMap(hashTable, alternatingKeysAndValues, n);
        }
    }

    static int[] createHashTable(Object alternatingKeysAndValues[], int n, int tableSize, int keyOffset)
    {
        if(n == 1)
        {
            CollectPreconditions.checkEntryNotNull(alternatingKeysAndValues[keyOffset], alternatingKeysAndValues[keyOffset ^ 1]);
            return null;
        }
        int mask = tableSize - 1;
        int hashTable[] = new int[tableSize];
        Arrays.fill(hashTable, -1);
label0:
        for(int i = 0; i < n; i++)
        {
            Object key = alternatingKeysAndValues[2 * i + keyOffset];
            Object value = alternatingKeysAndValues[2 * i + (keyOffset ^ 1)];
            CollectPreconditions.checkEntryNotNull(key, value);
            int h = Hashing.smear(key.hashCode());
            do
            {
                h &= mask;
                int previous = hashTable[h];
                if(previous == -1)
                {
                    hashTable[h] = 2 * i + keyOffset;
                    continue label0;
                }
                if(alternatingKeysAndValues[previous].equals(key))
                    throw new IllegalArgumentException((new StringBuilder()).append("Multiple entries with same key: ").append(key).append("=").append(value).append(" and ").append(alternatingKeysAndValues[previous]).append("=").append(alternatingKeysAndValues[previous ^ 1]).toString());
                h++;
            } while(true);
        }

        return hashTable;
    }

    private RegularImmutableMap(int hashTable[], Object alternatingKeysAndValues[], int size)
    {
        this.hashTable = hashTable;
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.size = size;
    }

    public int size()
    {
        return size;
    }

    public Object get(Object key)
    {
        return get(hashTable, alternatingKeysAndValues, size, 0, key);
    }

    static Object get(int hashTable[], Object alternatingKeysAndValues[], int size, int keyOffset, Object key)
    {
        if(key == null)
            return null;
        if(size == 1)
            return alternatingKeysAndValues[keyOffset].equals(key) ? alternatingKeysAndValues[keyOffset ^ 1] : null;
        if(hashTable == null)
            return null;
        int mask = hashTable.length - 1;
        int h = Hashing.smear(key.hashCode());
        do
        {
            h &= mask;
            int index = hashTable[h];
            if(index == -1)
                return null;
            if(alternatingKeysAndValues[index].equals(key))
                return alternatingKeysAndValues[index ^ 1];
            h++;
        } while(true);
    }

    ImmutableSet createEntrySet()
    {
        return new EntrySet(this, alternatingKeysAndValues, 0, size);
    }

    ImmutableSet createKeySet()
    {
        ImmutableList keyList = new KeysOrValuesAsList(alternatingKeysAndValues, 0, size);
        return new KeySet(this, keyList);
    }

    ImmutableCollection createValues()
    {
        return new KeysOrValuesAsList(alternatingKeysAndValues, 1, size);
    }

    boolean isPartialView()
    {
        return false;
    }

    private static final int ABSENT = -1;
    static final ImmutableMap EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private final transient int hashTable[];
    final transient Object alternatingKeysAndValues[];
    private final transient int size;
    private static final long serialVersionUID = 0L;

}
