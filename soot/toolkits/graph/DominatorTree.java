// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorTree.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.toolkits.graph:
//            DominatorNode, DominatorsFinder, DirectedGraph

public class DominatorTree
    implements Iterable
{

    public DominatorTree(DominatorsFinder dominators)
    {
        this.dominators = dominators;
        graph = dominators.getGraph();
        buildTree();
    }

    public DirectedGraph getGraph()
    {
        return dominators.getGraph();
    }

    public List getHeads()
    {
        return Collections.unmodifiableList(heads);
    }

    public DominatorNode getHead()
    {
        return heads.isEmpty() ? null : (DominatorNode)heads.get(0);
    }

    public List getTails()
    {
        return Collections.unmodifiableList(tails);
    }

    public DominatorNode getParentOf(DominatorNode node)
    {
        return node.getParent();
    }

    public List getChildrenOf(DominatorNode node)
    {
        return Collections.unmodifiableList(node.getChildren());
    }

    public List getPredsOf(DominatorNode node)
    {
        List predNodes = new ArrayList();
        Object pred;
        for(Iterator iterator1 = graph.getPredsOf(node.getGode()).iterator(); iterator1.hasNext(); predNodes.add(getDode(pred)))
            pred = iterator1.next();

        return predNodes;
    }

    public List getSuccsOf(DominatorNode node)
    {
        List succNodes = new ArrayList();
        Object succ;
        for(Iterator iterator1 = graph.getSuccsOf(node.getGode()).iterator(); iterator1.hasNext(); succNodes.add(getDode(succ)))
            succ = iterator1.next();

        return succNodes;
    }

    public boolean isImmediateDominatorOf(DominatorNode idom, DominatorNode node)
    {
        return node.getParent() == idom;
    }

    public boolean isDominatorOf(DominatorNode dom, DominatorNode node)
    {
        return dominators.isDominatedBy(node.getGode(), dom.getGode());
    }

    public DominatorNode getDode(Object gode)
    {
        DominatorNode dode = (DominatorNode)godeToDode.get(gode);
        if(dode == null)
            throw new RuntimeException((new StringBuilder()).append("Assertion failed: Dominator tree does not have a corresponding dode for gode (").append(gode).append(")").toString());
        else
            return dode;
    }

    public Iterator iterator()
    {
        return godeToDode.values().iterator();
    }

    public int size()
    {
        return godeToDode.size();
    }

    protected void buildTree()
    {
        for(Iterator iterator1 = graph.iterator(); iterator1.hasNext();)
        {
            Object gode = iterator1.next();
            DominatorNode dode = fetchDode(gode);
            DominatorNode parent = fetchParent(gode);
            if(parent == null)
            {
                heads.add(dode);
            } else
            {
                parent.addChild(dode);
                dode.setParent(parent);
            }
        }

        Iterator iterator2 = iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            DominatorNode dode = (DominatorNode)iterator2.next();
            if(dode.isTail())
                tails.add(dode);
        } while(true);
        if(heads instanceof ArrayList)
            ((ArrayList)heads).trimToSize();
        if(tails instanceof ArrayList)
            ((ArrayList)tails).trimToSize();
    }

    protected DominatorNode fetchDode(Object gode)
    {
        DominatorNode dode = (DominatorNode)godeToDode.get(gode);
        if(dode == null)
        {
            dode = new DominatorNode(gode);
            godeToDode.put(gode, dode);
        }
        return dode;
    }

    protected DominatorNode fetchParent(Object gode)
    {
        Object immediateDominator = dominators.getImmediateDominator(gode);
        return immediateDominator != null ? fetchDode(immediateDominator) : null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/DominatorTree);
    protected final DominatorsFinder dominators;
    protected final DirectedGraph graph;
    protected final List heads = new ArrayList();
    protected final List tails = new ArrayList();
    protected final Map godeToDode = new HashMap();

}
