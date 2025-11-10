// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringArray.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            ValueArray, ValueArrayResourceException

public class StringArray extends ValueArray
{

    public StringArray(int initialCapacity, int maximumCapacity, boolean clear)
    {
        _array = new String[initialCapacity];
        _maximumCapacity = maximumCapacity;
        _clear = clear;
    }

    public StringArray()
    {
        this(10, 0x7fffffff, false);
    }

    public final void clear()
    {
        if(_clear)
        {
            for(int i = _readOnlyArraySize; i < _size; i++)
                _array[i] = null;

        }
        _size = _readOnlyArraySize;
    }

    public final String[] getArray()
    {
        if(_array == null)
        {
            return null;
        } else
        {
            String clonedArray[] = new String[_array.length];
            System.arraycopy(_array, 0, clonedArray, 0, _array.length);
            return clonedArray;
        }
    }

    public final void setReadOnlyArray(ValueArray readOnlyArray, boolean clear)
    {
        if(!(readOnlyArray instanceof StringArray))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyArray
            }));
        } else
        {
            setReadOnlyArray((StringArray)readOnlyArray, clear);
            return;
        }
    }

    public final void setReadOnlyArray(StringArray readOnlyArray, boolean clear)
    {
        if(readOnlyArray != null)
        {
            _readOnlyArray = readOnlyArray;
            _readOnlyArraySize = readOnlyArray.getSize();
            if(clear)
                clear();
            _array = getCompleteArray();
            _size = _readOnlyArraySize;
        }
    }

    public final String[] getCompleteArray()
    {
        if(_readOnlyArray == null)
        {
            return getArray();
        } else
        {
            String ra[] = _readOnlyArray.getCompleteArray();
            String a[] = new String[_readOnlyArraySize + _array.length];
            System.arraycopy(ra, 0, a, 0, _readOnlyArraySize);
            return a;
        }
    }

    public final String get(int i)
    {
        return _array[i];
    }

    public final int add(String s)
    {
        if(_size == _array.length)
            resize();
        _array[_size++] = s;
        return _size;
    }

    protected final void resize()
    {
        if(_size == _maximumCapacity)
            throw new ValueArrayResourceException(CommonResourceBundle.getInstance().getString("message.arrayMaxCapacity"));
        int newSize = (_size * 3) / 2 + 1;
        if(newSize > _maximumCapacity)
            newSize = _maximumCapacity;
        String newArray[] = new String[newSize];
        System.arraycopy(_array, 0, newArray, 0, _size);
        _array = newArray;
    }

    public String _array[];
    private StringArray _readOnlyArray;
    private boolean _clear;
}
