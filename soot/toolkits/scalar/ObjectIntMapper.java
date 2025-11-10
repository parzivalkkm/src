// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectIntMapper.java

package soot.toolkits.scalar;

import java.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            FlowUniverse

public class ObjectIntMapper
{

    public ObjectIntMapper()
    {
        intToObjects = new Vector();
        objectToInts = new HashMap();
        counter = 0;
    }

    public ObjectIntMapper(FlowUniverse flowUniverse)
    {
        this(flowUniverse.iterator(), flowUniverse.size());
    }

    public ObjectIntMapper(Collection collection)
    {
        this(collection.iterator(), collection.size());
    }

    private ObjectIntMapper(Iterator it, int initSize)
    {
        intToObjects = new Vector(initSize);
        objectToInts = new HashMap(initSize);
        counter = 0;
        for(; it.hasNext(); add(it.next()));
    }

    public int add(Object o)
    {
        objectToInts.put(o, Integer.valueOf(counter));
        intToObjects.add(o);
        return counter++;
    }

    public int getInt(Object o)
    {
        Integer i = (Integer)objectToInts.get(o);
        return i == null ? add(o) : i.intValue();
    }

    public Object getObject(int i)
    {
        return intToObjects.get(i);
    }

    public boolean contains(Object o)
    {
        return objectToInts.containsKey(o);
    }

    public int size()
    {
        return counter;
    }

    private final Vector intToObjects;
    private final Map objectToInts;
    private int counter;
}
