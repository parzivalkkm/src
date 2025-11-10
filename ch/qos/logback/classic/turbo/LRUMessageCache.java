// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LRUMessageCache.java

package ch.qos.logback.classic.turbo;

import java.util.LinkedHashMap;
import java.util.Map;

class LRUMessageCache extends LinkedHashMap
{

    LRUMessageCache(int cacheSize)
    {
        super((int)((float)cacheSize * 1.333333F), 0.75F, true);
        if(cacheSize < 1)
        {
            throw new IllegalArgumentException("Cache size cannot be smaller than 1");
        } else
        {
            this.cacheSize = cacheSize;
            return;
        }
    }

    int getMessageCountAndThenIncrement(String msg)
    {
        if(msg == null)
            return 0;
        Integer i;
        synchronized(this)
        {
            i = (Integer)super.get(msg);
            if(i == null)
                i = Integer.valueOf(0);
            else
                i = Integer.valueOf(i.intValue() + 1);
            super.put(msg, i);
        }
        return i.intValue();
    }

    protected boolean removeEldestEntry(java.util.Map.Entry eldest)
    {
        return size() > cacheSize;
    }

    public synchronized void clear()
    {
        super.clear();
    }

    private static final long serialVersionUID = 1L;
    final int cacheSize;
}
