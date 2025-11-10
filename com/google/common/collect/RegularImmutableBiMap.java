// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableBiMap.java

package com.google.common.collect;

import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            ImmutableBiMap, ImmutableSet, RegularImmutableMap, BiMap

final class RegularImmutableBiMap extends ImmutableBiMap
{

    private RegularImmutableBiMap()
    {
        keyHashTable = null;
        alternatingKeysAndValues = new Object[0];
        keyOffset = 0;
        size = 0;
        inverse = this;
    }

    RegularImmutableBiMap(Object alternatingKeysAndValues[], int size)
    {
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.size = size;
        keyOffset = 0;
        int tableSize = size < 2 ? 0 : ImmutableSet.chooseTableSize(size);
        keyHashTable = RegularImmutableMap.createHashTable(alternatingKeysAndValues, size, tableSize, 0);
        int valueHashTable[] = RegularImmutableMap.createHashTable(alternatingKeysAndValues, size, tableSize, 1);
        inverse = new RegularImmutableBiMap(valueHashTable, alternatingKeysAndValues, size, this);
    }

    private RegularImmutableBiMap(int valueHashTable[], Object alternatingKeysAndValues[], int size, RegularImmutableBiMap inverse)
    {
        keyHashTable = valueHashTable;
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        keyOffset = 1;
        this.size = size;
        this.inverse = inverse;
    }

    public int size()
    {
        return size;
    }

    public ImmutableBiMap inverse()
    {
        return inverse;
    }

    public Object get(Object key)
    {
        return RegularImmutableMap.get(keyHashTable, alternatingKeysAndValues, size, keyOffset, key);
    }

    ImmutableSet createEntrySet()
    {
        return new RegularImmutableMap.EntrySet(this, alternatingKeysAndValues, keyOffset, size);
    }

    ImmutableSet createKeySet()
    {
        ImmutableList keyList = new RegularImmutableMap.KeysOrValuesAsList(alternatingKeysAndValues, keyOffset, size);
        return new RegularImmutableMap.KeySet(this, keyList);
    }

    boolean isPartialView()
    {
        return false;
    }

    public volatile BiMap inverse()
    {
        return inverse();
    }

    static final RegularImmutableBiMap EMPTY = new RegularImmutableBiMap();
    private final transient int keyHashTable[];
    final transient Object alternatingKeysAndValues[];
    private final transient int keyOffset;
    private final transient int size;
    private final transient RegularImmutableBiMap inverse;

}
