// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConnectivityMeasure.java

package org.graphstream.algorithm.measure;

import java.util.*;
import org.graphstream.algorithm.Algorithm;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.algorithm.flow.EdmondsKarpAlgorithm;
import org.graphstream.graph.*;
import org.graphstream.stream.Sink;
import org.graphstream.stream.SinkAdapter;

public class ConnectivityMeasure
{
    private static class StepTrigger extends SinkAdapter
    {

        public void stepBegins(String sourceId, long timeId, double step)
        {
            algo.compute();
        }

        Algorithm algo;

        StepTrigger(Algorithm algo)
        {
            this.algo = algo;
        }
    }

    public static class EdgeConnectivityMeasure
        implements DynamicAlgorithm
    {

        public int getEdgeConnectivity()
        {
            return edgeConnectivity;
        }

        public void compute()
        {
            edgeConnectivity = ConnectivityMeasure.getEdgeConnectivity(g);
        }

        public void init(Graph graph)
        {
            g = graph;
            g.addSink(trigger);
        }

        public void terminate()
        {
            g.removeSink(trigger);
        }

        protected Graph g;
        protected int edgeConnectivity;
        protected Sink trigger;

        public EdgeConnectivityMeasure()
        {
            g = null;
            edgeConnectivity = -1;
            trigger = new StepTrigger(this);
        }
    }

    public static class VertexConnectivityMeasure
        implements DynamicAlgorithm
    {

        public int getVertexConnectivity()
        {
            return vertexConnectivity;
        }

        public void compute()
        {
            vertexConnectivity = ConnectivityMeasure.getVertexConnectivity(g);
        }

        public void init(Graph graph)
        {
            g = graph;
            g.addSink(trigger);
        }

        public void terminate()
        {
            g.removeSink(trigger);
        }

        protected Graph g;
        protected int vertexConnectivity;
        protected Sink trigger;

        public VertexConnectivityMeasure()
        {
            g = null;
            vertexConnectivity = -1;
            trigger = new StepTrigger(this);
        }
    }

    private static class KIndexesArray
    {

        public boolean next()
        {
            int i;
            for(i = k - 1; i >= 0 && data[i] >= n - (k - 1 - i); i--);
            if(i >= 0)
            {
                data[i]++;
                for(int j = i + 1; j < k; j++)
                    data[j] = data[j - 1] + 1;

                return true;
            } else
            {
                return false;
            }
        }

        public int get(int i)
        {
            return data[i];
        }

        final int data[];
        final int k;
        final int n;

        public KIndexesArray(int k, int n)
        {
            this.k = k;
            this.n = n;
            data = new int[k];
            for(int i = 0; i < k; i++)
                data[i] = i;

        }
    }


    public ConnectivityMeasure()
    {
    }

    public static int getVertexConnectivity(Graph g)
    {
        int current = 0x80000000;
        for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext();)
        {
            Node n = (Node)i$.next();
            current = Math.max(current, n.getDegree());
        }

        boolean isCurrentConnected = isKVertexConnected(g, current);
        int previous;
        boolean isPreviousConnected;
        do
        {
            isPreviousConnected = isCurrentConnected;
            previous = current;
            if(isPreviousConnected)
                current = previous + 1;
            else
                current = previous - 1;
            isCurrentConnected = isKVertexConnected(g, current);
        } while((!isPreviousConnected || isCurrentConnected || previous != current - 1) && (isPreviousConnected || !isCurrentConnected || previous != current + 1));
        if(!isPreviousConnected)
            return current;
        else
            return previous;
    }

    public static int getEdgeConnectivity(Graph g)
    {
        int k = 0x7fffffff;
        EdmondsKarpAlgorithm flow = new EdmondsKarpAlgorithm();
        if(g.getNodeCount() < 2)
            return 0;
        for(int u = 0; u < g.getNodeCount() - 1; u++)
        {
            for(int v = u + 1; v < g.getNodeCount(); v++)
            {
                flow.init(g, g.getNode(u).getId(), g.getNode(v).getId());
                flow.setAllCapacities(1.0D);
                flow.compute();
                k = Math.min(k, (int)flow.getMaximumFlow());
            }

        }

        return k;
    }

    public static boolean isKVertexConnected(Graph g, int k)
    {
        Node tuple[] = getKDisconnectingNodeTuple(g, k - 1);
        return tuple == null;
    }

    public static boolean isKEdgeConnected(Graph g, int k)
    {
        Edge tuple[] = getKDisconnectingEdgeTuple(g, k - 1);
        return tuple == null;
    }

    public static Node[] getKDisconnectingNodeTuple(Graph g, int k)
    {
        LinkedList toVisit = new LinkedList();
        boolean visited[] = new boolean[g.getNodeCount()];
        HashSet removed = new HashSet();
        KIndexesArray karray = new KIndexesArray(k, g.getNodeCount());
        if(k >= g.getNodeCount())
            return (Node[])g.getNodeSet().toArray(new Node[g.getNodeCount()]);
        do
        {
            toVisit.clear();
            removed.clear();
            Arrays.fill(visited, false);
            for(int j = 0; j < k; j++)
                removed.add(Integer.valueOf(karray.get(j)));

            for(int j = 0; toVisit.size() == 0; j++)
                if(!removed.contains(Integer.valueOf(j)))
                    toVisit.add(Integer.valueOf(j));

            while(toVisit.size() > 0) 
            {
                Node n = g.getNode(((Integer)toVisit.poll()).intValue());
                Iterator it = n.getNeighborNodeIterator();
                visited[n.getIndex()] = true;
                while(it.hasNext()) 
                {
                    Node o = (Node)it.next();
                    Integer index = Integer.valueOf(o.getIndex());
                    if(!visited[index.intValue()] && !toVisit.contains(index) && !removed.contains(index))
                        toVisit.add(index);
                }
            }
            for(int i = 0; i < visited.length; i++)
                if(!visited[i] && !removed.contains(Integer.valueOf(i)))
                {
                    Node tuple[] = new Node[k];
                    for(int j = 0; j < k; j++)
                        tuple[j] = g.getNode(karray.get(j));

                    return tuple;
                }

        } while(karray.next());
        return null;
    }

    public static Edge[] getKDisconnectingEdgeTuple(Graph g, int k)
    {
        LinkedList toVisit = new LinkedList();
        boolean visited[] = new boolean[g.getNodeCount()];
        HashSet removed = new HashSet();
        KIndexesArray karray = new KIndexesArray(k, g.getNodeCount());
        int minDegree = 0x7fffffff;
        Node nodeWithMinDegree = null;
        if(k >= g.getEdgeCount())
            return (Edge[])g.getEdgeSet().toArray(new Edge[g.getEdgeCount()]);
        for(int i = 0; i < g.getNodeCount(); i++)
        {
            Node n = g.getNode(i);
            if(n.getDegree() < minDegree)
            {
                minDegree = n.getDegree();
                nodeWithMinDegree = n;
            }
        }

        if(k > minDegree)
        {
            Edge tuple[] = new Edge[minDegree];
            for(int i = 0; i < minDegree; i++)
                tuple[i] = nodeWithMinDegree.getEdge(i);

            return tuple;
        }
        do
        {
            toVisit.clear();
            removed.clear();
            Arrays.fill(visited, false);
            for(int j = 0; j < k; j++)
                removed.add(Integer.valueOf(karray.get(j)));

            toVisit.add(Integer.valueOf(0));
            while(toVisit.size() > 0) 
            {
                Node n = g.getNode(((Integer)toVisit.poll()).intValue());
                Iterator it = n.iterator();
                visited[n.getIndex()] = true;
                while(it.hasNext()) 
                {
                    Edge e = (Edge)it.next();
                    Node o = e.getOpposite(n);
                    Integer index = Integer.valueOf(o.getIndex());
                    if(!visited[index.intValue()] && !toVisit.contains(index) && !removed.contains(Integer.valueOf(e.getIndex())))
                        toVisit.add(index);
                }
            }
            for(int i = 0; i < visited.length; i++)
                if(!visited[i])
                {
                    Edge tuple[] = new Edge[k];
                    for(int j = 0; j < k; j++)
                        tuple[j] = g.getEdge(karray.get(j));

                    return tuple;
                }

        } while(karray.next());
        return null;
    }
}
