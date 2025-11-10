// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringIntMap.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            KeyIntMap

public class StringIntMap extends KeyIntMap
{
    protected static class Entry extends KeyIntMap.BaseEntry
    {

        final String _key;
        Entry _next;

        public Entry(String key, int hash, int value, Entry next)
        {
            super(hash, value);
            _key = key;
            _next = next;
        }
    }


    public StringIntMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        _lastEntry = NULL_ENTRY;
        _table = new Entry[_capacity];
    }

    public StringIntMap(int initialCapacity)
    {
        this(initialCapacity, 0.75F);
    }

    public StringIntMap()
    {
        this(16, 0.75F);
    }

    public void clear()
    {
        for(int i = 0; i < _table.length; i++)
            _table[i] = null;

        _lastEntry = NULL_ENTRY;
        _size = 0;
        _index = _readOnlyMapSize;
        _totalCharacterCount = 0;
    }

    public void setReadOnlyMap(KeyIntMap readOnlyMap, boolean clear)
    {
        if(!(readOnlyMap instanceof StringIntMap))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyMap
            }));
        } else
        {
            setReadOnlyMap((StringIntMap)readOnlyMap, clear);
            return;
        }
    }

    public final void setReadOnlyMap(StringIntMap readOnlyMap, boolean clear)
    {
        _readOnlyMap = readOnlyMap;
        if(_readOnlyMap != null)
        {
            _readOnlyMapSize = _readOnlyMap.size();
            _index = _size + _readOnlyMapSize;
            if(clear)
                clear();
        } else
        {
            _readOnlyMapSize = 0;
            _index = _size;
        }
    }

    public final int getNextIndex()
    {
        return _index++;
    }

    public final int getIndex()
    {
        return _index;
    }

    public final int obtainIndex(String key)
    {
        int hash = hashHash(key.hashCode());
        if(_readOnlyMap != null)
        {
            int index = _readOnlyMap.get(key, hash);
            if(index != -1)
                return index;
        }
        int tableIndex = indexFor(hash, _table.length);
        for(Entry e = _table[tableIndex]; e != null; e = e._next)
            if(e._hash == hash && eq(key, e._key))
                return e._value;

        addEntry(key, hash, tableIndex);
        return -1;
    }

    public final void add(String key)
    {
        int hash = hashHash(key.hashCode());
        int tableIndex = indexFor(hash, _table.length);
        addEntry(key, hash, tableIndex);
    }

    public final int get(String key)
    {
        if(key == _lastEntry._key)
            return _lastEntry._value;
        else
            return get(key, hashHash(key.hashCode()));
    }

    public final int getTotalCharacterCount()
    {
        return _totalCharacterCount;
    }

    private final int get(String key, int hash)
    {
        if(_readOnlyMap != null)
        {
            int i = _readOnlyMap.get(key, hash);
            if(i != -1)
                return i;
        }
        int tableIndex = indexFor(hash, _table.length);
        for(Entry e = _table[tableIndex]; e != null; e = e._next)
            if(e._hash == hash && eq(key, e._key))
            {
                _lastEntry = e;
                return e._value;
            }

        return -1;
    }

    private final void addEntry(String key, int hash, int bucketIndex)
    {
        Entry e = _table[bucketIndex];
        _table[bucketIndex] = new Entry(key, hash, _index++, e);
        _totalCharacterCount += key.length();
        if(_size++ >= _threshold)
            resize(2 * _table.length);
    }

    protected final void resize(int newCapacity)
    {
        _capacity = newCapacity;
        Entry oldTable[] = _table;
        int oldCapacity = oldTable.length;
        if(oldCapacity == 0x100000)
        {
            _threshold = 0x7fffffff;
            return;
        } else
        {
            Entry newTable[] = new Entry[_capacity];
            transfer(newTable);
            _table = newTable;
            _threshold = (int)((float)_capacity * _loadFactor);
            return;
        }
    }

    private final void transfer(Entry newTable[])
    {
        Entry src[] = _table;
        int newCapacity = newTable.length;
        for(int j = 0; j < src.length; j++)
        {
            Entry e = src[j];
            if(e == null)
                continue;
            src[j] = null;
            do
            {
                Entry next = e._next;
                int i = indexFor(e._hash, newCapacity);
                e._next = newTable[i];
                newTable[i] = e;
                e = next;
            } while(e != null);
        }

    }

    private final boolean eq(String x, String y)
    {
        return x == y || x.equals(y);
    }

    protected static final Entry NULL_ENTRY = new Entry(null, 0, -1, null);
    protected StringIntMap _readOnlyMap;
    protected Entry _lastEntry;
    protected Entry _table[];
    protected int _index;
    protected int _totalCharacterCount;

}
