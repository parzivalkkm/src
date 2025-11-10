// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QualifiedNameArray.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.QualifiedName;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            ValueArray, ValueArrayResourceException

public class QualifiedNameArray extends ValueArray
{

    public QualifiedNameArray(int initialCapacity, int maximumCapacity)
    {
        _array = new QualifiedName[initialCapacity];
        _maximumCapacity = maximumCapacity;
    }

    public QualifiedNameArray()
    {
        this(10, 0x7fffffff);
    }

    public final void clear()
    {
        _size = _readOnlyArraySize;
    }

    public final QualifiedName[] getArray()
    {
        if(_array == null)
        {
            return null;
        } else
        {
            QualifiedName clonedArray[] = new QualifiedName[_array.length];
            System.arraycopy(_array, 0, clonedArray, 0, _array.length);
            return clonedArray;
        }
    }

    public final void setReadOnlyArray(ValueArray readOnlyArray, boolean clear)
    {
        if(!(readOnlyArray instanceof QualifiedNameArray))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyArray
            }));
        } else
        {
            setReadOnlyArray((QualifiedNameArray)readOnlyArray, clear);
            return;
        }
    }

    public final void setReadOnlyArray(QualifiedNameArray readOnlyArray, boolean clear)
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

    public final QualifiedName[] getCompleteArray()
    {
        if(_readOnlyArray == null)
        {
            return getArray();
        } else
        {
            QualifiedName ra[] = _readOnlyArray.getCompleteArray();
            QualifiedName a[] = new QualifiedName[_readOnlyArraySize + _array.length];
            System.arraycopy(ra, 0, a, 0, _readOnlyArraySize);
            return a;
        }
    }

    public final QualifiedName getNext()
    {
        return _size != _array.length ? _array[_size] : null;
    }

    public final void add(QualifiedName s)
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
        QualifiedName newArray[] = new QualifiedName[newSize];
        System.arraycopy(_array, 0, newArray, 0, _size);
        _array = newArray;
    }

    public QualifiedName _array[];
    private QualifiedNameArray _readOnlyArray;
}
