// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEnumSet.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSet, Iterables, Iterators, UnmodifiableIterator

final class ImmutableEnumSet extends ImmutableSet
{
    private static class EnumSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return new ImmutableEnumSet(_flddelegate.clone());
        }

        final EnumSet _flddelegate;
        private static final long serialVersionUID = 0L;

        EnumSerializedForm(EnumSet delegate)
        {
            _flddelegate = delegate;
        }
    }


    static ImmutableSet asImmutable(EnumSet set)
    {
        switch(set.size())
        {
        case 0: // '\0'
            return ImmutableSet.of();

        case 1: // '\001'
            return ImmutableSet.of(Iterables.getOnlyElement(set));
        }
        return new ImmutableEnumSet(set);
    }

    private ImmutableEnumSet(EnumSet delegate)
    {
        _flddelegate = delegate;
    }

    boolean isPartialView()
    {
        return false;
    }

    public UnmodifiableIterator iterator()
    {
        return Iterators.unmodifiableIterator(_flddelegate.iterator());
    }

    public int size()
    {
        return _flddelegate.size();
    }

    public boolean contains(Object object)
    {
        return _flddelegate.contains(object);
    }

    public boolean containsAll(Collection collection)
    {
        if(collection instanceof ImmutableEnumSet)
            collection = ((ImmutableEnumSet)collection)._flddelegate;
        return _flddelegate.containsAll(collection);
    }

    public boolean isEmpty()
    {
        return _flddelegate.isEmpty();
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof ImmutableEnumSet)
            object = ((ImmutableEnumSet)object)._flddelegate;
        return _flddelegate.equals(object);
    }

    boolean isHashCodeFast()
    {
        return true;
    }

    public int hashCode()
    {
        int result = hashCode;
        return result != 0 ? result : (hashCode = _flddelegate.hashCode());
    }

    public String toString()
    {
        return _flddelegate.toString();
    }

    Object writeReplace()
    {
        return new EnumSerializedForm(_flddelegate);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }


    private final transient EnumSet _flddelegate;
    private transient int hashCode;
}
