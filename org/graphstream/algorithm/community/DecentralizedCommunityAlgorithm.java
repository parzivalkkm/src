// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecentralizedCommunityAlgorithm.java

package org.graphstream.algorithm.community;

import java.util.*;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.graph.*;
import org.graphstream.stream.Sink;

// Referenced classes of package org.graphstream.algorithm.community:
//            Community

public abstract class DecentralizedCommunityAlgorithm
    implements DynamicAlgorithm, Sink
{

    public DecentralizedCommunityAlgorithm()
    {
        graphChanged = true;
        staticMode = false;
    }

    public DecentralizedCommunityAlgorithm(Graph graph)
    {
        this();
        init(graph);
    }

    public DecentralizedCommunityAlgorithm(Graph graph, String marker)
    {
        this();
        setMarker(marker);
        init(graph);
    }

    public void init(Graph graph, String marker)
    {
        setMarker(marker);
        init(graph);
    }

    public void init(Graph graph)
    {
        if(marker == null)
            setMarker(null);
        this.graph = graph;
        if(rng == null)
            rng = new Random();
    }

    public void terminate()
    {
    }

    public void staticMode()
    {
        staticMode = true;
    }

    public void setMarker(String marker)
    {
        if(marker == null)
            nonUniqueMarker = "community";
        else
            nonUniqueMarker = marker;
        this.marker = (new StringBuilder()).append(toString()).append(".").append(nonUniqueMarker).toString();
    }

    public String getMarker()
    {
        return marker;
    }

    public void setRandom(Random rng)
    {
        this.rng = rng;
    }

    public Random getRandom()
    {
        return rng;
    }

    public void compute()
    {
        if(graphChanged)
        {
            ArrayList nodeSet = new ArrayList(graph.getNodeSet());
            Collections.shuffle(nodeSet, rng);
            Node node;
            for(Iterator i$ = nodeSet.iterator(); i$.hasNext(); updateDisplayClass(node))
            {
                node = (Node)i$.next();
                computeNode(node);
            }

            graphChanged = staticMode;
        }
    }

    public abstract void computeNode(Node node);

    protected void originateCommunity(Node node)
    {
        node.addAttribute(marker, new Object[] {
            new Community()
        });
    }

    protected void updateDisplayClass(Node node)
    {
        node.setAttribute("ui.class", new Object[] {
            (new StringBuilder()).append(nonUniqueMarker).append("_").append(((Community)node.getAttribute(marker)).getId()).toString()
        });
    }

    public void attributeChanged(Element element1, String s, Object obj, Object obj1)
    {
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        graphChanged = true;
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        graphChanged = true;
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

    public void stepBegins(String s, long l, double d)
    {
    }

    public void graphAttributeAdded(String s, long l, String s1, Object obj)
    {
    }

    public void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
    {
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        nodeAttributeChanged(graphId, timeId, nodeId, attribute, null, value);
    }

    public void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    protected Graph graph;
    protected String marker;
    protected String nonUniqueMarker;
    protected boolean graphChanged;
    protected boolean staticMode;
    protected Random rng;
}
