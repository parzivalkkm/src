// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Prim.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.algorithm.util.FibonacciHeap;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            Kruskal

public class Prim extends Kruskal
{
    protected static class Data
    {

        Edge edgeToTree;
        org.graphstream.algorithm.util.FibonacciHeap.Node fn;

        protected Data()
        {
        }
    }


    public Prim()
    {
    }

    public Prim(String weightAttribute, String flagAttribute)
    {
        super(weightAttribute, flagAttribute);
    }

    public Prim(String flagAttribute, Object flagOn, Object flagOff)
    {
        super(flagAttribute, flagOn, flagOff);
    }

    public Prim(String weightAttribute, String flagAttribute, Object flagOn, Object flagOff)
    {
        super(weightAttribute, flagAttribute, flagOn, flagOff);
    }

    protected void makeTree()
    {
        if(treeEdges == null)
            treeEdges = new LinkedList();
        else
            treeEdges.clear();
        int n = graph.getNodeCount();
        Data data[] = new Data[n];
        FibonacciHeap heap = new FibonacciHeap();
        for(int i = 0; i < n; i++)
        {
            data[i] = new Data();
            data[i].edgeToTree = null;
            data[i].fn = heap.add(Double.valueOf((1.0D / 0.0D)), graph.getNode(i));
        }

        treeWeight = 0.0D;
        while(!heap.isEmpty()) 
        {
            Node u = (Node)heap.extractMin();
            Data dataU = data[u.getIndex()];
            data[u.getIndex()] = null;
            if(dataU.edgeToTree != null)
            {
                treeEdges.add(dataU.edgeToTree);
                edgeOn(dataU.edgeToTree);
                treeWeight += ((Double)dataU.fn.getKey()).doubleValue();
                dataU.edgeToTree = null;
            }
            dataU.fn = null;
            Iterator i$ = u.iterator();
            while(i$.hasNext()) 
            {
                Edge e = (Edge)i$.next();
                Node v = e.getOpposite(u);
                Data dataV = data[v.getIndex()];
                if(dataV != null)
                {
                    double w = getWeight(e);
                    if(w < ((Double)dataV.fn.getKey()).doubleValue())
                    {
                        heap.decreaseKey(dataV.fn, Double.valueOf(w));
                        dataV.edgeToTree = e;
                    }
                }
            }
        }
    }
}
