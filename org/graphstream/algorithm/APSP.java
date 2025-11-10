// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   APSP.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class APSP extends SinkAdapter
    implements Algorithm
{
    public static interface Progress
    {

        public abstract void progress(double d);
    }

    public static class TargetPath
    {

        public Node target;
        public double distance;
        public APSPInfo passBy;

        public TargetPath(Node other, double distance, APSPInfo passBy)
        {
            target = other;
            this.distance = distance;
            this.passBy = passBy;
        }
    }

    public static class APSPInfo
    {

        public String getNodeId()
        {
            return source.getId();
        }

        public double getLengthTo(String other)
        {
            if(targets.containsKey(other))
                return ((TargetPath)targets.get(other)).distance;
            else
                return -1D;
        }

        public double getMinimumLength()
        {
            return minLength;
        }

        public double getMaximumLength()
        {
            return maxLength;
        }

        public void setLengthTo(APSPInfo other, double length, APSPInfo passBy)
        {
            targets.put(other.source.getId(), new TargetPath(other.source, length, passBy));
            if(length < minLength)
                minLength = length;
            if(length > maxLength)
                maxLength = length;
        }

        public Path getShortestPathTo(String other)
        {
            TargetPath tpath = (TargetPath)targets.get(other);
            if(tpath != null)
            {
                Path path = new Path();
                ArrayList nodePath = new ArrayList();
                nodePath.add(source);
                nodePath.add(tpath.target);
                expandPath(1, this, tpath, nodePath);
                for(int i = 0; i < nodePath.size() - 1; i++)
                    path.add((Node)nodePath.get(i), ((Node)nodePath.get(i)).getEdgeToward(((Node)nodePath.get(i + 1)).getId()));

                return path;
            } else
            {
                return null;
            }
        }

        protected int expandPath(int pos, APSPInfo source, TargetPath path, ArrayList nodePath)
        {
            if(path.passBy != null)
            {
                nodePath.add(pos, path.passBy.source);
                TargetPath path1 = (TargetPath)source.targets.get(path.passBy.source.getId());
                TargetPath path2 = (TargetPath)path.passBy.targets.get(path.target.getId());
                int added1 = expandPath(pos, source, path1, nodePath);
                int added2 = expandPath(pos + 1 + added1, path.passBy, path2, nodePath);
                return added1 + added2 + 1;
            } else
            {
                return 0;
            }
        }

        public static final String ATTRIBUTE_NAME = "APSPInfo";
        public Node source;
        public double maxLength;
        public double minLength;
        public HashMap targets;

        public APSPInfo(Node node, String weightAttributeName, boolean directed)
        {
            maxLength = 4.9406564584124654E-324D;
            minLength = 1.7976931348623157E+308D;
            targets = new HashMap();
            double weight = 1.0D;
            Iterable edges = node.getLeavingEdgeSet();
            source = node;
            if(!directed)
                edges = node.getEdgeSet();
            Node other;
            for(Iterator i$ = edges.iterator(); i$.hasNext(); targets.put(other.getId(), new TargetPath(other, weight, null)))
            {
                Edge edge = (Edge)i$.next();
                other = edge.getOpposite(node);
                if(edge.hasAttribute(weightAttributeName))
                    weight = edge.getNumber(weightAttributeName);
            }

        }
    }


    public APSP()
    {
        this(null);
    }

    public APSP(Graph graph)
    {
        this(graph, "weight", true);
    }

    public APSP(Graph graph, String weightAttributeName, boolean directed)
    {
        graphChanged = false;
        this.directed = true;
        progress = null;
        this.graph = graph;
        this.weightAttributeName = weightAttributeName;
        this.directed = directed;
        init(graph);
    }

    public boolean isDirected()
    {
        return directed;
    }

    public String getWeightAttributeName()
    {
        return weightAttributeName;
    }

    public Graph getGraph()
    {
        return graph;
    }

    public void setDirected(boolean on)
    {
        directed = on;
    }

    public void registerProgressIndicator(Progress progress)
    {
        this.progress = progress;
    }

    public void setWeightAttributeName(String name)
    {
        weightAttributeName = name;
    }

    public void init(Graph graph)
    {
        if(this.graph != null)
            this.graph.removeSink(this);
        this.graph = graph;
        if(this.graph != null)
        {
            graphChanged = true;
            this.graph.addSink(this);
        }
    }

    public void compute()
    {
        if(graphChanged)
        {
            ArrayList nodeList = new ArrayList();
            Node node;
            for(Iterator i$ = graph.iterator(); i$.hasNext(); nodeList.add(node))
            {
                node = (Node)i$.next();
                node.addAttribute("APSPInfo", new Object[] {
                    new APSPInfo(node, weightAttributeName, directed)
                });
            }

            double prog = 0.0D;
            double max = nodeList.size();
            max *= max;
            for(Iterator i$ = nodeList.iterator(); i$.hasNext();)
            {
                Node k = (Node)i$.next();
                Iterator i$ = nodeList.iterator();
                while(i$.hasNext()) 
                {
                    Node i = (Node)i$.next();
                    Iterator i$ = nodeList.iterator();
                    do
                    {
                        if(!i$.hasNext())
                            break;
                        Node j = (Node)i$.next();
                        APSPInfo I = (APSPInfo)i.getAttribute("APSPInfo", org/graphstream/algorithm/APSP$APSPInfo);
                        APSPInfo J = (APSPInfo)j.getAttribute("APSPInfo", org/graphstream/algorithm/APSP$APSPInfo);
                        APSPInfo K = (APSPInfo)k.getAttribute("APSPInfo", org/graphstream/algorithm/APSP$APSPInfo);
                        double Dij = I.getLengthTo(J.source.getId());
                        double Dik = I.getLengthTo(K.source.getId());
                        double Dkj = K.getLengthTo(J.source.getId());
                        if(Dik >= 0.0D && Dkj >= 0.0D)
                        {
                            double sum = Dik + Dkj;
                            if(Dij >= 0.0D)
                            {
                                if(sum < Dij)
                                    I.setLengthTo(J, sum, K);
                            } else
                            {
                                I.setLengthTo(J, sum, K);
                            }
                        }
                    } while(true);
                    if(progress != null)
                        progress.progress(prog / max);
                    prog++;
                }
            }

        }
        graphChanged = false;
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

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(attribute.equals(weightAttributeName))
            graphChanged = true;
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object value)
    {
        if(attribute.equals(weightAttributeName))
            graphChanged = true;
    }

    protected Graph graph;
    protected boolean graphChanged;
    protected boolean directed;
    protected String weightAttributeName;
    protected Progress progress;
}
