// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowAlgorithmBase.java

package org.graphstream.algorithm.flow;

import java.io.PrintStream;
import java.util.List;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.flow:
//            FlowAlgorithm

public abstract class FlowAlgorithmBase
    implements FlowAlgorithm
{

    protected FlowAlgorithmBase()
    {
        flowGraph = null;
        capacityAttribute = null;
    }

    protected void checkArrays()
    {
        n = flowGraph.getEdgeCount();
        if(capacities == null || capacities.length < 2 * n)
        {
            capacities = new double[2 * n];
            flows = new double[2 * n];
        }
    }

    public String getFlowSourceId()
    {
        return sourceId;
    }

    public String getFlowSinkId()
    {
        return sinkId;
    }

    public void init(Graph graph)
    {
        flowGraph = graph;
        checkArrays();
    }

    public void init(Graph g, String sourceId, String sinkId)
    {
        init(g);
        this.sourceId = sourceId;
        this.sinkId = sinkId;
    }

    public double getMaximumFlow()
    {
        return maximumFlow;
    }

    public double getFlow(int uIndex, int vIndex)
    {
        Node u = flowGraph.getNode(uIndex);
        Node v = flowGraph.getNode(vIndex);
        return getFlow(u, v);
    }

    public double getFlow(String uId, String vId)
    {
        Node u = flowGraph.getNode(uId);
        Node v = flowGraph.getNode(vId);
        return getFlow(u, v);
    }

    public double getFlow(Node u, Node v)
    {
        Edge e = u.getEdgeBetween(v);
        if(e.getSourceNode() == u)
            return flows[e.getIndex()];
        else
            return flows[e.getIndex() + n];
    }

    public void setFlow(int uIndex, int vIndex, double flow)
    {
        Node u = flowGraph.getNode(uIndex);
        Node v = flowGraph.getNode(vIndex);
        setFlow(u, v, flow);
    }

    public void setFlow(String uId, String vId, double flow)
    {
        Node u = flowGraph.getNode(uId);
        Node v = flowGraph.getNode(vId);
        setFlow(u, v, flow);
    }

    public void setFlow(Node u, Node v, double flow)
    {
        Edge e = u.getEdgeBetween(v);
        if(e.getSourceNode() == u)
            flows[e.getIndex()] = flow;
        else
            flows[e.getIndex() + n] = flow;
    }

    public double getCapacity(int uIndex, int vIndex)
    {
        Node u = flowGraph.getNode(uIndex);
        Node v = flowGraph.getNode(vIndex);
        return getCapacity(u, v);
    }

    public double getCapacity(String uId, String vId)
    {
        Node u = flowGraph.getNode(uId);
        Node v = flowGraph.getNode(vId);
        return getCapacity(u, v);
    }

    public double getCapacity(Node u, Node v)
    {
        Edge e = u.getEdgeBetween(v);
        if(e == null)
            System.err.printf("no edge between %s and %s\n", new Object[] {
                u.getId(), v.getId()
            });
        if(e.getSourceNode() == u)
            return capacities[e.getIndex()];
        else
            return capacities[e.getIndex() + n];
    }

    public void setCapacity(int uIndex, int vIndex, double capacity)
    {
        Node u = flowGraph.getNode(uIndex);
        Node v = flowGraph.getNode(vIndex);
        setCapacity(u, v, capacity);
    }

    public void setCapacity(String uId, String vId, double capacity)
    {
        Node u = flowGraph.getNode(uId);
        Node v = flowGraph.getNode(vId);
        setCapacity(u, v, capacity);
    }

    public void setCapacity(Node u, Node v, double capacity)
    {
        Edge e = u.getEdgeBetween(v);
        if(e.getSourceNode() == u)
            capacities[e.getIndex()] = capacity;
        else
            capacities[e.getIndex() + n] = capacity;
    }

    public void setCapacityAttribute(String attribute)
    {
        capacityAttribute = attribute;
    }

    public String getCapacityAttribute()
    {
        return capacityAttribute;
    }

    public void setAllCapacities(double value)
    {
        for(int i = 0; i < 2 * n; i++)
            capacities[i] = value;

    }

    protected void loadCapacitiesFromAttribute()
    {
        if(capacityAttribute == null)
            return;
        for(int i = 0; i < n; i++)
        {
            capacities[i] = 0.0D;
            capacities[i + n] = 0.0D;
            Edge e = flowGraph.getEdge(i);
            if(e.hasNumber(capacityAttribute))
            {
                capacities[i] = e.getNumber(capacityAttribute);
                continue;
            }
            if(e.hasVector(capacityAttribute))
            {
                List capVect = flowGraph.getEdge(i).getVector(capacityAttribute);
                if(capVect.size() > 0)
                    capacities[i] = ((Number)capVect.get(0)).doubleValue();
                if(capVect.size() > 1)
                    capacities[i + n] = ((Number)capVect.get(1)).doubleValue();
                continue;
            }
            if(e.hasArray(capacityAttribute))
            {
                Object capArray[] = e.getArray(capacityAttribute);
                if(capArray.length > 0)
                    capacities[i] = ((Number)capArray[0]).doubleValue();
                if(capArray.length > 1)
                    capacities[i + n] = ((Number)capArray[1]).doubleValue();
                continue;
            }
            if(e.hasAttribute(capacityAttribute))
                System.err.printf("unknown capacity type \"%s\"\n", new Object[] {
                    e.getAttribute(capacityAttribute).getClass()
                });
        }

    }

    protected Graph flowGraph;
    protected int n;
    protected double capacities[];
    protected double flows[];
    protected String sourceId;
    protected String sinkId;
    protected double maximumFlow;
    protected String capacityAttribute;
}
