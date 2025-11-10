// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEnumMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMap, Iterables, Iterators, Maps, 
//            UnmodifiableIterator

final class ImmutableEnumMap extends ImmutableMap.IteratorBasedImmutableMap
{
    private static class EnumSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return new ImmutableEnumMap(_flddelegate);
        }

        final EnumMap _flddelegate;
        private static final long serialVersionUID = 0L;

        EnumSerializedForm(EnumMap delegate)
        {
            _flddelegate = delegate;
        }
    }


    static ImmutableMap asImmutable(EnumMap map)
    {
        switch(map.size())
        {
        case 0: // '\0'
            return ImmutableMap.of();

        case 1: // '\001'
            java.util.Map.Entry entry = (java.util.Map.Entry)Iterables.getOnlyElement(map.entrySet());
            return ImmutableMap.of(entry.getKey(), entry.getValue());
        }
        return new ImmutableEnumMap(map);
    }

    private ImmutableEnumMap(EnumMap delegate)
    {
        _flddelegate = delegate;
        Preconditions.checkArgument(!delegate.isEmpty());
    }

    UnmodifiableIterator keyIterator()
    {
        return Iterators.unmodifiableIterator(_flddelegate.keySet().iterator());
    }

    public int size()
    {
        return _flddelegate.size();
    }

    public boolean containsKey(Object key)
    {
        return _flddelegate.containsKey(key);
    }

    public Object get(Object key)
    {
        return _flddelegate.get(key);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof ImmutableEnumMap)
            object = ((ImmutableEnumMap)object)._flddelegate;
        return _flddelegate.equals(object);
    }

    UnmodifiableIterator entryIterator()
    {
        return Maps.unmodifiableEntryIterator(_flddelegate.entrySet().iterator());
    }

    boolean isPartialView()
    {
        return false;
    }

    Object writeReplace()
    {
        return new EnumSerializedForm(_flddelegate);
    }


    private final transient EnumMap _flddelegate;
}
