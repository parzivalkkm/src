// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityHashSet.java

package soot.util;

import java.util.*;

/**
 * @deprecated Class IdentityHashSet is deprecated
 */

public class IdentityHashSet extends AbstractSet
    implements Set
{

    public IdentityHashSet()
    {
        _flddelegate = new IdentityHashMap();
    }

    public IdentityHashSet(Collection original)
    {
        _flddelegate = new IdentityHashMap();
        addAll(original);
    }

    public int size()
    {
        return _flddelegate.size();
    }

    public boolean contains(Object o)
    {
        return _flddelegate.containsKey(o);
    }

    public Iterator iterator()
    {
        return _flddelegate.keySet().iterator();
    }

    public boolean add(Object o)
    {
        return _flddelegate.put(o, o) == null;
    }

    public boolean remove(Object o)
    {
        return _flddelegate.remove(o) != null;
    }

    public void clear()
    {
        _flddelegate.entrySet().clear();
    }

    public int hashCode()
    {
        int PRIME = 31;
        int result = 1;
        result = 31 * result + (_flddelegate != null ? _flddelegate.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        IdentityHashSet other = (IdentityHashSet)obj;
        if(_flddelegate == null)
        {
            if(other._flddelegate != null)
                return false;
        } else
        if(!_flddelegate.equals(other._flddelegate))
            return false;
        return true;
    }

    public String toString()
    {
        return _flddelegate.keySet().toString();
    }

    protected IdentityHashMap _flddelegate;
}
