// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FullGenerator.java

package org.graphstream.algorithm.generator;

import java.util.Iterator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class FullGenerator extends BaseGenerator
{

    public FullGenerator()
    {
        nodeNames = 0;
        setUseInternalGraph(true);
    }

    public FullGenerator(boolean directed, boolean randomlyDirectedEdges)
    {
        super(directed, randomlyDirectedEdges);
        nodeNames = 0;
        setUseInternalGraph(true);
    }

    public FullGenerator(boolean directed, boolean randomlyDirectedEdges, String nodeAttribute, String edgeAttribute)
    {
        super(directed, randomlyDirectedEdges, nodeAttribute, edgeAttribute);
        nodeNames = 0;
        setUseInternalGraph(true);
    }

    public void begin()
    {
        String id = Integer.toString(nodeNames++);
        addNode(id);
    }

    public boolean nextEvents()
    {
        String id = Integer.toString(nodeNames++);
        addNode(id);
        Iterator i$ = internalGraph.getEachNode().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node n = (Node)i$.next();
            if(!n.getId().equals(id))
                addEdge(null, id, n.getId());
        } while(true);
        return true;
    }

    protected int nodeNames;
}
