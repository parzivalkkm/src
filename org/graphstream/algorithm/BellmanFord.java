// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BellmanFord.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class BellmanFord
    implements Algorithm
{

    public BellmanFord(String attribute)
    {
        this(attribute, null);
    }

    public BellmanFord(String attribute, String sourceNode)
    {
        identifier = (new StringBuilder()).append(toString()).append("/BellmanFord").toString();
        source_id = sourceNode;
        weightAttribute = attribute;
    }

    public void setSource(String nodeId)
    {
        if((source_id == null || !source_id.equals(nodeId)) && graph != null)
            source = graph.getNode(nodeId);
        source_id = nodeId;
    }

    public String getSource()
    {
        return source_id;
    }

    public List getPathSetShortestPaths(Node end)
    {
        ArrayList paths = new ArrayList();
        pathSetShortestPath_facilitate(end, new Path(), paths);
        return paths;
    }

    private void pathSetShortestPath_facilitate(Node current, Path path, List paths)
    {
        Node source = graph.getNode(source_id);
        if(current != source)
        {
            Node next = null;
            ArrayList predecessors;
            for(predecessors = (ArrayList)current.getAttribute((new StringBuilder()).append(identifier).append(".predecessors").toString()); current != source && predecessors.size() == 1; predecessors = (ArrayList)current.getAttribute((new StringBuilder()).append(identifier).append(".predecessors").toString()))
            {
                Edge e = (Edge)predecessors.get(0);
                next = e.getOpposite(current);
                path.add(current, e);
                current = next;
            }

            if(current != source)
            {
                Edge e;
                Path p;
                for(Iterator i$ = predecessors.iterator(); i$.hasNext(); pathSetShortestPath_facilitate(e.getOpposite(current), p, paths))
                {
                    e = (Edge)i$.next();
                    p = path.getACopy();
                    p.add(current, e);
                }

            }
        }
        if(current == source)
            paths.add(path);
    }

    public void init(Graph graph)
    {
        this.graph = graph;
        if(getSource() != null)
            source = graph.getNode(getSource());
    }

    public void setIdentifier(String identifier)
    {
        this.identifier = identifier;
    }

    public String getIdentifier()
    {
        return identifier;
    }

    public double getShortestPathValue(Node target)
    {
        Double d = (Double)target.getAttribute((new StringBuilder()).append(identifier).append(".distance").toString());
        if(d != null)
            return d.doubleValue();
        else
            return (1.0D / 0.0D);
    }

    public Path getShortestPath(Node target)
    {
        Path p = new Path();
        if(target == source)
            return p;
        boolean noPath = false;
        for(Node v = target; v != source && !noPath;)
        {
            ArrayList list = (ArrayList)v.getAttribute((new StringBuilder()).append(identifier).append(".predecessors").toString());
            if(list == null)
            {
                noPath = true;
            } else
            {
                Edge parentEdge = (Edge)list.get(0);
                p.add(v, parentEdge);
                v = parentEdge.getOpposite(v);
            }
        }

        return p;
    }

    public void compute()
    {
        Node source = graph.getNode(source_id);
        for(Iterator i$ = graph.iterator(); i$.hasNext();)
        {
            Node n = (Node)i$.next();
            if(n == source)
                n.addAttribute((new StringBuilder()).append(identifier).append(".distance").toString(), new Object[] {
                    Double.valueOf(0.0D)
                });
            else
                n.addAttribute((new StringBuilder()).append(identifier).append(".distance").toString(), new Object[] {
                    Double.valueOf((1.0D / 0.0D))
                });
        }

label0:
        for(int i = 0; i < graph.getNodeCount(); i++)
        {
            Iterator i$ = graph.getEachEdge().iterator();
            do
            {
                if(!i$.hasNext())
                    continue label0;
                Edge e = (Edge)i$.next();
                Node n0 = e.getNode0();
                Node n1 = e.getNode1();
                Double d0 = (Double)n0.getAttribute((new StringBuilder()).append(identifier).append(".distance").toString());
                Double d1 = (Double)n1.getAttribute((new StringBuilder()).append(identifier).append(".distance").toString());
                Double we = (Double)e.getAttribute(weightAttribute);
                if(we == null)
                    throw new NumberFormatException((new StringBuilder()).append("org.graphstream.algorithm.BellmanFord: Problem with attribute \"").append(weightAttribute).append("\" on edge ").append(e).toString());
                if(d0 != null && (d1 == null || d1.doubleValue() >= d0.doubleValue() + we.doubleValue()))
                {
                    n1.addAttribute((new StringBuilder()).append(identifier).append(".distance").toString(), new Object[] {
                        Double.valueOf(d0.doubleValue() + we.doubleValue())
                    });
                    ArrayList predecessors = (ArrayList)n1.getAttribute((new StringBuilder()).append(identifier).append(".predecessors").toString());
                    if(d1 != null && d1.doubleValue() == d0.doubleValue() + we.doubleValue())
                    {
                        if(predecessors == null)
                            predecessors = new ArrayList();
                    } else
                    {
                        predecessors = new ArrayList();
                    }
                    if(!predecessors.contains(e))
                        predecessors.add(e);
                    n1.addAttribute((new StringBuilder()).append(identifier).append(".predecessors").toString(), new Object[] {
                        predecessors
                    });
                }
            } while(true);
        }

        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext();)
        {
            Edge e = (Edge)i$.next();
            Node n0 = e.getNode0();
            Node n1 = e.getNode1();
            Double d0 = (Double)n0.getAttribute((new StringBuilder()).append(identifier).append(".distance").toString());
            Double d1 = (Double)n1.getAttribute((new StringBuilder()).append(identifier).append(".distance").toString());
            Double we = (Double)e.getAttribute(weightAttribute);
            if(we == null)
                throw new NumberFormatException(String.format("%s: Problem with attribute \"%s\" on edge \"%s\"", new Object[] {
                    org/graphstream/algorithm/BellmanFord.getName(), weightAttribute, e.getId()
                }));
            if(d1.doubleValue() > d0.doubleValue() + we.doubleValue())
                throw new NumberFormatException(String.format("%s: Problem: negative weight, cycle detected on edge \"%s\"", new Object[] {
                    org/graphstream/algorithm/BellmanFord.getName(), e.getId()
                }));
        }

    }

    protected Graph graph;
    protected String source_id;
    protected Node source;
    protected String identifier;
    protected String weightAttribute;
}
