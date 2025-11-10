// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssociationMap.java

package com.sun.xml.bind.v2.runtime;

import java.util.*;

public final class AssociationMap
{
    static final class Entry
    {

        public Object element()
        {
            return element;
        }

        public Object inner()
        {
            return inner;
        }

        public Object outer()
        {
            return outer;
        }

        private Object element;
        private Object inner;
        private Object outer;







        Entry()
        {
        }
    }


    public AssociationMap()
    {
    }

    public void addInner(Object element, Object inner)
    {
        Entry e = (Entry)byElement.get(element);
        if(e != null)
        {
            if(e.inner != null)
                byPeer.remove(e.inner);
            e.inner = inner;
        } else
        {
            e = new Entry();
            e.element = element;
            e.inner = inner;
        }
        byElement.put(element, e);
        Entry old = (Entry)byPeer.put(inner, e);
        if(old != null)
        {
            if(old.outer != null)
                byPeer.remove(old.outer);
            if(old.element != null)
                byElement.remove(old.element);
        }
    }

    public void addOuter(Object element, Object outer)
    {
        Entry e = (Entry)byElement.get(element);
        if(e != null)
        {
            if(e.outer != null)
                byPeer.remove(e.outer);
            e.outer = outer;
        } else
        {
            e = new Entry();
            e.element = element;
            e.outer = outer;
        }
        byElement.put(element, e);
        Entry old = (Entry)byPeer.put(outer, e);
        if(old != null)
        {
            old.outer = null;
            if(old.inner == null)
                byElement.remove(old.element);
        }
    }

    public void addUsed(Object n)
    {
        usedNodes.add(n);
    }

    public Entry byElement(Object e)
    {
        return (Entry)byElement.get(e);
    }

    public Entry byPeer(Object o)
    {
        return (Entry)byPeer.get(o);
    }

    public Object getInnerPeer(Object element)
    {
        Entry e = byElement(element);
        if(e == null)
            return null;
        else
            return e.inner;
    }

    public Object getOuterPeer(Object element)
    {
        Entry e = byElement(element);
        if(e == null)
            return null;
        else
            return e.outer;
    }

    private final Map byElement = new IdentityHashMap();
    private final Map byPeer = new IdentityHashMap();
    private final Set usedNodes = new HashSet();
}
