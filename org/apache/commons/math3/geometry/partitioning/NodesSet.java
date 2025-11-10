// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodesSet.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree

public class NodesSet
    implements Iterable
{

    public NodesSet()
    {
        list = new ArrayList();
    }

    public void add(BSPTree node)
    {
        for(Iterator i$ = list.iterator(); i$.hasNext();)
        {
            BSPTree existing = (BSPTree)i$.next();
            if(node == existing)
                return;
        }

        list.add(node);
    }

    public void addAll(Iterable iterator)
    {
        BSPTree node;
        for(Iterator i$ = iterator.iterator(); i$.hasNext(); add(node))
            node = (BSPTree)i$.next();

    }

    public Iterator iterator()
    {
        return list.iterator();
    }

    private List list;
}
