// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeList.java

package org.jfree.xml.writer;

import java.util.*;

public class AttributeList
{
    private static class AttributeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return backend.hasNext();
        }

        public Object next()
        {
            AttributeEntry entry = (AttributeEntry)backend.next();
            if(entry != null)
                return entry.getName();
            else
                return entry;
        }

        public void remove()
        {
            backend.remove();
        }

        private Iterator backend;

        public AttributeIterator(Iterator backend)
        {
            if(backend == null)
            {
                throw new NullPointerException();
            } else
            {
                this.backend = backend;
                return;
            }
        }
    }

    private static class AttributeEntry
    {

        public String getName()
        {
            return name;
        }

        public String getValue()
        {
            return value;
        }

        public boolean equals(Object o)
        {
            if(this == o)
                return true;
            if(!(o instanceof AttributeEntry))
                return false;
            AttributeEntry attributeEntry = (AttributeEntry)o;
            return name.equals(attributeEntry.name);
        }

        public int hashCode()
        {
            return name.hashCode();
        }

        private String name;
        private String value;

        public AttributeEntry(String name, String value)
        {
            if(name == null)
                throw new NullPointerException("Name must not be null. [" + name + ", " + value + "]");
            if(value == null)
            {
                throw new NullPointerException("Value must not be null. [" + name + ", " + value + "]");
            } else
            {
                this.name = name;
                this.value = value;
                return;
            }
        }
    }


    public AttributeList()
    {
        entryList = new ArrayList();
    }

    public Iterator keys()
    {
        return new AttributeIterator(entryList.iterator());
    }

    public synchronized void setAttribute(String name, String value)
    {
        AttributeEntry entry = new AttributeEntry(name, value);
        int pos = entryList.indexOf(entry);
        if(pos != -1)
            entryList.remove(pos);
        entryList.add(entry);
    }

    public synchronized String getAttribute(String name)
    {
        return getAttribute(name, null);
    }

    public synchronized String getAttribute(String name, String defaultValue)
    {
        for(int i = 0; i < entryList.size(); i++)
        {
            AttributeEntry ae = (AttributeEntry)entryList.get(i);
            if(ae.getName().equals(name))
                return ae.getValue();
        }

        return defaultValue;
    }

    public synchronized void removeAttribute(String name)
    {
        for(int i = 0; i < entryList.size(); i++)
        {
            AttributeEntry ae = (AttributeEntry)entryList.get(i);
            if(ae.getName().equals(name))
            {
                entryList.remove(ae);
                return;
            }
        }

    }

    private List entryList;
}
