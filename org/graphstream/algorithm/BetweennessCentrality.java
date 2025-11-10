// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BetweennessCentrality.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class BetweennessCentrality
    implements Algorithm
{
    public static interface Progress
    {

        public abstract void progress(float f);
    }

    protected class BrandesNodeComparatorSmallerFirst
        implements Comparator
    {

        public int compare(Node x, Node y)
        {
            double yy = distance(y);
            double xx = distance(x);
            if(xx > yy)
                return 1;
            return xx >= yy ? 0 : -1;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Node)x0, (Node)x1);
        }

        final BetweennessCentrality this$0;

        protected BrandesNodeComparatorSmallerFirst()
        {
            this$0 = BetweennessCentrality.this;
            super();
        }
    }

    protected class BrandesNodeComparatorLargerFirst
        implements Comparator
    {

        public int compare(Node x, Node y)
        {
            double yy = distance(y);
            double xx = distance(x);
            if(xx > yy)
                return -1;
            return xx >= yy ? 0 : 1;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Node)x0, (Node)x1);
        }

        final BetweennessCentrality this$0;

        protected BrandesNodeComparatorLargerFirst()
        {
            this$0 = BetweennessCentrality.this;
            super();
        }
    }


    public BetweennessCentrality()
    {
        centralityAttributeName = "Cb";
        predAttributeName = "brandes.P";
        sigmaAttributeName = "brandes.sigma";
        distAttributeName = "brandes.d";
        deltaAttributeName = "brandes.delta";
        weightAttributeName = "weight";
        unweighted = true;
        progress = null;
        doEdges = true;
        unweighted = true;
    }

    public BetweennessCentrality(String centralityAttributeName)
    {
        this.centralityAttributeName = "Cb";
        predAttributeName = "brandes.P";
        sigmaAttributeName = "brandes.sigma";
        distAttributeName = "brandes.d";
        deltaAttributeName = "brandes.delta";
        weightAttributeName = "weight";
        unweighted = true;
        progress = null;
        doEdges = true;
        this.centralityAttributeName = centralityAttributeName;
        unweighted = true;
    }

    public BetweennessCentrality(String centralityAttributeName, String weightAttributeName)
    {
        this.centralityAttributeName = "Cb";
        predAttributeName = "brandes.P";
        sigmaAttributeName = "brandes.sigma";
        distAttributeName = "brandes.d";
        deltaAttributeName = "brandes.delta";
        this.weightAttributeName = "weight";
        unweighted = true;
        progress = null;
        doEdges = true;
        this.centralityAttributeName = centralityAttributeName;
        this.weightAttributeName = weightAttributeName;
        unweighted = false;
    }

    public String getWeightAttributeName()
    {
        return weightAttributeName;
    }

    public String getCentralityAttributeName()
    {
        return centralityAttributeName;
    }

    public void setWeightAttributeName(String weightAttributeName)
    {
        unweighted = false;
        this.weightAttributeName = weightAttributeName;
    }

    public void setWeighted()
    {
        unweighted = false;
    }

    public void setUnweighted()
    {
        unweighted = true;
    }

    public void computeEdgeCentrality(boolean on)
    {
        doEdges = on;
    }

    public void setCentralityAttributeName(String centralityAttributeName)
    {
        this.centralityAttributeName = centralityAttributeName;
    }

    public void registerProgressIndicator(Progress progress)
    {
        this.progress = progress;
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        if(graph != null)
            betweennessCentrality(graph);
    }

    public void betweennessCentrality(Graph graph)
    {
        init(graph);
        initAllNodes(graph);
        initAllEdges(graph);
        float n = graph.getNodeCount();
        float i = 0.0F;
        for(Iterator i$ = graph.iterator(); i$.hasNext();)
        {
            Node s = (Node)i$.next();
            PriorityQueue S = null;
            if(unweighted)
                S = simpleExplore(s, graph);
            else
                S = dijkstraExplore2(s, graph);
            do
            {
                if(S.isEmpty())
                    break;
                Node w = (Node)S.poll();
                Node v;
                double c;
                for(Iterator i$ = predecessorsOf(w).iterator(); i$.hasNext(); setDelta(v, delta(v) + c))
                {
                    v = (Node)i$.next();
                    c = (sigma(v) / sigma(w)) * (1.0D + delta(w));
                    if(doEdges)
                    {
                        Edge e = w.getEdgeBetween(v);
                        setCentrality(e, centrality(e) + c);
                    }
                }

                if(w != s)
                    setCentrality(w, centrality(w) + delta(w));
            } while(true);
            if(progress != null)
                progress.progress(i / n);
            i++;
        }

    }

    protected PriorityQueue simpleExplore(Node source, Graph graph)
    {
        LinkedList Q = new LinkedList();
        PriorityQueue S = new PriorityQueue(graph.getNodeCount(), new BrandesNodeComparatorLargerFirst());
        setupAllNodes(graph);
        Q.add(source);
        setSigma(source, 1.0D);
        setDistance(source, 0.0D);
        while(!Q.isEmpty()) 
        {
            Node v = (Node)Q.removeFirst();
            S.add(v);
            Iterator ww = v.getLeavingEdgeIterator();
            while(ww.hasNext()) 
            {
                Edge l = (Edge)ww.next();
                Node w = l.getOpposite(v);
                if(distance(w) == INFINITY)
                {
                    setDistance(w, distance(v) + 1.0D);
                    Q.add(w);
                }
                if(distance(w) == distance(v) + 1.0D)
                {
                    setSigma(w, sigma(w) + sigma(v));
                    addToPredecessorsOf(w, v);
                }
            }
        }
        return S;
    }

    protected PriorityQueue dijkstraExplore(Node source, Graph graph)
    {
        PriorityQueue S = new PriorityQueue(graph.getNodeCount(), new BrandesNodeComparatorLargerFirst());
        PriorityQueue Q = new PriorityQueue(graph.getNodeCount(), new BrandesNodeComparatorSmallerFirst());
        setupAllNodes(graph);
        setDistance(source, 0.0D);
        setSigma(source, 1.0D);
        Q.add(source);
        while(!Q.isEmpty()) 
        {
            Node u = (Node)Q.poll();
            if(distance(u) < 0.0D)
            {
                Q.clear();
                throw new RuntimeException("negative distance ??");
            }
            S.add(u);
            Iterator k = u.getLeavingEdgeIterator();
            while(k.hasNext()) 
            {
                Edge l = (Edge)k.next();
                Node v = l.getOpposite(u);
                double alt = distance(u) + weight(u, v);
                if(alt < distance(v))
                {
                    if(distance(v) == INFINITY)
                    {
                        setDistance(v, alt);
                        updatePriority(S, v);
                        updatePriority(Q, v);
                        Q.add(v);
                        setSigma(v, sigma(v) + sigma(u));
                    } else
                    {
                        setDistance(v, alt);
                        updatePriority(S, v);
                        updatePriority(Q, v);
                        setSigma(v, sigma(u));
                    }
                    replacePredecessorsOf(v, u);
                } else
                if(alt == distance(v))
                {
                    setSigma(v, sigma(v) + sigma(u));
                    addToPredecessorsOf(v, u);
                }
            }
        }
        return S;
    }

    protected PriorityQueue dijkstraExplore2(Node source, Graph graph)
    {
        PriorityQueue S = new PriorityQueue(graph.getNodeCount(), new BrandesNodeComparatorLargerFirst());
        PriorityQueue Q = new PriorityQueue(graph.getNodeCount(), new BrandesNodeComparatorSmallerFirst());
        setupAllNodes(graph);
        setDistance(source, 0.0D);
        setSigma(source, 1.0D);
        Q.add(source);
        while(!Q.isEmpty()) 
        {
            Node v = (Node)Q.poll();
            S.add(v);
            Iterator k = v.getLeavingEdgeIterator();
            while(k.hasNext()) 
            {
                Edge l = (Edge)k.next();
                Node w = l.getOpposite(v);
                double alt = distance(v) + weight(v, w);
                double dw = distance(w);
                if(alt < dw)
                {
                    setDistance(w, alt);
                    updatePriority(S, w);
                    updatePriority(Q, w);
                    if(dw == INFINITY)
                        Q.add(w);
                    setSigma(w, 0.0D);
                    clearPredecessorsOf(w);
                }
                if(distance(w) == alt)
                {
                    setSigma(w, sigma(w) + sigma(v));
                    addToPredecessorsOf(w, v);
                }
            }
        }
        return S;
    }

    protected void updatePriority(PriorityQueue Q, Node node)
    {
        if(Q.contains(node))
        {
            Q.remove(node);
            Q.add(node);
        }
    }

    protected double sigma(Node node)
    {
        return node.getNumber(sigmaAttributeName);
    }

    protected double distance(Node node)
    {
        return node.getNumber(distAttributeName);
    }

    protected double delta(Node node)
    {
        return node.getNumber(deltaAttributeName);
    }

    public double centrality(Element elt)
    {
        return elt.getNumber(centralityAttributeName);
    }

    protected Set predecessorsOf(Node node)
    {
        return (HashSet)node.getAttribute(predAttributeName);
    }

    protected void setSigma(Node node, double sigma)
    {
        node.setAttribute(sigmaAttributeName, new Object[] {
            Double.valueOf(sigma)
        });
    }

    protected void setDistance(Node node, double distance)
    {
        node.setAttribute(distAttributeName, new Object[] {
            Double.valueOf(distance)
        });
    }

    protected void setDelta(Node node, double delta)
    {
        node.setAttribute(deltaAttributeName, new Object[] {
            Double.valueOf(delta)
        });
    }

    public void setCentrality(Element elt, double centrality)
    {
        elt.setAttribute(centralityAttributeName, new Object[] {
            Double.valueOf(centrality)
        });
    }

    public void setWeight(Node from, Node to, double weight)
    {
        if(from.hasEdgeBetween(to.getId()))
            from.getEdgeBetween(to.getId()).setAttribute(weightAttributeName, new Object[] {
                Double.valueOf(weight)
            });
    }

    public double weight(Node from, Node to)
    {
        Edge edge = from.getEdgeBetween(to.getId());
        if(edge != null)
        {
            if(edge.hasAttribute(weightAttributeName))
                return edge.getNumber(weightAttributeName);
            else
                return 1.0D;
        } else
        {
            return 0.0D;
        }
    }

    protected void replacePredecessorsOf(Node node, Node predecessor)
    {
        HashSet set = new HashSet();
        set.add(predecessor);
        node.setAttribute(predAttributeName, new Object[] {
            set
        });
    }

    protected void addToPredecessorsOf(Node node, Node predecessor)
    {
        HashSet preds = (HashSet)node.getAttribute(predAttributeName);
        preds.add(predecessor);
    }

    protected void clearPredecessorsOf(Node node)
    {
        HashSet set = new HashSet();
        node.setAttribute(predAttributeName, new Object[] {
            set
        });
    }

    protected void initAllNodes(Graph graph)
    {
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); setCentrality(node, 0.0D))
            node = (Node)i$.next();

    }

    protected void initAllEdges(Graph graph)
    {
        if(doEdges)
        {
            Edge edge;
            for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); setCentrality(edge, 0.0D))
                edge = (Edge)i$.next();

        }
    }

    protected void setupAllNodes(Graph graph)
    {
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); setDelta(node, 0.0D))
        {
            node = (Node)i$.next();
            clearPredecessorsOf(node);
            setSigma(node, 0.0D);
            setDistance(node, INFINITY);
        }

    }

    public void cleanGraph()
    {
        cleanElement(graph.getEachEdge());
        cleanElement(graph.getEachNode());
    }

    public void cleanNodes()
    {
        cleanElement(graph.getEachNode());
    }

    public void cleanEdges()
    {
        cleanElement(graph.getEachEdge());
    }

    private void cleanElement(Iterable it)
    {
        Iterator i$ = it.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Element e = (Element)i$.next();
            if(e.hasAttribute(predAttributeName))
                e.removeAttribute(predAttributeName);
            if(e.hasAttribute(sigmaAttributeName))
                e.removeAttribute(sigmaAttributeName);
            if(e.hasAttribute(distAttributeName))
                e.removeAttribute(distAttributeName);
            if(e.hasAttribute(deltaAttributeName))
                e.removeAttribute(deltaAttributeName);
        } while(true);
    }

    protected static double INFINITY = 1000000D;
    protected String centralityAttributeName;
    protected String predAttributeName;
    protected String sigmaAttributeName;
    protected String distAttributeName;
    protected String deltaAttributeName;
    protected String weightAttributeName;
    protected boolean unweighted;
    protected Graph graph;
    protected Progress progress;
    protected boolean doEdges;

}
