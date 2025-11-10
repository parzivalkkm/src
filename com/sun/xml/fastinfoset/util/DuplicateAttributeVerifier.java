// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DuplicateAttributeVerifier.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import org.jvnet.fastinfoset.FastInfosetException;

public class DuplicateAttributeVerifier
{
    public static class Entry
    {

        private int iteration;
        private int value;
        private Entry hashNext;
        private Entry poolNext;









        public Entry()
        {
        }
    }


    public DuplicateAttributeVerifier()
    {
        _poolTail = _poolHead = new Entry();
    }

    public final void clear()
    {
        _currentIteration = 0;
        for(Entry e = _poolHead; e != null; e = e.poolNext)
            e.iteration = 0;

        reset();
    }

    public final void reset()
    {
        _poolCurrent = _poolHead;
        if(_map == null)
            _map = new Entry[256];
    }

    private final void increasePool(int capacity)
    {
        if(_map == null)
        {
            _map = new Entry[256];
            _poolCurrent = _poolHead;
        } else
        {
            Entry tail = _poolTail;
            for(int i = 0; i < capacity; i++)
            {
                Entry e = new Entry();
                _poolTail.poolNext = e;
                _poolTail = e;
            }

            _poolCurrent = tail.poolNext;
        }
    }

    public final void checkForDuplicateAttribute(int hash, int value)
        throws FastInfosetException
    {
        if(_poolCurrent == null)
            increasePool(16);
        Entry newEntry = _poolCurrent;
        _poolCurrent = _poolCurrent.poolNext;
        Entry head = _map[hash];
        if(head == null || head.iteration < _currentIteration)
        {
            newEntry.hashNext = null;
            _map[hash] = newEntry;
            newEntry.iteration = _currentIteration;
            newEntry.value = value;
        } else
        {
            Entry e = head;
            do
                if(e.value == value)
                {
                    reset();
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.duplicateAttribute"));
                }
            while((e = e.hashNext) != null);
            newEntry.hashNext = head;
            _map[hash] = newEntry;
            newEntry.iteration = _currentIteration;
            newEntry.value = value;
        }
    }

    public static final int MAP_SIZE = 256;
    public int _currentIteration;
    private Entry _map[];
    public final Entry _poolHead;
    public Entry _poolCurrent;
    private Entry _poolTail;
}
