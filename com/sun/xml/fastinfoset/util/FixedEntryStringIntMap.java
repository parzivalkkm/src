// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedEntryStringIntMap.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            StringIntMap, KeyIntMap

public class FixedEntryStringIntMap extends StringIntMap
{

    public FixedEntryStringIntMap(String fixedEntry, int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        int hash = hashHash(fixedEntry.hashCode());
        int tableIndex = indexFor(hash, _table.length);
        _table[tableIndex] = _fixedEntry = new StringIntMap.Entry(fixedEntry, hash, _index++, null);
        if(_size++ >= _threshold)
            resize(2 * _table.length);
    }

    public FixedEntryStringIntMap(String fixedEntry, int initialCapacity)
    {
        this(fixedEntry, initialCapacity, 0.75F);
    }

    public FixedEntryStringIntMap(String fixedEntry)
    {
        this(fixedEntry, 16, 0.75F);
    }

    public final void clear()
    {
        for(int i = 0; i < _table.length; i++)
            _table[i] = null;

        _lastEntry = NULL_ENTRY;
        if(_fixedEntry != null)
        {
            int tableIndex = indexFor(_fixedEntry._hash, _table.length);
            _table[tableIndex] = _fixedEntry;
            _fixedEntry._next = null;
            _size = 1;
            _index = _readOnlyMapSize + 1;
        } else
        {
            _size = 0;
            _index = _readOnlyMapSize;
        }
    }

    public final void setReadOnlyMap(KeyIntMap readOnlyMap, boolean clear)
    {
        if(!(readOnlyMap instanceof FixedEntryStringIntMap))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyMap
            }));
        } else
        {
            setReadOnlyMap((FixedEntryStringIntMap)readOnlyMap, clear);
            return;
        }
    }

    public final void setReadOnlyMap(FixedEntryStringIntMap readOnlyMap, boolean clear)
    {
        _readOnlyMap = readOnlyMap;
        if(_readOnlyMap != null)
        {
            readOnlyMap.removeFixedEntry();
            _readOnlyMapSize = readOnlyMap.size();
            _index = _readOnlyMapSize + _size;
            if(clear)
                clear();
        } else
        {
            _readOnlyMapSize = 0;
        }
    }

    private final void removeFixedEntry()
    {
        if(_fixedEntry != null)
        {
            int tableIndex = indexFor(_fixedEntry._hash, _table.length);
            StringIntMap.Entry firstEntry = _table[tableIndex];
            if(firstEntry == _fixedEntry)
            {
                _table[tableIndex] = _fixedEntry._next;
            } else
            {
                StringIntMap.Entry previousEntry;
                for(previousEntry = firstEntry; previousEntry._next != _fixedEntry; previousEntry = previousEntry._next);
                previousEntry._next = _fixedEntry._next;
            }
            _fixedEntry = null;
            _size--;
        }
    }

    private StringIntMap.Entry _fixedEntry;
}
