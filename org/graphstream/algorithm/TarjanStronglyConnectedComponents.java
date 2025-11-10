// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TarjanStronglyConnectedComponents.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class TarjanStronglyConnectedComponents
    implements Algorithm
{
    public static class IntegerIndexGenerator
        implements IndexGenerator
    {

        public Object nextIndex()
        {
            return Integer.valueOf(index++);
        }

        private int index;

        public IntegerIndexGenerator()
        {
            index = 0;
        }
    }

    public static interface IndexGenerator
    {

        public abstract Object nextIndex();
    }

    protected static class NodeData
    {

        int index;
        int lowlink;

        protected NodeData()
        {
        }
    }


    public TarjanStronglyConnectedComponents()
    {
        data = new HashMap();
        S = new Stack();
        sccIndex = new IntegerIndexGenerator();
        sccAttribute = "scc";
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        data.clear();
        index = 0;
        S.clear();
        Iterator i$ = graph.getEachNode().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node v = (Node)i$.next();
            if(!data.containsKey(v))
                strongConnect(v);
        } while(true);
    }

    public void setIndexGenerator(IndexGenerator gen)
    {
        if(gen == null)
        {
            throw new NullPointerException();
        } else
        {
            sccIndex = gen;
            return;
        }
    }

    public void setSCCIndexAttribute(String key)
    {
        if(key == null)
        {
            throw new NullPointerException();
        } else
        {
            sccAttribute = key;
            return;
        }
    }

    public String getSCCIndexAttribute()
    {
        return sccAttribute;
    }

    protected void strongConnect(Node v)
    {
        NodeData nd = new NodeData();
        data.put(v, nd);
        nd.index = index;
        nd.lowlink = index;
        index++;
        S.push(v);
        Iterator i$ = v.getEachLeavingEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge vw = (Edge)i$.next();
            Node w = vw.getOpposite(v);
            if(!data.containsKey(w))
            {
                strongConnect(w);
                nd.lowlink = Math.min(nd.lowlink, ((NodeData)data.get(w)).lowlink);
            } else
            if(S.contains(w))
                nd.lowlink = Math.min(nd.lowlink, ((NodeData)data.get(w)).index);
        } while(true);
        if(nd.index == nd.lowlink)
        {
            Object currentSCCIndex = sccIndex.nextIndex();
            Node w;
            do
            {
                w = (Node)S.pop();
                w.setAttribute(sccAttribute, new Object[] {
                    currentSCCIndex
                });
            } while(w != v);
        }
    }

    protected HashMap data;
    protected int index;
    protected Stack S;
    protected IndexGenerator sccIndex;
    protected String sccAttribute;
    protected Graph graph;
}
