// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseGenerator.java

package org.graphstream.algorithm.generator;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.stream.SourceBase;

// Referenced classes of package org.graphstream.algorithm.generator:
//            Generator

public abstract class BaseGenerator extends SourceBase
    implements Generator
{

    public BaseGenerator()
    {
        this(false, false);
    }

    public BaseGenerator(boolean directed, boolean randomlyDirectedEdges)
    {
        super(String.format("generator-%08x", new Object[] {
            Integer.valueOf(generatorId++)
        }));
        this.directed = false;
        randomlyDirected = false;
        nodeAttributes = new ArrayList();
        edgeAttributes = new ArrayList();
        nodeAttributeRange = new double[2];
        edgeAttributeRange = new double[2];
        random = new Random();
        addNodeLabels = false;
        addEdgeLabels = false;
        setDirectedEdges(directed, randomlyDirectedEdges);
        nodeAttributeRange[0] = 0.0D;
        nodeAttributeRange[1] = 1.0D;
        edgeAttributeRange[0] = 0.0D;
        edgeAttributeRange[1] = 1.0D;
    }

    public BaseGenerator(boolean directed, boolean randomlyDirectedEdges, String nodeAttribute, String edgeAttribute)
    {
        this(directed, randomlyDirectedEdges);
        addNodeAttribute(nodeAttribute);
        addEdgeAttribute(edgeAttribute);
    }

    public void end()
    {
        clearKeptData();
    }

    public void setRandomSeed(long seed)
    {
        random.setSeed(seed);
    }

    public void addNodeLabels(boolean on)
    {
        addNodeLabels = on;
    }

    public void addEdgeLabels(boolean on)
    {
        addEdgeLabels = on;
    }

    public void setDirectedEdges(boolean directed, boolean randomly)
    {
        this.directed = directed;
        if(directed && randomly)
            randomlyDirected = randomly;
    }

    public void addNodeAttribute(String name)
    {
        nodeAttributes.add(name);
    }

    public void removeNodeAttribute(String name)
    {
        int pos = nodeAttributes.indexOf(name);
        if(pos >= 0)
            nodeAttributes.remove(pos);
    }

    public void addEdgeAttribute(String name)
    {
        edgeAttributes.add(name);
    }

    public void removeEdgeAttribute(String name)
    {
        int pos = edgeAttributes.indexOf(name);
        if(pos >= 0)
            edgeAttributes.remove(pos);
    }

    public void setNodeAttributesRange(double low, double hi)
    {
        nodeAttributeRange[0] = low;
        nodeAttributeRange[1] = hi;
    }

    public void setEdgeAttributesRange(double low, double hi)
    {
        edgeAttributeRange[0] = low;
        edgeAttributeRange[1] = hi;
    }

    public void setUseInternalGraph(boolean on)
    {
        useInternalGraph = on;
        if(!on && internalGraph != null)
        {
            internalGraph.clear();
            internalGraph = null;
        }
        if(on && internalGraph == null)
        {
            internalGraph = new AdjacencyListGraph((new StringBuilder()).append(getClass().getName()).append("-internal_graph").toString());
            internalGraph.setStrict(false);
        }
    }

    public boolean isUsingInternalGraph()
    {
        return useInternalGraph;
    }

    protected void addNode(String id, double x, double y)
    {
        addNode(id);
        sendNodeAttributeAdded(sourceId, id, "xy", new Double[] {
            new Double(x), new Double(y)
        });
        if(useInternalGraph)
            internalGraph.getNode(id).addAttribute("xy", new Object[] {
                new Double[] {
                    new Double(x), new Double(y)
                }
            });
    }

    protected void addNode(String id)
    {
        sendNodeAdded(sourceId, id);
        if(addNodeLabels)
            sendNodeAttributeAdded(sourceId, id, "label", id);
        if(useInternalGraph)
            internalGraph.addNode(id);
        Iterator i$ = nodeAttributes.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String attr = (String)i$.next();
            double value = random.nextDouble() * (nodeAttributeRange[1] - nodeAttributeRange[0]) + nodeAttributeRange[0];
            sendNodeAttributeAdded(sourceId, id, attr, Double.valueOf(value));
            if(useInternalGraph)
                internalGraph.getNode(id).addAttribute(attr, new Object[] {
                    Double.valueOf(value)
                });
        } while(true);
    }

    protected void delNode(String id)
    {
        if(useInternalGraph)
            internalGraph.removeNode(id);
        sendNodeRemoved(sourceId, id);
    }

    protected void addEdge(String id, String from, String to)
    {
        if(directed && randomlyDirected && random.nextFloat() > 0.5F)
        {
            String tmp = from;
            from = to;
            to = tmp;
        }
        if(id == null)
            id = (new StringBuilder()).append(from).append("_").append(to).toString();
        sendEdgeAdded(sourceId, id, from, to, directed);
        if(useInternalGraph)
            internalGraph.addEdge(id, from, to, directed);
        if(addEdgeLabels)
            sendEdgeAttributeAdded(sourceId, id, "label", id);
        Iterator i$ = edgeAttributes.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String attr = (String)i$.next();
            double value = random.nextDouble() * (edgeAttributeRange[1] - edgeAttributeRange[0]) + edgeAttributeRange[0];
            sendEdgeAttributeAdded(sourceId, id, attr, Double.valueOf(value));
            if(useInternalGraph)
                internalGraph.getEdge(id).addAttribute(attr, new Object[] {
                    Double.valueOf(value)
                });
        } while(true);
    }

    protected void delEdge(String edgeId)
    {
        sendEdgeRemoved(sourceId, edgeId);
        if(useInternalGraph)
            internalGraph.removeEdge(edgeId);
    }

    protected void clearKeptData()
    {
        if(useInternalGraph)
            internalGraph.clear();
    }

    protected boolean directed;
    protected boolean randomlyDirected;
    protected ArrayList nodeAttributes;
    protected ArrayList edgeAttributes;
    protected double nodeAttributeRange[];
    protected double edgeAttributeRange[];
    protected Random random;
    protected boolean addNodeLabels;
    protected boolean addEdgeLabels;
    private boolean useInternalGraph;
    protected Graph internalGraph;
    private static volatile int generatorId;
}
