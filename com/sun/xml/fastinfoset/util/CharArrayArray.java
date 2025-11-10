// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharArrayArray.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            ValueArray, CharArray, ValueArrayResourceException

public class CharArrayArray extends ValueArray
{

    public CharArrayArray(int initialCapacity, int maximumCapacity)
    {
        _array = new CharArray[initialCapacity];
        _maximumCapacity = maximumCapacity;
    }

    public CharArrayArray()
    {
        this(10, 0x7fffffff);
    }

    public final void clear()
    {
        for(int i = 0; i < _size; i++)
            _array[i] = null;

        _size = 0;
    }

    public final CharArray[] getArray()
    {
        if(_array == null)
        {
            return null;
        } else
        {
            CharArray clonedArray[] = new CharArray[_array.length];
            System.arraycopy(_array, 0, clonedArray, 0, _array.length);
            return clonedArray;
        }
    }

    public final void setReadOnlyArray(ValueArray readOnlyArray, boolean clear)
    {
        if(!(readOnlyArray instanceof CharArrayArray))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyArray
            }));
        } else
        {
            setReadOnlyArray((CharArrayArray)readOnlyArray, clear);
            return;
        }
    }

    public final void setReadOnlyArray(CharArrayArray readOnlyArray, boolean clear)
    {
        if(readOnlyArray != null)
        {
            _readOnlyArray = readOnlyArray;
            _readOnlyArraySize = readOnlyArray.getSize();
            if(clear)
                clear();
        }
    }

    public final CharArray get(int i)
    {
        if(_readOnlyArray == null)
            return _array[i];
        if(i < _readOnlyArraySize)
            return _readOnlyArray.get(i);
        else
            return _array[i - _readOnlyArraySize];
    }

    public final void add(CharArray s)
    {
        if(_size == _array.length)
            resize();
        _array[_size++] = s;
    }

    protected final void resize()
    {
        if(_size == _maximumCapacity)
            throw new ValueArrayResourceException(CommonResourceBundle.getInstance().getString("message.arrayMaxCapacity"));
        int newSize = (_size * 3) / 2 + 1;
        if(newSize > _maximumCapacity)
            newSize = _maximumCapacity;
        CharArray newArray[] = new CharArray[newSize];
        System.arraycopy(_array, 0, newArray, 0, _size);
        _array = newArray;
    }

    private CharArray _array[];
    private CharArrayArray _readOnlyArray;
}
