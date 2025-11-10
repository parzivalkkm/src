// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakConcurrentHashSet.java

package soot.jimple.infoflow.collect;

import com.google.common.collect.MapMaker;
import java.util.*;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package soot.jimple.infoflow.collect:
//            ConcurrentHashSet

public class WeakConcurrentHashSet extends AbstractSet
{

    public WeakConcurrentHashSet()
    {
        _flddelegate = (new MapMaker()).weakKeys().concurrencyLevel(Runtime.getRuntime().availableProcessors()).makeMap();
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
        return _flddelegate.hashCode();
    }

    public boolean equals(Object obj)
    {
        return (obj instanceof ConcurrentHashSet) && _flddelegate.equals(obj);
    }

    public String toString()
    {
        return _flddelegate.keySet().toString();
    }

    protected ConcurrentMap _flddelegate;
}
