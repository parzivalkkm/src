// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CytronDominanceFrontier.java

package soot.toolkits.graph;

import java.util.*;

// Referenced classes of package soot.toolkits.graph:
//            DominatorNode, DominanceFrontier, DominatorTree, DirectedGraph

public class CytronDominanceFrontier
    implements DominanceFrontier
{

    public CytronDominanceFrontier(DominatorTree dt)
    {
        this.dt = dt;
        nodeToFrontier = new HashMap();
        DominatorNode head;
        for(Iterator iterator = dt.getHeads().iterator(); iterator.hasNext(); bottomUpDispatch(head))
            head = (DominatorNode)iterator.next();

        for(Iterator iterator1 = dt.graph.iterator(); iterator1.hasNext();)
        {
            Object gode = iterator1.next();
            DominatorNode dode = dt.fetchDode(gode);
            if(dode == null)
                throw new RuntimeException("dode == null");
            if(!isFrontierKnown(dode))
                throw new RuntimeException((new StringBuilder()).append("Frontier not defined for node: ").append(dode).toString());
        }

    }

    public List getDominanceFrontierOf(DominatorNode node)
    {
        List frontier = (List)nodeToFrontier.get(node);
        if(frontier == null)
            throw new RuntimeException((new StringBuilder()).append("Frontier not defined for node: ").append(node).toString());
        else
            return Collections.unmodifiableList(frontier);
    }

    protected boolean isFrontierKnown(DominatorNode node)
    {
        return nodeToFrontier.containsKey(node);
    }

    protected void bottomUpDispatch(DominatorNode node)
    {
        if(isFrontierKnown(node))
            return;
        Iterator iterator = dt.getChildrenOf(node).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            DominatorNode child = (DominatorNode)iterator.next();
            if(!isFrontierKnown(child))
                bottomUpDispatch(child);
        } while(true);
        processNode(node);
    }

    protected void processNode(DominatorNode node)
    {
        HashSet dominanceFrontier = new HashSet();
        Iterator iterator = dt.getSuccsOf(node).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            DominatorNode succ = (DominatorNode)iterator.next();
            if(!dt.isImmediateDominatorOf(node, succ))
                dominanceFrontier.add(succ);
        } while(true);
        for(Iterator iterator1 = dt.getChildrenOf(node).iterator(); iterator1.hasNext();)
        {
            DominatorNode child = (DominatorNode)iterator1.next();
            Iterator iterator2 = getDominanceFrontierOf(child).iterator();
            while(iterator2.hasNext()) 
            {
                DominatorNode childFront = (DominatorNode)iterator2.next();
                if(!dt.isImmediateDominatorOf(node, childFront))
                    dominanceFrontier.add(childFront);
            }
        }

        nodeToFrontier.put(node, new ArrayList(dominanceFrontier));
    }

    protected DominatorTree dt;
    protected Map nodeToFrontier;
}
