// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommunityMeasure.java

package org.graphstream.algorithm.measure;

import java.util.HashMap;
import java.util.HashSet;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.stream.SinkAdapter;

public abstract class CommunityMeasure extends SinkAdapter
    implements DynamicAlgorithm
{

    public CommunityMeasure(String marker)
    {
        graphChanged = true;
        this.marker = marker;
    }

    public double getLastComputedValue()
    {
        return M;
    }

    public double getMeasure()
    {
        compute();
        return M;
    }

    public void init(Graph graph)
    {
        if(graph != this.graph)
        {
            if(this.graph != null)
                this.graph.removeSink(this);
            this.graph = graph;
            if(this.graph != null)
            {
                this.graph.addSink(this);
                initialize();
            }
        }
    }

    public abstract void compute();

    public void terminate()
    {
    }

    protected void initialize()
    {
        communities = Toolkit.communities(graph, marker);
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        Node n = graph.getNode(nodeId);
        assignNode(nodeId, n.getAttribute(marker), communities);
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        Node n = graph.getNode(nodeId);
        unassignNode(nodeId, n.getAttribute(marker), communities);
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        graphChanged = true;
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        graphChanged = true;
    }

    public void graphCleared(String graphId, long timeId)
    {
        graphChanged = true;
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        nodeAttributeChanged(graphId, timeId, nodeId, attribute, null, value);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals(marker) && oldValue != newValue)
        {
            unassignNode(nodeId, oldValue, communities);
            assignNode(nodeId, newValue, communities);
        }
    }

    protected void assignNode(String nodeId, Object newValue, HashMap assignment)
    {
        Node node = graph.getNode(nodeId);
        if(node != null)
        {
            Object communityKey = newValue;
            if(communityKey == null)
                communityKey = "NULL_COMMUNITY";
            HashSet community = (HashSet)assignment.get(communityKey);
            if(community == null)
            {
                community = new HashSet();
                assignment.put(communityKey, community);
            }
            community.add(node);
            graphChanged = true;
        }
    }

    protected void unassignNode(String nodeId, Object oldValue, HashMap assignment)
    {
        Node node = graph.getNode(nodeId);
        if(node != null)
        {
            Object communityKey = oldValue;
            if(communityKey == null)
                communityKey = "NULL_COMMUNITY";
            HashSet community = (HashSet)assignment.get(communityKey);
            if(!$assertionsDisabled && community == null)
                throw new AssertionError("Removing a node that was not placed in any community !!");
            if(community != null)
            {
                community.remove(node);
                if(community.size() == 0)
                    assignment.remove(communityKey);
            }
            graphChanged = true;
        }
    }

    protected Graph graph;
    protected String marker;
    protected HashMap communities;
    protected boolean graphChanged;
    protected double M;
    static final boolean $assertionsDisabled = !org/graphstream/algorithm/measure/CommunityMeasure.desiredAssertionStatus();

}
