// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DorogovtsevMendesGenerator.java

package org.graphstream.algorithm.generator;

import java.util.Random;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class DorogovtsevMendesGenerator extends BaseGenerator
{

    public DorogovtsevMendesGenerator()
    {
        nodeNames = 0;
        setUseInternalGraph(true);
    }

    public DorogovtsevMendesGenerator(Random random)
    {
        this();
        this.random = random;
    }

    public void begin()
    {
        random = random != null ? random : new Random(System.currentTimeMillis());
        addNode("0");
        addNode("1");
        addNode("2");
        addEdge("0-1", "0", "1");
        addEdge("1-2", "1", "2");
        addEdge("2-0", "2", "0");
        nodeNames = 3;
    }

    public boolean nextEvents()
    {
        String name = Integer.toString(nodeNames++);
        Edge edge = Toolkit.randomEdge(internalGraph, random);
        String n0 = edge.getNode0().getId();
        String n1 = edge.getNode1().getId();
        addNode(name);
        addEdge((new StringBuilder()).append(n0).append("-").append(name).toString(), n0, name);
        addEdge((new StringBuilder()).append(n1).append("-").append(name).toString(), n1, name);
        return true;
    }

    public void end()
    {
        super.end();
    }

    protected int nodeNames;
}
