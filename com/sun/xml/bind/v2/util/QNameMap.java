// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QNameMap.java

package com.sun.xml.bind.v2.util;

import com.sun.xml.bind.v2.runtime.Name;
import java.util.*;
import javax.xml.namespace.QName;

public final class QNameMap
{
    private class EntrySet extends AbstractSet
    {

        public Iterator iterator()
        {
            return newEntryIterator();
        }

        public boolean contains(Object o)
        {
            if(!(o instanceof QNameMap.Entry))
            {
                return false;
            } else
            {
                QNameMap.Entry e = (QNameMap.Entry)o;
                QNameMap.Entry candidate = getEntry(e.nsUri, e.localName);
                return candidate != null && candidate.equals(e);
            }
        }

        public boolean remove(Object o)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return QNameMap.this.size;
        }

        final QNameMap this$0;

        private EntrySet()
        {
            this$0 = QNameMap.this;
            super();
        }

    }

    private class EntryIterator extends HashIterator
    {

        public QNameMap.Entry next()
        {
            return nextEntry();
        }

        public volatile Object next()
        {
            return next();
        }

        final QNameMap this$0;

        private EntryIterator()
        {
            this$0 = QNameMap.this;
            super();
        }

    }

    public static final class Entry
    {

        public QName createQName()
        {
            return new QName(nsUri, localName);
        }

        public Object getValue()
        {
            return value;
        }

        public Object setValue(Object newValue)
        {
            Object oldValue = value;
            value = newValue;
            return oldValue;
        }

        public boolean equals(Object o)
        {
            if(!(o instanceof Entry))
                return false;
            Entry e = (Entry)o;
            String k1 = nsUri;
            String k2 = e.nsUri;
            String k3 = localName;
            String k4 = e.localName;
            if(k1 == k2 || k1 != null && k1.equals(k2) && (k3 == k4 || k3 != null && k3.equals(k4)))
            {
                Object v1 = getValue();
                Object v2 = e.getValue();
                if(v1 == v2 || v1 != null && v1.equals(v2))
                    return true;
            }
            return false;
        }

        public int hashCode()
        {
            return localName.hashCode() ^ (value != null ? value.hashCode() : 0);
        }

        public String toString()
        {
            return (new StringBuilder()).append('"').append(nsUri).append("\",\"").append(localName).append("\"=").append(getValue()).toString();
        }

        public final String nsUri;
        public final String localName;
        Object value;
        final int hash;
        Entry next;

        Entry(int h, String nsUri, String localName, Object v, Entry n)
        {
            value = v;
            next = n;
            this.nsUri = nsUri;
            this.localName = localName;
            hash = h;
        }
    }

    private abstract class HashIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return next != null;
        }

        QNameMap.Entry nextEntry()
        {
            QNameMap.Entry e = next;
            if(e == null)
                throw new NoSuchElementException();
            QNameMap.Entry n = e.next;
            QNameMap.Entry t[] = table;
            int i;
            for(i = index; n == null && i > 0; n = t[--i]);
            index = i;
            next = n;
            return e;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        QNameMap.Entry next;
        int index;
        final QNameMap this$0;

        HashIterator()
        {
            this$0 = QNameMap.this;
            super();
            QNameMap.Entry t[] = table;
            int i = t.length;
            QNameMap.Entry n = null;
            if(size != 0)
                while(i > 0 && (n = t[--i]) == null) ;
            next = n;
            index = i;
        }
    }


    public QNameMap()
    {
        table = new Entry[16];
        entrySet = null;
        threshold = 12;
        table = new Entry[16];
    }

    public void put(String namespaceUri, String localname, Object value)
    {
        if(!$assertionsDisabled && localname == null)
            throw new AssertionError();
        if(!$assertionsDisabled && namespaceUri == null)
            throw new AssertionError();
        if(!$assertionsDisabled && localname != localname.intern())
            throw new AssertionError();
        if(!$assertionsDisabled && namespaceUri != namespaceUri.intern())
            throw new AssertionError();
        int hash = hash(localname);
        int i = indexFor(hash, table.length);
        for(Entry e = table[i]; e != null; e = e.next)
            if(e.hash == hash && localname == e.localName && namespaceUri == e.nsUri)
            {
                e.value = value;
                return;
            }

        addEntry(hash, namespaceUri, localname, value, i);
    }

    public void put(QName name, Object value)
    {
        put(name.getNamespaceURI(), name.getLocalPart(), value);
    }

    public void put(Name name, Object value)
    {
        put(name.nsUri, name.localName, value);
    }

    public Object get(String nsUri, String localPart)
    {
        Entry e = getEntry(nsUri, localPart);
        if(e == null)
            return null;
        else
            return e.value;
    }

    public Object get(QName name)
    {
        return get(name.getNamespaceURI(), name.getLocalPart());
    }

    public int size()
    {
        return size;
    }

    public QNameMap putAll(QNameMap map)
    {
        int numKeysToBeAdded = map.size();
        if(numKeysToBeAdded == 0)
            return this;
        if(numKeysToBeAdded > threshold)
        {
            int targetCapacity = numKeysToBeAdded;
            if(targetCapacity > 0x40000000)
                targetCapacity = 0x40000000;
            int newCapacity;
            for(newCapacity = table.length; newCapacity < targetCapacity; newCapacity <<= 1);
            if(newCapacity > table.length)
                resize(newCapacity);
        }
        Entry e;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); put(e.nsUri, e.localName, e.getValue()))
            e = (Entry)iterator.next();

        return this;
    }

    private static int hash(String x)
    {
        int h = x.hashCode();
        h += ~(h << 9);
        h ^= h >>> 14;
        h += h << 4;
        h ^= h >>> 10;
        return h;
    }

    private static int indexFor(int h, int length)
    {
        return h & length - 1;
    }

    private void addEntry(int hash, String nsUri, String localName, Object value, int bucketIndex)
    {
        Entry e = table[bucketIndex];
        table[bucketIndex] = new Entry(hash, nsUri, localName, value, e);
        if(size++ >= threshold)
            resize(2 * table.length);
    }

    private void resize(int newCapacity)
    {
        Entry oldTable[] = table;
        int oldCapacity = oldTable.length;
        if(oldCapacity == 0x40000000)
        {
            threshold = 0x7fffffff;
            return;
        } else
        {
            Entry newTable[] = new Entry[newCapacity];
            transfer(newTable);
            table = newTable;
            threshold = newCapacity;
            return;
        }
    }

    private void transfer(Entry newTable[])
    {
        Entry src[] = table;
        int newCapacity = newTable.length;
        for(int j = 0; j < src.length; j++)
        {
            Entry e = src[j];
            if(e == null)
                continue;
            src[j] = null;
            do
            {
                Entry next = e.next;
                int i = indexFor(e.hash, newCapacity);
                e.next = newTable[i];
                newTable[i] = e;
                e = next;
            } while(e != null);
        }

    }

    public Entry getOne()
    {
        Entry aentry[] = table;
        int i = aentry.length;
        for(int j = 0; j < i; j++)
        {
            Entry e = aentry[j];
            if(e != null)
                return e;
        }

        return null;
    }

    public Collection keySet()
    {
        Set r = new HashSet();
        Entry e;
        for(Iterator iterator = entrySet().iterator(); iterator.hasNext(); r.add(e.createQName()))
            e = (Entry)iterator.next();

        return r;
    }

    public boolean containsKey(String nsUri, String localName)
    {
        return getEntry(nsUri, localName) != null;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public Set entrySet()
    {
        Set es = entrySet;
        return es == null ? (entrySet = new EntrySet()) : es;
    }

    private Iterator newEntryIterator()
    {
        return new EntryIterator();
    }

    private Entry getEntry(String nsUri, String localName)
    {
        if(!$assertionsDisabled && nsUri != nsUri.intern())
            throw new AssertionError();
        if(!$assertionsDisabled && localName != localName.intern())
            throw new AssertionError();
        int hash = hash(localName);
        int i = indexFor(hash, table.length);
        Entry e;
        for(e = table[i]; e != null && (localName != e.localName || nsUri != e.nsUri); e = e.next);
        return e;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        buf.append('{');
        for(Iterator iterator = entrySet().iterator(); iterator.hasNext(); buf.append(']'))
        {
            Entry e = (Entry)iterator.next();
            if(buf.length() > 1)
                buf.append(',');
            buf.append('[');
            buf.append(e);
        }

        buf.append('}');
        return buf.toString();
    }

    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int MAXIMUM_CAPACITY = 0x40000000;
    transient Entry table[];
    transient int size;
    private int threshold;
    private static final float DEFAULT_LOAD_FACTOR = 0.75F;
    private Set entrySet;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/util/QNameMap.desiredAssertionStatus();



}
