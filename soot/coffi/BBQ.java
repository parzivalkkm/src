// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BBQ.java

package soot.coffi;

import java.util.*;

// Referenced classes of package soot.coffi:
//            BasicBlock

final class BBQ
{

    BBQ()
    {
    }

    public void push(BasicBlock b)
    {
        if(!b.inq)
        {
            b.inq = true;
            q.add(b);
        }
    }

    public BasicBlock pull()
        throws NoSuchElementException
    {
        if(q.size() == 0)
        {
            throw new NoSuchElementException("Pull from empty BBQ");
        } else
        {
            BasicBlock b = (BasicBlock)q.get(0);
            q.remove(0);
            b.inq = false;
            return b;
        }
    }

    public boolean contains(BasicBlock b)
    {
        return b.inq;
    }

    public int size()
    {
        return q.size();
    }

    public boolean isEmpty()
    {
        return q.isEmpty();
    }

    public void clear()
    {
        for(Iterator iterator = q.iterator(); iterator.hasNext();)
        {
            BasicBlock basicBlock = (BasicBlock)iterator.next();
            BasicBlock b = basicBlock;
            b.inq = false;
        }

        q.clear();
    }

    private final ArrayList q = new ArrayList();
}
