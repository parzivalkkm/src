// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETBasicBlock.java

package soot.dava.internal.SET;

import java.util.HashMap;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.G;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode

public class SETBasicBlock
    implements Comparable
{

    public SETBasicBlock()
    {
        entryNode = exitNode = null;
        priority = -1;
    }

    public int compareTo(Object o)
    {
        if(o == this)
            return 0;
        SETBasicBlock other = (SETBasicBlock)o;
        int difference = other.get_Priority() - get_Priority();
        if(difference == 0)
            difference = 1;
        return difference;
    }

    private int get_Priority()
    {
        if(priority == -1)
        {
            priority = 0;
            if(predecessors.size() == 1)
            {
                Iterator sit = successors.iterator();
                do
                {
                    if(!sit.hasNext())
                        break;
                    int sucScore = ((SETBasicBlock)sit.next()).get_Priority();
                    if(sucScore > priority)
                        priority = sucScore;
                } while(true);
                priority++;
            }
        }
        return priority;
    }

    public void add(SETNode sn)
    {
        if(body.isEmpty())
            entryNode = sn;
        body.add(sn);
        G.v().SETBasicBlock_binding.put(sn, this);
        exitNode = sn;
    }

    public SETNode get_EntryNode()
    {
        return entryNode;
    }

    public SETNode get_ExitNode()
    {
        return exitNode;
    }

    public IterableSet get_Predecessors()
    {
        return predecessors;
    }

    public IterableSet get_Successors()
    {
        return successors;
    }

    public IterableSet get_Body()
    {
        return body;
    }

    public static SETBasicBlock get_SETBasicBlock(SETNode o)
    {
        return (SETBasicBlock)G.v().SETBasicBlock_binding.get(o);
    }

    public void printSig()
    {
        for(Iterator it = body.iterator(); it.hasNext(); ((SETNode)it.next()).dump());
    }

    public void dump()
    {
        printSig();
        logger.debug("=== preds ===");
        for(Iterator it = predecessors.iterator(); it.hasNext(); ((SETBasicBlock)it.next()).printSig());
        logger.debug("=== succs ===");
        for(Iterator it = successors.iterator(); it.hasNext(); ((SETBasicBlock)it.next()).printSig());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/internal/SET/SETBasicBlock);
    private SETNode entryNode;
    private SETNode exitNode;
    private final IterableSet predecessors = new IterableSet();
    private final IterableSet successors = new IterableSet();
    private final IterableSet body = new IterableSet();
    private int priority;

}
