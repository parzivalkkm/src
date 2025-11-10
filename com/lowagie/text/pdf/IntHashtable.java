// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.*;

public class IntHashtable
    implements Cloneable
{
    static class IntHashtableIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(entry != null)
                return true;
            while(index-- > 0) 
                if((entry = table[index]) != null)
                    return true;
            return false;
        }

        public Object next()
        {
            if(entry == null)
                while(index-- > 0 && (entry = table[index]) == null) ;
            if(entry != null)
            {
                Entry entry1 = entry;
                entry = entry1.next;
                return entry1;
            } else
            {
                throw new NoSuchElementException("IntHashtableIterator");
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("remove() not supported.");
        }

        int index;
        Entry table[];
        Entry entry;

        IntHashtableIterator(Entry aentry[])
        {
            table = aentry;
            index = aentry.length;
        }
    }

    static class Entry
    {

        public int getKey()
        {
            return key;
        }

        public int getValue()
        {
            return value;
        }

        protected Object clone()
        {
            Entry entry = new Entry(hash, key, value, next == null ? null : (Entry)next.clone());
            return entry;
        }

        int hash;
        int key;
        int value;
        Entry next;

        protected Entry(int i, int j, int k, Entry entry)
        {
            hash = i;
            key = j;
            value = k;
            next = entry;
        }
    }


    public IntHashtable()
    {
        this(150, 0.75F);
    }

    public IntHashtable(int i)
    {
        this(i, 0.75F);
    }

    public IntHashtable(int i, float f)
    {
        if(i < 0)
            throw new IllegalArgumentException("Illegal Capacity: " + i);
        if(f <= 0.0F)
            throw new IllegalArgumentException("Illegal Load: " + f);
        if(i == 0)
            i = 1;
        loadFactor = f;
        table = new Entry[i];
        threshold = (int)((float)i * f);
    }

    public int size()
    {
        return count;
    }

    public boolean isEmpty()
    {
        return count == 0;
    }

    public boolean contains(int i)
    {
        Entry aentry[] = table;
        for(int j = aentry.length; j-- > 0;)
        {
            Entry entry = aentry[j];
            while(entry != null) 
            {
                if(entry.value == i)
                    return true;
                entry = entry.next;
            }
        }

        return false;
    }

    public boolean containsValue(int i)
    {
        return contains(i);
    }

    public boolean containsKey(int i)
    {
        Entry aentry[] = table;
        int j = i;
        int k = (j & 0x7fffffff) % aentry.length;
        for(Entry entry = aentry[k]; entry != null; entry = entry.next)
            if(entry.hash == j && entry.key == i)
                return true;

        return false;
    }

    public int get(int i)
    {
        Entry aentry[] = table;
        int j = i;
        int k = (j & 0x7fffffff) % aentry.length;
        for(Entry entry = aentry[k]; entry != null; entry = entry.next)
            if(entry.hash == j && entry.key == i)
                return entry.value;

        return 0;
    }

    protected void rehash()
    {
        int i = table.length;
        Entry aentry[] = table;
        int j = i * 2 + 1;
        Entry aentry1[] = new Entry[j];
        threshold = (int)((float)j * loadFactor);
        table = aentry1;
        for(int k = i; k-- > 0;)
        {
            Entry entry = aentry[k];
            while(entry != null) 
            {
                Entry entry1 = entry;
                entry = entry.next;
                int l = (entry1.hash & 0x7fffffff) % j;
                entry1.next = aentry1[l];
                aentry1[l] = entry1;
            }
        }

    }

    public int put(int i, int j)
    {
        Entry aentry[] = table;
        int k = i;
        int l = (k & 0x7fffffff) % aentry.length;
        for(Entry entry = aentry[l]; entry != null; entry = entry.next)
            if(entry.hash == k && entry.key == i)
            {
                int i1 = entry.value;
                entry.value = j;
                return i1;
            }

        if(count >= threshold)
        {
            rehash();
            aentry = table;
            l = (k & 0x7fffffff) % aentry.length;
        }
        Entry entry1 = new Entry(k, i, j, aentry[l]);
        aentry[l] = entry1;
        count++;
        return 0;
    }

    public int remove(int i)
    {
        Entry aentry[] = table;
        int j = i;
        int k = (j & 0x7fffffff) % aentry.length;
        Entry entry = aentry[k];
        Entry entry1 = null;
        for(; entry != null; entry = entry.next)
        {
            if(entry.hash == j && entry.key == i)
            {
                if(entry1 != null)
                    entry1.next = entry.next;
                else
                    aentry[k] = entry.next;
                count--;
                int l = entry.value;
                entry.value = 0;
                return l;
            }
            entry1 = entry;
        }

        return 0;
    }

    public void clear()
    {
        Entry aentry[] = table;
        for(int i = aentry.length; --i >= 0;)
            aentry[i] = null;

        count = 0;
    }

    public Iterator getEntryIterator()
    {
        return new IntHashtableIterator(table);
    }

    public int[] toOrderedKeys()
    {
        int ai[] = getKeys();
        Arrays.sort(ai);
        return ai;
    }

    public int[] getKeys()
    {
        int ai[] = new int[count];
        int i = 0;
        int j = table.length;
        Entry entry = null;
        do
        {
            if(entry == null)
                while(j-- > 0 && (entry = table[j]) == null) ;
            if(entry != null)
            {
                Entry entry1 = entry;
                entry = entry1.next;
                ai[i++] = entry1.key;
            } else
            {
                return ai;
            }
        } while(true);
    }

    public int getOneKey()
    {
        if(count == 0)
            return 0;
        int i = table.length;
        Entry entry;
        for(entry = null; i-- > 0 && (entry = table[i]) == null;);
        if(entry == null)
            return 0;
        else
            return entry.key;
    }

    public Object clone()
    {
        try
        {
            IntHashtable inthashtable = (IntHashtable)super.clone();
            inthashtable.table = new Entry[table.length];
            for(int i = table.length; i-- > 0;)
                inthashtable.table[i] = table[i] == null ? null : (Entry)table[i].clone();

            return inthashtable;
        }
        catch(CloneNotSupportedException clonenotsupportedexception)
        {
            throw new InternalError();
        }
    }

    private transient Entry table[];
    private transient int count;
    private int threshold;
    private float loadFactor;
}
