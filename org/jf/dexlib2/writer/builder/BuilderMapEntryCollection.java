// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMapEntryCollection.java

package org.jf.dexlib2.writer.builder;

import java.util.*;

public abstract class BuilderMapEntryCollection extends AbstractCollection
{
    private class MapEntry
        implements java.util.Map.Entry
    {

        public Object getKey()
        {
            return key;
        }

        public Integer getValue()
        {
            return Integer.valueOf(BuilderMapEntryCollection.this.getValue(key));
        }

        public Integer setValue(Integer value)
        {
            return Integer.valueOf(BuilderMapEntryCollection.this.setValue(key, value.intValue()));
        }

        public volatile Object setValue(Object obj)
        {
            return setValue((Integer)obj);
        }

        public volatile Object getValue()
        {
            return getValue();
        }

        private Object key;
        final BuilderMapEntryCollection this$0;


        private MapEntry()
        {
            this$0 = BuilderMapEntryCollection.this;
            super();
        }

    }


    public BuilderMapEntryCollection(Collection keys)
    {
        this.keys = keys;
    }

    public Iterator iterator()
    {
        final Iterator iter = keys.iterator();
        return new Iterator() {

            public boolean hasNext()
            {
                return iter.hasNext();
            }

            public java.util.Map.Entry next()
            {
                MapEntry entry = new MapEntry();
                entry.key = iter.next();
                return entry;
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            final Iterator val$iter;
            final BuilderMapEntryCollection this$0;

            
            {
                this.this$0 = BuilderMapEntryCollection.this;
                iter = iterator1;
                super();
            }
        }
;
    }

    public int size()
    {
        return keys.size();
    }

    protected abstract int getValue(Object obj);

    protected abstract int setValue(Object obj, int i);

    private final Collection keys;
}
