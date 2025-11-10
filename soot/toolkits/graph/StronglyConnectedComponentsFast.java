// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StronglyConnectedComponentsFast.java

package soot.toolkits.graph;

import java.util.*;
import soot.util.FastStack;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public class StronglyConnectedComponentsFast
{

    public StronglyConnectedComponentsFast(DirectedGraph g)
    {
        index = 0;
        this.g = g;
        s = new FastStack();
        indexForNode = new HashMap();
        lowlinkForNode = new HashMap();
        Iterator iterator = g.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object node = iterator.next();
            if(!indexForNode.containsKey(node))
                if(g.size() > 1000)
                    iterate(node);
                else
                    recurse(node);
        } while(true);
        indexForNode = null;
        lowlinkForNode = null;
        s = null;
        this.g = null;
    }

    protected void recurse(Object v)
    {
        indexForNode.put(v, Integer.valueOf(index));
        int lowLinkForNodeV;
        lowlinkForNode.put(v, Integer.valueOf(lowLinkForNodeV = index));
        index++;
        s.push(v);
        Iterator iterator = g.getSuccsOf(v).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object succ = iterator.next();
            Integer indexForNodeSucc = (Integer)indexForNode.get(succ);
            if(indexForNodeSucc == null)
            {
                recurse(succ);
                lowlinkForNode.put(v, Integer.valueOf(lowLinkForNodeV = Math.min(lowLinkForNodeV, ((Integer)lowlinkForNode.get(succ)).intValue())));
            } else
            if(s.contains(succ))
                lowlinkForNode.put(v, Integer.valueOf(lowLinkForNodeV = Math.min(lowLinkForNodeV, indexForNodeSucc.intValue())));
        } while(true);
        if(lowLinkForNodeV == ((Integer)indexForNode.get(v)).intValue())
        {
            List scc = new ArrayList();
            Object v2;
            do
            {
                v2 = s.pop();
                scc.add(v2);
            } while(v != v2);
            componentList.add(scc);
            if(scc.size() > 1)
            {
                trueComponentList.add(scc);
            } else
            {
                Object n = scc.get(0);
                if(g.getSuccsOf(n).contains(n))
                    trueComponentList.add(scc);
            }
        }
    }

    protected void iterate(Object x)
    {
        List workList = new ArrayList();
        List backtrackList = new ArrayList();
        workList.add(x);
        do
        {
            if(workList.isEmpty())
                break;
            Object v = workList.remove(0);
            boolean hasChildren = false;
            boolean isForward = false;
            if(!indexForNode.containsKey(v))
            {
                indexForNode.put(v, Integer.valueOf(index));
                lowlinkForNode.put(v, Integer.valueOf(index));
                index++;
                s.push(v);
                isForward = true;
            }
            Iterator iterator = g.getSuccsOf(v).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object succ = iterator.next();
                Integer indexForNodeSucc = (Integer)indexForNode.get(succ);
                if(indexForNodeSucc == null)
                {
                    workList.add(0, succ);
                    hasChildren = true;
                    break;
                }
                if(!isForward)
                {
                    int lowLinkForNodeV = ((Integer)lowlinkForNode.get(v)).intValue();
                    lowlinkForNode.put(v, Integer.valueOf(Math.min(lowLinkForNodeV, ((Integer)lowlinkForNode.get(succ)).intValue())));
                } else
                if(isForward && s.contains(succ))
                {
                    int lowLinkForNodeV = ((Integer)lowlinkForNode.get(v)).intValue();
                    lowlinkForNode.put(v, Integer.valueOf(Math.min(lowLinkForNodeV, indexForNodeSucc.intValue())));
                }
            } while(true);
            if(hasChildren)
            {
                backtrackList.add(0, v);
            } else
            {
                if(!backtrackList.isEmpty())
                    workList.add(0, backtrackList.remove(0));
                int lowLinkForNodeV = ((Integer)lowlinkForNode.get(v)).intValue();
                if(lowLinkForNodeV == ((Integer)indexForNode.get(v)).intValue())
                {
                    List scc = new ArrayList();
                    Object v2;
                    do
                    {
                        v2 = s.pop();
                        scc.add(v2);
                    } while(v != v2);
                    componentList.add(scc);
                    if(scc.size() > 1)
                    {
                        trueComponentList.add(scc);
                    } else
                    {
                        Object n = scc.get(0);
                        if(g.getSuccsOf(n).contains(n))
                            trueComponentList.add(scc);
                    }
                }
            }
        } while(true);
    }

    public List getComponents()
    {
        return componentList;
    }

    public List getTrueComponents()
    {
        return trueComponentList;
    }

    protected final List componentList = new ArrayList();
    protected final List trueComponentList = new ArrayList();
    protected int index;
    protected Map indexForNode;
    protected Map lowlinkForNode;
    protected FastStack s;
    protected DirectedGraph g;
}
