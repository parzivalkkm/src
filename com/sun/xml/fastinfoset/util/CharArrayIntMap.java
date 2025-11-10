// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharArrayIntMap.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            KeyIntMap, CharArray

public class CharArrayIntMap extends KeyIntMap
{
    static class Entry extends KeyIntMap.BaseEntry
    {

        public final boolean equalsCharArray(char ch[], int start, int length)
        {
            if(_length == length)
            {
                int n = _length;
                int i = _start;
                int j = start;
                while(n-- != 0) 
                    if(_ch[i++] != ch[j++])
                        return false;
                return true;
            } else
            {
                return false;
            }
        }

        final char _ch[];
        final int _start;
        final int _length;
        Entry _next;

        public Entry(char ch[], int start, int length, int hash, int value, Entry next)
        {
            super(hash, value);
            _ch = ch;
            _start = start;
            _length = length;
            _next = next;
        }
    }


    public CharArrayIntMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        _table = new Entry[_capacity];
    }

    public CharArrayIntMap(int initialCapacity)
    {
        this(initialCapacity, 0.75F);
    }

    public CharArrayIntMap()
    {
        this(16, 0.75F);
    }

    public final void clear()
    {
        for(int i = 0; i < _table.length; i++)
            _table[i] = null;

        _size = 0;
        _totalCharacterCount = 0;
    }

    public final void setReadOnlyMap(KeyIntMap readOnlyMap, boolean clear)
    {
        if(!(readOnlyMap instanceof CharArrayIntMap))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyMap
            }));
        } else
        {
            setReadOnlyMap((CharArrayIntMap)readOnlyMap, clear);
            return;
        }
    }

    public final void setReadOnlyMap(CharArrayIntMap readOnlyMap, boolean clear)
    {
        _readOnlyMap = readOnlyMap;
        if(_readOnlyMap != null)
        {
            _readOnlyMapSize = _readOnlyMap.size();
            if(clear)
                clear();
        } else
        {
            _readOnlyMapSize = 0;
        }
    }

    public final int get(char ch[], int start, int length)
    {
        int hash = hashHash(CharArray.hashCode(ch, start, length));
        return get(ch, start, length, hash);
    }

    public final int obtainIndex(char ch[], int start, int length, boolean clone)
    {
        int hash = hashHash(CharArray.hashCode(ch, start, length));
        if(_readOnlyMap != null)
        {
            int index = _readOnlyMap.get(ch, start, length, hash);
            if(index != -1)
                return index;
        }
        int tableIndex = indexFor(hash, _table.length);
        for(Entry e = _table[tableIndex]; e != null; e = e._next)
            if(e._hash == hash && e.equalsCharArray(ch, start, length))
                return e._value;

        if(clone)
        {
            char chClone[] = new char[length];
            System.arraycopy(ch, start, chClone, 0, length);
            ch = chClone;
            start = 0;
        }
        addEntry(ch, start, length, hash, _size + _readOnlyMapSize, tableIndex);
        return -1;
    }

    public final int getTotalCharacterCount()
    {
        return _totalCharacterCount;
    }

    private final int get(char ch[], int start, int length, int hash)
    {
        if(_readOnlyMap != null)
        {
            int i = _readOnlyMap.get(ch, start, length, hash);
            if(i != -1)
                return i;
        }
        int tableIndex = indexFor(hash, _table.length);
        for(Entry e = _table[tableIndex]; e != null; e = e._next)
            if(e._hash == hash && e.equalsCharArray(ch, start, length))
                return e._value;

        return -1;
    }

    private final void addEntry(char ch[], int start, int length, int hash, int value, int bucketIndex)
    {
        Entry e = _table[bucketIndex];
        _table[bucketIndex] = new Entry(ch, start, length, hash, value, e);
        _totalCharacterCount += length;
        if(_size++ >= _threshold)
            resize(2 * _table.length);
    }

    private final void resize(int newCapacity)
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

    private CharArrayIntMap _readOnlyMap;
    protected int _totalCharacterCount;
    private Entry _table[];
}
