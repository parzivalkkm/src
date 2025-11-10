// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphSpells.java

package org.graphstream.util.cumulative;

import java.io.PrintStream;
import java.util.*;
import java.util.logging.Logger;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.stream.Sink;

// Referenced classes of package org.graphstream.util.cumulative:
//            CumulativeSpells, CumulativeAttributes

public class GraphSpells
    implements Sink
{
    public static class EdgeData
    {

        public String getSource()
        {
            return source;
        }

        public String getTarget()
        {
            return target;
        }

        public boolean isDirected()
        {
            return directed;
        }

        String source;
        String target;
        boolean directed;

        public EdgeData()
        {
        }
    }


    public GraphSpells()
    {
        graph = new CumulativeSpells();
        graphAttributes = new CumulativeAttributes(0.0D);
        nodes = new HashMap();
        nodesAttributes = new HashMap();
        edges = new HashMap();
        edgesAttributes = new HashMap();
        edgesData = new HashMap();
        date = (0.0D / 0.0D);
    }

    public Iterable getNodes()
    {
        return nodes.keySet();
    }

    public Iterable getEdges()
    {
        return edges.keySet();
    }

    public CumulativeSpells getNodeSpells(String nodeId)
    {
        return (CumulativeSpells)nodes.get(nodeId);
    }

    public CumulativeAttributes getNodeAttributes(String nodeId)
    {
        return (CumulativeAttributes)nodesAttributes.get(nodeId);
    }

    public CumulativeSpells getEdgeSpells(String edgeId)
    {
        return (CumulativeSpells)edges.get(edgeId);
    }

    public CumulativeAttributes getEdgeAttributes(String edgeId)
    {
        return (CumulativeAttributes)edgesAttributes.get(edgeId);
    }

    public EdgeData getEdgeData(String edgeId)
    {
        return (EdgeData)edgesData.get(edgeId);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        date = step;
        graphAttributes.updateDate(step);
        graph.updateCurrentSpell(step);
        String id;
        for(Iterator i$ = nodes.keySet().iterator(); i$.hasNext(); ((CumulativeAttributes)nodesAttributes.get(id)).updateDate(step))
        {
            id = (String)i$.next();
            ((CumulativeSpells)nodes.get(id)).updateCurrentSpell(step);
        }

        String id;
        for(Iterator i$ = edges.keySet().iterator(); i$.hasNext(); ((CumulativeAttributes)edgesAttributes.get(id)).updateDate(step))
        {
            id = (String)i$.next();
            ((CumulativeSpells)edges.get(id)).updateCurrentSpell(step);
        }

    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        if(!nodes.containsKey(nodeId))
        {
            nodes.put(nodeId, new CumulativeSpells());
            nodesAttributes.put(nodeId, new CumulativeAttributes(date));
        }
        ((CumulativeSpells)nodes.get(nodeId)).startSpell(date);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        if(nodes.containsKey(nodeId))
        {
            ((CumulativeSpells)nodes.get(nodeId)).closeSpell();
            ((CumulativeAttributes)nodesAttributes.get(nodeId)).remove();
        }
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        EdgeData data;
        if(!edges.containsKey(edgeId))
        {
            edges.put(edgeId, new CumulativeSpells());
            edgesAttributes.put(edgeId, new CumulativeAttributes(date));
            data = new EdgeData();
            data.source = fromNodeId;
            data.target = toNodeId;
            data.directed = directed;
            edgesData.put(edgeId, data);
        }
        ((CumulativeSpells)edges.get(edgeId)).startSpell(date);
        data = (EdgeData)edgesData.get(edgeId);
        if(!data.source.equals(fromNodeId) || !data.target.equals(toNodeId) || data.directed != directed)
            logger.warning("An edge with this id but different properties has already be created in the past.");
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        if(edges.containsKey(edgeId))
        {
            ((CumulativeSpells)edges.get(edgeId)).closeSpell();
            ((CumulativeAttributes)edgesAttributes.get(edgeId)).remove();
        }
    }

    public void graphCleared(String sourceId, long timeId)
    {
        String id;
        for(Iterator i$ = nodes.keySet().iterator(); i$.hasNext(); ((CumulativeAttributes)nodesAttributes.get(id)).remove())
        {
            id = (String)i$.next();
            ((CumulativeSpells)nodes.get(id)).closeSpell();
        }

        String id;
        for(Iterator i$ = edges.keySet().iterator(); i$.hasNext(); ((CumulativeAttributes)edgesAttributes.get(id)).remove())
        {
            id = (String)i$.next();
            ((CumulativeSpells)edges.get(id)).closeSpell();
        }

    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        graphAttributes.set(attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        graphAttributes.set(attribute, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        graphAttributes.remove(attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        ((CumulativeAttributes)nodesAttributes.get(nodeId)).set(attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        ((CumulativeAttributes)nodesAttributes.get(nodeId)).set(attribute, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        ((CumulativeAttributes)nodesAttributes.get(nodeId)).remove(attribute);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        ((CumulativeAttributes)edgesAttributes.get(edgeId)).set(attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        ((CumulativeAttributes)edgesAttributes.get(edgeId)).set(attribute, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        ((CumulativeAttributes)edgesAttributes.get(edgeId)).remove(attribute);
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        String id;
        for(Iterator i$ = nodes.keySet().iterator(); i$.hasNext(); buffer.append("node#\"").append(id).append("\" ").append(nodes.get(id)).append(" ").append(nodesAttributes.get(id)).append("\n"))
            id = (String)i$.next();

        String id;
        for(Iterator i$ = edges.keySet().iterator(); i$.hasNext(); buffer.append("edge#\"").append(id).append("\" ").append(edges.get(id)).append("\n"))
            id = (String)i$.next();

        return buffer.toString();
    }

    public static transient void main(String args[])
    {
        GraphSpells graphSpells = new GraphSpells();
        Graph g = new AdjacencyListGraph("g");
        g.addSink(graphSpells);
        g.addNode("A");
        g.addNode("B");
        g.addNode("C");
        g.stepBegins(1.0D);
        g.getNode("A").setAttribute("test1", new Object[] {
            Integer.valueOf(100)
        });
        g.addEdge("AB", "A", "B");
        g.addEdge("AC", "A", "C");
        g.stepBegins(2D);
        g.addEdge("CB", "C", "B");
        g.removeNode("A");
        g.stepBegins(3D);
        g.addNode("A");
        g.addEdge("AB", "A", "B");
        g.stepBegins(4D);
        g.removeNode("C");
        g.stepBegins(5D);
        System.out.println(graphSpells);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/util/cumulative/GraphSpells.getSimpleName());
    CumulativeSpells graph;
    CumulativeAttributes graphAttributes;
    HashMap nodes;
    HashMap nodesAttributes;
    HashMap edges;
    HashMap edgesAttributes;
    HashMap edgesData;
    double date;

}
