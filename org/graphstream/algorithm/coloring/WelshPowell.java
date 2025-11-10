// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WelshPowell.java

package org.graphstream.algorithm.coloring;

import java.util.LinkedList;
import org.graphstream.algorithm.Algorithm;
import org.graphstream.algorithm.util.FibonacciHeap;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

public class WelshPowell
    implements Algorithm
{

    public WelshPowell(String attrName)
    {
        this.attrName = "WelshPowell.color";
        this.attrName = attrName;
    }

    public WelshPowell()
    {
        attrName = "WelshPowell.color";
    }

    public int getChromaticNumber()
    {
        return chromaticNumber;
    }

    public void setAttributeName(String attrName)
    {
        this.attrName = attrName;
    }

    public void init(Graph g)
    {
        this.g = g;
    }

    public void compute()
    {
        String attributeName = "WelshPowell.color";
        if(attrName != null)
            attributeName = attrName;
        LinkedList sortedNodes = new LinkedList();
        FibonacciHeap heap = new FibonacciHeap();
        for(int i = 0; i < g.getNodeCount(); i++)
        {
            Node n = g.getNode(i);
            heap.add(Integer.valueOf(n.getDegree()), n);
        }

        for(; !heap.isEmpty(); sortedNodes.addFirst(heap.extractMin()));
        heap = null;
        int nbColors;
        for(nbColors = 0; sortedNodes.size() > 0; nbColors++)
        {
            Node root = (Node)sortedNodes.poll();
            LinkedList myGroup = new LinkedList();
            myGroup.add(root);
            root.addAttribute(attributeName, new Object[] {
                Integer.valueOf(nbColors)
            });
            for(int i = 0; i < sortedNodes.size();)
            {
                Node p = (Node)sortedNodes.get(i);
                boolean conflict = false;
                for(int j = 0; !conflict && j < myGroup.size(); j++)
                    conflict = p.getEdgeBetween(((Node)myGroup.get(j)).getIndex()) != null;

                if(conflict)
                {
                    i++;
                } else
                {
                    p.addAttribute(attributeName, new Object[] {
                        Integer.valueOf(nbColors)
                    });
                    myGroup.add(p);
                    sortedNodes.remove(i);
                }
            }

            myGroup.clear();
        }

        chromaticNumber = nbColors;
    }

    protected String attrName;
    protected Graph g;
    protected int chromaticNumber;
}
