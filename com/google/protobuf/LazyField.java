// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyField.java

package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            LazyFieldLite, MessageLite, ExtensionRegistryLite, ByteString

public class LazyField extends LazyFieldLite
{
    static class LazyIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return iterator.hasNext();
        }

        public java.util.Map.Entry next()
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            if(entry.getValue() instanceof LazyField)
                return new LazyEntry(entry);
            else
                return entry;
        }

        public void remove()
        {
            iterator.remove();
        }

        public volatile Object next()
        {
            return next();
        }

        private Iterator iterator;

        public LazyIterator(Iterator iterator)
        {
            this.iterator = iterator;
        }
    }

    static class LazyEntry
        implements java.util.Map.Entry
    {

        public Object getKey()
        {
            return entry.getKey();
        }

        public Object getValue()
        {
            LazyField field = (LazyField)entry.getValue();
            if(field == null)
                return null;
            else
                return field.getValue();
        }

        public LazyField getField()
        {
            return (LazyField)entry.getValue();
        }

        public Object setValue(Object value)
        {
            if(!(value instanceof MessageLite))
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            else
                return ((LazyField)entry.getValue()).setValue((MessageLite)value);
        }

        private java.util.Map.Entry entry;

        private LazyEntry(java.util.Map.Entry entry)
        {
            this.entry = entry;
        }

    }


    public LazyField(MessageLite defaultInstance, ExtensionRegistryLite extensionRegistry, ByteString bytes)
    {
        super(extensionRegistry, bytes);
        this.defaultInstance = defaultInstance;
    }

    public boolean containsDefaultInstance()
    {
        return super.containsDefaultInstance() || value == defaultInstance;
    }

    public MessageLite getValue()
    {
        return getValue(defaultInstance);
    }

    public int hashCode()
    {
        return getValue().hashCode();
    }

    public boolean equals(Object obj)
    {
        return getValue().equals(obj);
    }

    public String toString()
    {
        return getValue().toString();
    }

    private final MessageLite defaultInstance;
}
