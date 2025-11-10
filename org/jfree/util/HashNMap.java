// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashNMap.java

package org.jfree.util;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package org.jfree.util:
//            ObjectUtilities

public class HashNMap
    implements Serializable, Cloneable
{
    private static final class EmptyIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return false;
        }

        public Object next()
        {
            throw new NoSuchElementException("This iterator is empty.");
        }

        public void remove()
        {
            throw new UnsupportedOperationException("This iterator is empty, no remove supported.");
        }

        private EmptyIterator()
        {
        }

    }


    public HashNMap()
    {
        table = new HashMap();
    }

    protected List createList()
    {
        return new ArrayList();
    }

    public boolean put(Object key, Object val)
    {
        List v = (List)table.get(key);
        if(v == null)
        {
            List newList = createList();
            newList.add(val);
            table.put(key, newList);
            return true;
        } else
        {
            v.clear();
            return v.add(val);
        }
    }

    public boolean add(Object key, Object val)
    {
        List v = (List)table.get(key);
        if(v == null)
        {
            put(key, val);
            return true;
        } else
        {
            return v.add(val);
        }
    }

    public Object getFirst(Object key)
    {
        return get(key, 0);
    }

    public Object get(Object key, int n)
    {
        List v = (List)table.get(key);
        if(v == null)
            return null;
        else
            return v.get(n);
    }

    public Iterator getAll(Object key)
    {
        List v = (List)table.get(key);
        if(v == null)
            return EMPTY_ITERATOR;
        else
            return v.iterator();
    }

    public Iterator keys()
    {
        return table.keySet().iterator();
    }

    public Set keySet()
    {
        return table.keySet();
    }

    public boolean remove(Object key, Object value)
    {
        List v = (List)table.get(key);
        if(v == null)
            return false;
        if(!v.remove(value))
            return false;
        if(v.size() == 0)
            table.remove(key);
        return true;
    }

    public void removeAll(Object key)
    {
        table.remove(key);
    }

    public void clear()
    {
        table.clear();
    }

    public boolean containsKey(Object key)
    {
        return table.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        Iterator e = table.values().iterator();
        boolean found;
        List v;
        for(found = false; e.hasNext() && !found; found = v.contains(value))
            v = (List)e.next();

        return found;
    }

    public boolean containsValue(Object key, Object value)
    {
        List v = (List)table.get(key);
        if(v == null)
            return false;
        else
            return v.contains(value);
    }

    public boolean contains(Object value)
    {
        if(containsKey(value))
            return true;
        else
            return containsValue(value);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        HashNMap map = (HashNMap)super.clone();
        map.table = new HashMap();
        Iterator iterator = keys();
        do
        {
            if(!iterator.hasNext())
                break;
            Object key = iterator.next();
            List list = (List)map.table.get(key);
            if(list != null)
                map.table.put(key, ObjectUtilities.clone(list));
        } while(true);
        return map;
    }

    public Object[] toArray(Object key, Object data[])
    {
        if(key == null)
            throw new NullPointerException("Key must not be null.");
        List list = (List)table.get(key);
        if(list != null)
            return list.toArray(data);
        if(data.length > 0)
            data[0] = null;
        return data;
    }

    public Object[] toArray(Object key)
    {
        if(key == null)
            throw new NullPointerException("Key must not be null.");
        List list = (List)table.get(key);
        if(list != null)
            return list.toArray();
        else
            return EMPTY_ARRAY;
    }

    public int getValueCount(Object key)
    {
        if(key == null)
            throw new NullPointerException("Key must not be null.");
        List list = (List)table.get(key);
        if(list != null)
            return list.size();
        else
            return 0;
    }

    private static final long serialVersionUID = 0xf6b065689a716db6L;
    private static final Iterator EMPTY_ITERATOR = new EmptyIterator();
    private HashMap table;
    private static final Object EMPTY_ARRAY[] = new Object[0];

}
