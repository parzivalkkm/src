// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomEuclideanGenerator.java

package org.graphstream.algorithm.generator;

import java.io.PrintStream;
import java.util.Iterator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.stream.Pipe;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class RandomEuclideanGenerator extends BaseGenerator
    implements Pipe
{

    public RandomEuclideanGenerator()
    {
        nodeNames = 0;
        dimension = 2;
        threshold = 0.10000000000000001D;
        initDimension(2);
        setUseInternalGraph(true);
    }

    public RandomEuclideanGenerator(int dimension)
    {
        nodeNames = 0;
        this.dimension = 2;
        threshold = 0.10000000000000001D;
        initDimension(dimension);
        setUseInternalGraph(true);
    }

    public RandomEuclideanGenerator(int dimension, boolean directed, boolean randomlyDirectedEdges)
    {
        super(directed, randomlyDirectedEdges);
        nodeNames = 0;
        this.dimension = 2;
        threshold = 0.10000000000000001D;
        initDimension(dimension);
        setUseInternalGraph(true);
    }

    public RandomEuclideanGenerator(int dimension, boolean directed, boolean randomlyDirectedEdges, String nodeAttribute, String edgeAttribute)
    {
        super(directed, randomlyDirectedEdges, nodeAttribute, edgeAttribute);
        nodeNames = 0;
        this.dimension = 2;
        threshold = 0.10000000000000001D;
        initDimension(dimension);
        setUseInternalGraph(true);
    }

    private void initDimension(int dimension)
    {
        this.dimension = dimension;
        super.setNodeAttributesRange(0.0D, 1.0D);
        if(dimension > 0)
        {
            if(dimension == 2)
            {
                super.addNodeAttribute("x");
                super.addNodeAttribute("y");
            } else
            if(dimension == 3)
            {
                super.addNodeAttribute("x");
                super.addNodeAttribute("y");
                super.addNodeAttribute("z");
            } else
            {
                for(int i = 0; i < dimension; i++)
                    super.addNodeAttribute((new StringBuilder()).append("x").append(i).toString());

            }
        } else
        {
            System.err.println("dimension has to be higher that zero");
        }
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
            if(!id.equals(n.getId()) && distance(id, n.getId()) < threshold)
                addEdge((new StringBuilder()).append(id).append("-").append(n.getId()).toString(), id, n.getId());
        } while(true);
        return true;
    }

    public void end()
    {
        super.end();
    }

    private double distance(String n1, String n2)
    {
        double d = 0.0D;
        if(dimension == 2)
        {
            double x1 = internalGraph.getNode(n1).getNumber("x");
            double y1 = internalGraph.getNode(n1).getNumber("y");
            double x2 = internalGraph.getNode(n2).getNumber("x");
            double y2 = internalGraph.getNode(n2).getNumber("y");
            d = Math.pow(x1 - x2, 2D) + Math.pow(y1 - y2, 2D);
        } else
        if(dimension == 3)
        {
            double x1 = internalGraph.getNode(n1).getNumber("x");
            double y1 = internalGraph.getNode(n1).getNumber("y");
            double x2 = internalGraph.getNode(n2).getNumber("x");
            double y2 = internalGraph.getNode(n2).getNumber("y");
            double z1 = internalGraph.getNode(n1).getNumber("z");
            double z2 = internalGraph.getNode(n2).getNumber("z");
            d = Math.pow(z1 - z2, 2D) + Math.pow(x1 - x2, 2D) + Math.pow(y1 - y2, 2D);
        } else
        {
            for(int i = 0; i < dimension; i++)
            {
                double xi1 = internalGraph.getNode(n1).getNumber((new StringBuilder()).append("x").append(i).toString());
                double xi2 = internalGraph.getNode(n2).getNumber((new StringBuilder()).append("x").append(i).toString());
                d += Math.pow(xi1 - xi2, 2D);
            }

        }
        return Math.sqrt(d);
    }

    public void setThreshold(double threshold)
    {
        if(threshold <= 1.0D && threshold >= 0.0D)
            this.threshold = threshold;
    }

    protected void nodeAttributeHandling(String nodeId, String key, Object val)
    {
        if(key != null && key.matches("x|y|z") && (val instanceof Float))
        {
            int i = key.charAt(0) - 120;
            if(i < dimension)
                internalGraph.getNode(nodeId).addAttribute(key, new Object[] {
                    val
                });
        }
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

    public void graphAttributeAdded(String s, long l, String s1, Object obj)
    {
    }

    public void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
    {
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        nodeAttributeHandling(nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        nodeAttributeHandling(nodeId, attribute, newValue);
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAdded(String s, long l, String s1, String s2, String s3, boolean flag)
    {
    }

    public void edgeRemoved(String s, long l, String s1)
    {
    }

    public void graphCleared(String s, long l)
    {
    }

    public void nodeAdded(String s, long l, String s1)
    {
    }

    public void nodeRemoved(String s, long l, String s1)
    {
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    protected int nodeNames;
    protected int dimension;
    protected double threshold;
}
