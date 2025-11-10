// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyIntMap.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

public abstract class KeyIntMap
{
    static class BaseEntry
    {

        final int _hash;
        final int _value;

        public BaseEntry(int hash, int value)
        {
            _hash = hash;
            _value = value;
        }
    }


    public KeyIntMap(int initialCapacity, float loadFactor)
    {
        if(initialCapacity < 0)
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalInitialCapacity", new Object[] {
                Integer.valueOf(initialCapacity)
            }));
        if(initialCapacity > 0x100000)
            initialCapacity = 0x100000;
        if(loadFactor <= 0.0F || Float.isNaN(loadFactor))
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalLoadFactor", new Object[] {
                Float.valueOf(loadFactor)
            }));
        if(initialCapacity != 16)
        {
            for(_capacity = 1; _capacity < initialCapacity; _capacity <<= 1);
            _loadFactor = loadFactor;
            _threshold = (int)((float)_capacity * _loadFactor);
        } else
        {
            _capacity = 16;
            _loadFactor = 0.75F;
            _threshold = 12;
        }
    }

    public KeyIntMap(int initialCapacity)
    {
        this(initialCapacity, 0.75F);
    }

    public KeyIntMap()
    {
        _capacity = 16;
        _loadFactor = 0.75F;
        _threshold = 12;
    }

    public final int size()
    {
        return _size + _readOnlyMapSize;
    }

    public abstract void clear();

    public abstract void setReadOnlyMap(KeyIntMap keyintmap, boolean flag);

    public static final int hashHash(int h)
    {
        h += ~(h << 9);
        h ^= h >>> 14;
        h += h << 4;
        h ^= h >>> 10;
        return h;
    }

    public static final int indexFor(int h, int length)
    {
        return h & length - 1;
    }

    public static final int NOT_PRESENT = -1;
    static final int DEFAULT_INITIAL_CAPACITY = 16;
    static final int MAXIMUM_CAPACITY = 0x100000;
    static final float DEFAULT_LOAD_FACTOR = 0.75F;
    int _readOnlyMapSize;
    int _size;
    int _capacity;
    int _threshold;
    final float _loadFactor;
}
