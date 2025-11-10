// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MHGDominatorsFinder.java

package soot.toolkits.graph;

import java.util.*;

// Referenced classes of package soot.toolkits.graph:
//            DominatorsFinder, DirectedGraph

public class MHGDominatorsFinder
    implements DominatorsFinder
{

    public MHGDominatorsFinder(DirectedGraph graph)
    {
        lastIndex = 0;
        this.graph = graph;
        heads = new HashSet(graph.getHeads());
        int size = graph.size() * 2 + 1;
        nodeToFlowSet = new HashMap(size, 0.7F);
        nodeToIndex = new HashMap(size, 0.7F);
        indexToNode = new HashMap(size, 0.7F);
        doAnalysis();
    }

    protected void doAnalysis()
    {
        DirectedGraph graph = this.graph;
        BitSet fullSet = new BitSet(graph.size());
        fullSet.flip(0, graph.size());
        for(Iterator iterator = graph.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(heads.contains(o))
            {
                BitSet self = new BitSet();
                self.set(indexOf(o));
                nodeToFlowSet.put(o, self);
            } else
            {
                nodeToFlowSet.put(o, fullSet);
            }
        }

        boolean changed;
        do
        {
            changed = false;
            Iterator iterator1 = graph.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object o = iterator1.next();
                if(!heads.contains(o))
                {
                    BitSet predsIntersect = (BitSet)fullSet.clone();
                    Object next;
                    for(Iterator iterator2 = graph.getPredsOf(o).iterator(); iterator2.hasNext(); predsIntersect.and(getDominatorsBitSet(next)))
                        next = iterator2.next();

                    BitSet oldSet = getDominatorsBitSet(o);
                    predsIntersect.set(indexOf(o));
                    if(!predsIntersect.equals(oldSet))
                    {
                        nodeToFlowSet.put(o, predsIntersect);
                        changed = true;
                    }
                }
            } while(true);
        } while(changed);
    }

    protected BitSet getDominatorsBitSet(Object node)
    {
        BitSet bitSet = (BitSet)nodeToFlowSet.get(node);
        if(!$assertionsDisabled && bitSet == null)
            throw new AssertionError((new StringBuilder()).append("Node ").append(node).append(" is not in the graph!").toString());
        else
            return bitSet;
    }

    protected int indexOfAssert(Object o)
    {
        Integer index = (Integer)nodeToIndex.get(o);
        if(!$assertionsDisabled && index == null)
            throw new AssertionError((new StringBuilder()).append("Node ").append(o).append(" is not in the graph!").toString());
        else
            return index.intValue();
    }

    protected int indexOf(Object o)
    {
        Integer index = (Integer)nodeToIndex.get(o);
        if(index == null)
        {
            index = Integer.valueOf(lastIndex);
            nodeToIndex.put(o, index);
            indexToNode.put(index, o);
            lastIndex++;
        }
        return index.intValue();
    }

    public DirectedGraph getGraph()
    {
        return graph;
    }

    public List getDominators(Object node)
    {
        List result = new ArrayList();
        BitSet bitSet = getDominatorsBitSet(node);
        int i = bitSet.nextSetBit(0);
        do
        {
            if(i < 0)
                break;
            result.add(indexToNode.get(Integer.valueOf(i)));
            if(i == 0x7fffffff)
                break;
            i = bitSet.nextSetBit(i + 1);
        } while(true);
        return result;
    }

    public Object getImmediateDominator(Object node)
    {
        if(heads.contains(node))
            return null;
        BitSet doms = (BitSet)getDominatorsBitSet(node).clone();
        doms.clear(indexOfAssert(node));
        int i = doms.nextSetBit(0);
        do
        {
            if(i < 0)
                break;
            Object dominator = indexToNode.get(Integer.valueOf(i));
            if(isDominatedByAll(dominator, doms) && dominator != null)
                return dominator;
            if(i == 0x7fffffff)
                break;
            i = doms.nextSetBit(i + 1);
        } while(true);
        return null;
    }

    private boolean isDominatedByAll(Object node, BitSet doms)
    {
        BitSet s1 = getDominatorsBitSet(node);
        int i = doms.nextSetBit(0);
        do
        {
            if(i < 0)
                break;
            if(!s1.get(i))
                return false;
            if(i == 0x7fffffff)
                break;
            i = doms.nextSetBit(i + 1);
        } while(true);
        return true;
    }

    public boolean isDominatedBy(Object node, Object dominator)
    {
        return getDominatorsBitSet(node).get(indexOfAssert(dominator));
    }

    public boolean isDominatedByAll(Object node, Collection dominators)
    {
        BitSet s1 = getDominatorsBitSet(node);
        for(Iterator iterator = dominators.iterator(); iterator.hasNext();)
        {
            Object n = iterator.next();
            if(!s1.get(indexOfAssert(n)))
                return false;
        }

        return true;
    }

    protected final DirectedGraph graph;
    protected final Set heads;
    protected final Map nodeToFlowSet;
    protected final Map nodeToIndex;
    protected final Map indexToNode;
    protected int lastIndex;
    static final boolean $assertionsDisabled = !soot/toolkits/graph/MHGDominatorsFinder.desiredAssertionStatus();

}
