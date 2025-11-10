// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchNodeGraph.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            SwitchNode

class SwitchNodeGraph
    implements DirectedGraph
{

    public SwitchNodeGraph(List body)
    {
        this.body = new LinkedList(body);
        SwitchNode sn;
        for(Iterator iterator1 = body.iterator(); iterator1.hasNext(); sn.reset())
        {
            Object o = iterator1.next();
            sn = (SwitchNode)o;
            binding.put(sn.get_AugStmt().bsuccs.get(0), sn);
        }

        Object o;
        for(Iterator iterator2 = body.iterator(); iterator2.hasNext(); ((SwitchNode)o).setup_Graph(binding))
            o = iterator2.next();

        Iterator iterator3 = body.iterator();
        do
        {
            if(!iterator3.hasNext())
                break;
            Object o = iterator3.next();
            SwitchNode sn = (SwitchNode)o;
            if(sn.get_Preds().isEmpty())
                heads.add(sn);
            if(sn.get_Succs().isEmpty())
                tails.add(sn);
        } while(true);
    }

    public int size()
    {
        return body.size();
    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    public List getPredsOf(Object o)
    {
        return ((SwitchNode)o).get_Preds();
    }

    public List getSuccsOf(Object o)
    {
        return ((SwitchNode)o).get_Succs();
    }

    public Iterator iterator()
    {
        return body.iterator();
    }

    public List getBody()
    {
        return body;
    }

    private LinkedList body;
    private final LinkedList heads = new LinkedList();
    private final LinkedList tails = new LinkedList();
    private final HashMap binding = new HashMap();
}
