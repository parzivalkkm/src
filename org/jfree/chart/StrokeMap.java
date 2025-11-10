// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrokeMap.java

package org.jfree.chart;

import java.awt.Stroke;
import java.io.*;
import java.util.*;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;

public class StrokeMap
    implements Cloneable, Serializable
{

    public StrokeMap()
    {
        store = new TreeMap();
    }

    public Stroke getStroke(Comparable key)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        else
            return (Stroke)store.get(key);
    }

    public boolean containsKey(Comparable key)
    {
        return store.containsKey(key);
    }

    public void put(Comparable key, Stroke stroke)
    {
        if(key == null)
        {
            throw new IllegalArgumentException("Null 'key' argument.");
        } else
        {
            store.put(key, stroke);
            return;
        }
    }

    public void clear()
    {
        store.clear();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StrokeMap))
            return false;
        StrokeMap that = (StrokeMap)obj;
        if(store.size() != that.store.size())
            return false;
        Set keys = store.keySet();
        for(Iterator iterator = keys.iterator(); iterator.hasNext();)
        {
            Comparable key = (Comparable)iterator.next();
            Stroke s1 = getStroke(key);
            Stroke s2 = that.getStroke(key);
            if(!ObjectUtilities.equal(s1, s2))
                return false;
        }

        return true;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeInt(store.size());
        Set keys = store.keySet();
        Stroke stroke;
        for(Iterator iterator = keys.iterator(); iterator.hasNext(); SerialUtilities.writeStroke(stroke, stream))
        {
            Comparable key = (Comparable)iterator.next();
            stream.writeObject(key);
            stroke = getStroke(key);
        }

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        store = new TreeMap();
        int keyCount = stream.readInt();
        for(int i = 0; i < keyCount; i++)
        {
            Comparable key = (Comparable)stream.readObject();
            Stroke stroke = SerialUtilities.readStroke(stream);
            store.put(key, stroke);
        }

    }

    static final long serialVersionUID = 0x8ee93b5ba46d1bcfL;
    private transient Map store;
}
