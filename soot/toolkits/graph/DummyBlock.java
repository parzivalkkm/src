// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockGraphConverter.java

package soot.toolkits.graph;

import java.util.*;
import soot.Body;

// Referenced classes of package soot.toolkits.graph:
//            Block

class DummyBlock extends Block
{

    DummyBlock(Body body, int indexInMethod)
    {
        super(null, null, body, indexInMethod, 0, null);
    }

    void makeHeadBlock(List oldHeads)
    {
        setPreds(new ArrayList());
        setSuccs(new ArrayList(oldHeads));
        Block oldHead;
        List newPreds;
        for(Iterator iterator1 = oldHeads.iterator(); iterator1.hasNext(); oldHead.setPreds(newPreds))
        {
            oldHead = (Block)iterator1.next();
            newPreds = new ArrayList();
            newPreds.add(this);
            List oldPreds = oldHead.getPreds();
            if(oldPreds != null)
                newPreds.addAll(oldPreds);
        }

    }

    void makeTailBlock(List oldTails)
    {
        setSuccs(new ArrayList());
        setPreds(new ArrayList(oldTails));
        Block oldTail;
        List newSuccs;
        for(Iterator tailsIt = oldTails.iterator(); tailsIt.hasNext(); oldTail.setSuccs(newSuccs))
        {
            oldTail = (Block)tailsIt.next();
            newSuccs = new ArrayList();
            newSuccs.add(this);
            List oldSuccs = oldTail.getSuccs();
            if(oldSuccs != null)
                newSuccs.addAll(oldSuccs);
        }

    }

    public Iterator iterator()
    {
        return Collections.emptyIterator();
    }
}
