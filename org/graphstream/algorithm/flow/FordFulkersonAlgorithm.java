// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FordFulkersonAlgorithm.java

package org.graphstream.algorithm.flow;

import java.util.LinkedList;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.flow:
//            FlowAlgorithmBase

public class FordFulkersonAlgorithm extends FlowAlgorithmBase
{

    public FordFulkersonAlgorithm()
    {
    }

    public void compute()
    {
        Node source = flowGraph.getNode(sourceId);
        Node sink = flowGraph.getNode(sinkId);
        if(source == null)
            throw new ElementNotFoundException("node \"%s\"", new Object[] {
                sourceId
            });
        if(sink == null)
            throw new ElementNotFoundException("node \"%s\"", new Object[] {
                sinkId
            });
        checkArrays();
        loadCapacitiesFromAttribute();
        for(int i = 0; i < flowGraph.getEdgeCount(); i++)
        {
            Edge e = flowGraph.getEdge(i);
            setFlow(e.getNode0(), e.getNode1(), 0.0D);
            setFlow(e.getNode1(), e.getNode0(), 0.0D);
        }

        LinkedList path = new LinkedList();
        double minCf;
        while((minCf = findPath(path, source, sink)) > 0.0D) 
        {
            for(int i = 1; i < path.size(); i++)
            {
                Node u = (Node)path.get(i - 1);
                Node v = (Node)path.get(i);
                setFlow(u, v, getFlow(u, v) + minCf);
                setFlow(v, u, getFlow(v, u) - minCf);
            }

            path.clear();
        }
        double flow = 0.0D;
        for(int i = 0; i < source.getDegree(); i++)
            flow += getFlow(source, source.getEdge(i).getOpposite(source));

        maximumFlow = flow;
    }

    protected double findPath(LinkedList path, Node source, Node target)
    {
        path.addLast(source);
        if(source == target)
            return 1.7976931348623157E+308D;
        for(int i = 0; i < source.getDegree(); i++)
        {
            Edge e = source.getEdge(i);
            Node o = e.getOpposite(source);
            double minCf;
            if(getCapacity(source, o) - getFlow(source, o) > 0.0D && !path.contains(o) && (minCf = findPath(path, o, target)) > 0.0D)
                return Math.min(minCf, getCapacity(source, o) - getFlow(source, o));
        }

        path.removeLast();
        return 0.0D;
    }
}
