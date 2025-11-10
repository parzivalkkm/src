// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmodifiableIterableSet.java

package soot.util;

import java.util.Iterator;

// Referenced classes of package soot.util:
//            IterableSet

public class UnmodifiableIterableSet extends IterableSet
{

    public UnmodifiableIterableSet()
    {
    }

    public UnmodifiableIterableSet(IterableSet original)
    {
        Object e;
        for(Iterator iterator = original.iterator(); iterator.hasNext(); super.add(e))
            e = iterator.next();

    }

    public boolean add(Object o)
    {
        throw new RuntimeException("This set cannot be modified");
    }

    public boolean remove(Object o)
    {
        throw new RuntimeException("This set cannot be modified");
    }

    public boolean forceRemove(Object o)
    {
        return super.remove(o);
    }
}
