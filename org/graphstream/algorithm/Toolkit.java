// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Toolkit.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.algorithm.util.RandomTools;
import org.graphstream.graph.*;
import org.graphstream.stream.GraphReplay;
import org.graphstream.ui.graphicGraph.GraphPosLengthUtils;
import org.graphstream.ui.layout.Layout;
import org.graphstream.ui.layout.springbox.implementations.SpringBox;

// Referenced classes of package org.graphstream.algorithm:
//            APSP

public class Toolkit extends GraphPosLengthUtils
{
    protected static class DegenEntry
    {

        protected void addToList(List heads)
        {
            DegenEntry oldHead = (DegenEntry)heads.get(deg);
            heads.set(deg, this);
            prev = null;
            next = oldHead;
            if(oldHead != null)
                oldHead.prev = this;
        }

        protected void removeFromList(List heads)
        {
            if(prev == null)
                heads.set(deg, next);
            else
                prev.next = next;
            if(next != null)
                next.prev = prev;
        }

        Node node;
        int deg;
        DegenEntry prev;
        DegenEntry next;

        protected DegenEntry()
        {
        }
    }

    protected static class BronKerboschIterator
        implements Iterator
    {

        protected void constructNextClique()
        {
            for(; !clique.isEmpty() && !((StackElement)stack.peek()).moreCandidates(); clique.pop())
                stack.pop();

            for(StackElement currentElement = (StackElement)stack.peek(); currentElement.moreCandidates(); currentElement = (StackElement)stack.peek())
            {
                clique.push(currentElement.currentCandidate());
                stack.push(currentElement.nextElement());
                currentElement.forward();
            }

        }

        protected void constructNextMaximalClique()
        {
            do
                constructNextClique();
            while(!clique.isEmpty() && !((StackElement)stack.peek()).excluded.isEmpty());
        }

        public boolean hasNext()
        {
            return !clique.isEmpty();
        }

        public List next()
        {
            if(clique.isEmpty())
            {
                throw new NoSuchElementException();
            } else
            {
                List result = new ArrayList(clique);
                constructNextMaximalClique();
                return result;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("This iterator does not support remove");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Stack stack;
        protected Stack clique;

        protected BronKerboschIterator(Graph graph)
        {
            clique = new Stack();
            stack = new Stack();
            StackElement initial = new StackElement();
            initial.candidates = new ArrayList(graph.getNodeCount());
            Toolkit.getDegeneracy(graph, initial.candidates);
            initial.excluded = new ArrayList();
            initial.setPivot();
            initial.candidateIndex = 0;
            initial.forwardIndex();
            stack.push(initial);
            constructNextMaximalClique();
        }
    }

    protected static class StackElement
    {

        protected boolean moreCandidates()
        {
            return candidateIndex < candidates.size();
        }

        protected Node currentCandidate()
        {
            return (Node)candidates.get(candidateIndex);
        }

        protected int nonNeighborCandidateCount(Node node)
        {
            int count = 0;
            String nodeId = node.getId();
            Iterator i$ = candidates.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node c = (Node)i$.next();
                if(c.getEdgeBetween(nodeId) == null)
                    count++;
            } while(true);
            return count;
        }

        protected void setPivot()
        {
            pivotId = null;
            int minCount = candidates.size() + 1;
            Iterator i$ = candidates.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node x = (Node)i$.next();
                int count = nonNeighborCandidateCount(x);
                if(count < minCount)
                {
                    minCount = count;
                    pivotId = x.getId();
                }
            } while(true);
            i$ = excluded.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node x = (Node)i$.next();
                int count = nonNeighborCandidateCount(x);
                if(count < minCount)
                {
                    minCount = count;
                    pivotId = x.getId();
                }
            } while(true);
        }

        protected boolean skipCurrentCandidate()
        {
            return currentCandidate().getEdgeBetween(pivotId) != null;
        }

        protected void forwardIndex()
        {
            while(moreCandidates() && skipCurrentCandidate()) 
                candidateIndex++;
        }

        protected StackElement nextElement()
        {
            StackElement next = new StackElement();
            String currentId = currentCandidate().getId();
            next.candidates = new ArrayList();
            Iterator i$ = candidates.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node x = (Node)i$.next();
                if(x.getEdgeBetween(currentId) != null)
                    next.candidates.add(x);
            } while(true);
            next.excluded = new ArrayList();
            i$ = excluded.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node x = (Node)i$.next();
                if(x.getEdgeBetween(currentId) != null)
                    next.excluded.add(x);
            } while(true);
            next.setPivot();
            next.candidateIndex = 0;
            next.forwardIndex();
            return next;
        }

        protected void forward()
        {
            excluded.add(candidates.remove(candidateIndex));
            forwardIndex();
        }

        protected List candidates;
        protected int candidateIndex;
        protected List excluded;
        protected String pivotId;

        protected StackElement()
        {
        }
    }

    private static class WeightComparator
        implements Comparator
    {

        public int compare(Node a, Node b)
        {
            double bw = Toolkit.weightedDegree(b, weightAttribute, defaultWeightValue);
            double ba = Toolkit.weightedDegree(a, weightAttribute, defaultWeightValue);
            if(bw < ba)
                return -1;
            return bw <= ba ? 0 : 1;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Node)x0, (Node)x1);
        }

        private String weightAttribute;
        private double defaultWeightValue;

        public WeightComparator(String watt, double dwv)
        {
            weightAttribute = "weight";
            defaultWeightValue = 1.0D;
            weightAttribute = watt;
            defaultWeightValue = dwv;
        }
    }


    public Toolkit()
    {
    }

    public static double weightedDegree(Node node, String weightAttribute)
    {
        return weightedDegree(node, weightAttribute, 1.0D);
    }

    public static double weightedDegree(Node node, String weightAttribute, double defaultWeightValue)
    {
        double wdegree = 0.0D;
        for(Iterator i$ = node.getEachEdge().iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            if(edge.hasNumber(weightAttribute))
            {
                if(edge.getSourceNode() == edge.getTargetNode())
                    wdegree += edge.getNumber(weightAttribute) * 2D;
                else
                    wdegree += edge.getNumber(weightAttribute);
            } else
            if(edge.getSourceNode() == edge.getTargetNode())
                wdegree += defaultWeightValue * 2D;
            else
                wdegree += defaultWeightValue;
        }

        return wdegree;
    }

    public static double enteringWeightedDegree(Node node, String weightAttribute)
    {
        return enteringWeightedDegree(node, weightAttribute, 1.0D);
    }

    public static double enteringWeightedDegree(Node node, String weightAttribute, double defaultWeightValue)
    {
        double wdegree = 0.0D;
        for(Iterator i$ = node.getEnteringEdgeSet().iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            if(edge.hasNumber(weightAttribute))
                wdegree += edge.getNumber(weightAttribute);
            else
                wdegree += defaultWeightValue;
        }

        return wdegree;
    }

    public static double leavingWeightedDegree(Node node, String weightAttribute)
    {
        return leavingWeightedDegree(node, weightAttribute, 1.0D);
    }

    public static double leavingWeightedDegree(Node node, String weightAttribute, double defaultWeightValue)
    {
        double wdegree = 0.0D;
        for(Iterator i$ = node.getLeavingEdgeSet().iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            if(edge.hasNumber(weightAttribute))
                wdegree += edge.getNumber(weightAttribute);
            else
                wdegree += defaultWeightValue;
        }

        return wdegree;
    }

    public static int[] degreeDistribution(Graph graph)
    {
        if(graph.getNodeCount() == 0)
            return null;
        int max = 0;
        Iterator i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            int d = node.getDegree();
            if(d > max)
                max = d;
        } while(true);
        int dd[] = new int[max + 1];
        for(i$ = graph.iterator(); i$.hasNext();)
        {
            Node node = (Node)i$.next();
            int d = node.getDegree();
            dd[d]++;
        }

        return dd;
    }

    public static ArrayList degreeMap(Graph graph)
    {
        ArrayList map = new ArrayList();
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); map.add(node))
            node = (Node)i$.next();

        Collections.sort(map, new Comparator() {

            public int compare(Node a, Node b)
            {
                return b.getDegree() - a.getDegree();
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Node)x0, (Node)x1);
            }

        }
);
        return map;
    }

    public static ArrayList weightedDegreeMap(Graph graph, String weightAttribute, double defaultWeightValue)
    {
        ArrayList map = new ArrayList();
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); map.add(node))
            node = (Node)i$.next();

        Collections.sort(map, new WeightComparator(weightAttribute, defaultWeightValue));
        return map;
    }

    public static ArrayList weightedDegreeMap(Graph graph, String weightAttribute)
    {
        return weightedDegreeMap(graph, weightAttribute, 1.0D);
    }

    public static double averageDegree(Graph graph)
    {
        float m = graph.getEdgeCount() * 2;
        float n = graph.getNodeCount();
        if(n > 0.0F)
            return (double)(m / n);
        else
            return 0.0D;
    }

    public static double degreeAverageDeviation(Graph graph)
    {
        double average = averageDegree(graph);
        double sum = 0.0D;
        for(Iterator i$ = graph.iterator(); i$.hasNext();)
        {
            Node node = (Node)i$.next();
            double d = (double)node.getDegree() - average;
            sum += d * d;
        }

        return Math.sqrt(sum / (double)graph.getNodeCount());
    }

    public static double density(Graph graph)
    {
        float m = graph.getEdgeCount();
        float n = graph.getNodeCount();
        if(n > 0.0F)
            return (double)((2.0F * m) / (n * (n - 1.0F)));
        else
            return 0.0D;
    }

    public static double[] clusteringCoefficients(Graph graph)
    {
        int n = graph.getNodeCount();
        if(n > 0)
        {
            int j = 0;
            double coefs[] = new double[n];
            for(Iterator i$ = graph.iterator(); i$.hasNext();)
            {
                Node node = (Node)i$.next();
                coefs[j++] = clusteringCoefficient(node);
            }

            if(!$assertionsDisabled && j != n)
                throw new AssertionError();
            else
                return coefs;
        } else
        {
            return new double[0];
        }
    }

    public static double averageClusteringCoefficient(Graph graph)
    {
        int n = graph.getNodeCount();
        if(n > 0)
        {
            double cc = 0.0D;
            for(Iterator i$ = graph.iterator(); i$.hasNext();)
            {
                Node node = (Node)i$.next();
                cc += clusteringCoefficient(node);
            }

            return cc / (double)n;
        } else
        {
            return 0.0D;
        }
    }

    public static double clusteringCoefficient(Node node)
    {
        double coef = 0.0D;
        int n = node.getDegree();
        if(n > 1)
        {
            Node nodes[] = new Node[n];
            for(int i = 0; i < n; i++)
                nodes[i] = node.getEdge(i).getOpposite(node);

            for(int i = 0; i < n; i++)
            {
                for(int j = 0; j < n; j++)
                {
                    if(j == i)
                        continue;
                    Edge e = nodes[j].getEdgeToward(nodes[i].getId());
                    if(e != null && e.getSourceNode() == nodes[j])
                        coef++;
                }

            }

            coef /= (double)(n * (n - 1)) / 2D;
        }
        return coef;
    }

    public static Node randomNode(Graph graph)
    {
        return randomNode(graph, new Random());
    }

    public static Node randomNode(Graph graph, Random random)
    {
        int n = graph.getNodeCount();
        if(n > 0)
            return graph.getNode(random.nextInt(n));
        else
            return null;
    }

    public static Edge randomEdge(Graph graph)
    {
        return randomEdge(graph, new Random());
    }

    public static Edge randomEdge(Graph graph, Random random)
    {
        int n = graph.getEdgeCount();
        if(n > 0)
            return graph.getEdge(random.nextInt(n));
        else
            return null;
    }

    public static Edge randomEdge(Node node)
    {
        return randomEdge(node, new Random());
    }

    public static Edge randomInEdge(Node node)
    {
        return randomInEdge(node, new Random());
    }

    public static Edge randomOutEdge(Node node)
    {
        return randomOutEdge(node, new Random());
    }

    public static Edge randomEdge(Node node, Random random)
    {
        int n = node.getDegree();
        if(n > 0)
            return node.getEdge(random.nextInt(n));
        else
            return null;
    }

    public static Edge randomInEdge(Node node, Random random)
    {
        int n = node.getInDegree();
        if(n > 0)
            return node.getEnteringEdge(random.nextInt(n));
        else
            return null;
    }

    public static Edge randomOutEdge(Node node, Random random)
    {
        int n = node.getOutDegree();
        if(n > 0)
            return node.getLeavingEdge(random.nextInt(n));
        else
            return null;
    }

    public static HashMap communities(Graph graph, String marker)
    {
        HashMap communities = new HashMap();
        Node node;
        HashSet community;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); community.add(node))
        {
            node = (Node)i$.next();
            Object communityMarker = node.getAttribute(marker);
            if(communityMarker == null)
                communityMarker = "NULL_COMMUNITY";
            community = (HashSet)communities.get(communityMarker);
            if(community == null)
            {
                community = new HashSet();
                communities.put(communityMarker, community);
            }
        }

        return communities;
    }

    public static double[][] modularityMatrix(Graph graph, HashMap communities)
    {
        return modularityMatrix(graph, communities, null);
    }

    public static double[][] modularityMatrix(Graph graph, HashMap communities, String weightMarker)
    {
        double edgeCount = 0.0D;
        if(weightMarker == null)
        {
            edgeCount = graph.getEdgeCount();
        } else
        {
            Iterator i$ = graph.getEdgeSet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Edge e = (Edge)i$.next();
                if(e.hasAttribute(weightMarker))
                    edgeCount += ((Double)e.getAttribute(weightMarker)).doubleValue();
            } while(true);
        }
        int communityCount = communities.size();
        double E[][] = new double[communityCount][];
        Object keys[] = new Object[communityCount];
        int k = 0;
        for(Iterator i$ = communities.keySet().iterator(); i$.hasNext();)
        {
            Object key = i$.next();
            keys[k++] = key;
        }

        for(int i = 0; i < communityCount; i++)
            E[i] = new double[communityCount];

        for(int y = 0; y < communityCount; y++)
        {
            for(int x = y; x < communityCount; x++)
            {
                E[x][y] = modularityCountEdges((HashSet)communities.get(keys[x]), (HashSet)communities.get(keys[y]), weightMarker);
                E[x][y] /= edgeCount;
                if(x != y)
                {
                    E[y][x] = E[x][y] / 2D;
                    E[x][y] = E[y][x];
                }
            }

        }

        return E;
    }

    public static double modularity(double E[][])
    {
        double sumE = 0.0D;
        double Tr = 0.0D;
        double communityCount = E.length;
        for(int i = 0; (double)i < communityCount; i++)
        {
            Tr += E[i][i];
            double a = 0.0D;
            for(int j = 0; (double)j < communityCount; j++)
                a += E[i][j];

            sumE += a * a;
        }

        return Tr - sumE;
    }

    public static double modularity(Graph graph, String marker)
    {
        return modularity(modularityMatrix(graph, communities(graph, marker)));
    }

    public static double modularity(Graph graph, String marker, String weightMarker)
    {
        return modularity(modularityMatrix(graph, communities(graph, marker), weightMarker));
    }

    protected static double modularityCountEdges(HashSet community, HashSet otherCommunity)
    {
        return modularityCountEdges(community, otherCommunity, null);
    }

    protected static double modularityCountEdges(HashSet community, HashSet otherCommunity, String weightMarker)
    {
        HashSet marked = new HashSet();
        float edgeCount = 0.0F;
        if(community != otherCommunity)
        {
            for(Iterator i$ = community.iterator(); i$.hasNext();)
            {
                Node node = (Node)i$.next();
                Iterator i$ = node.getEdgeSet().iterator();
                while(i$.hasNext()) 
                {
                    Edge edge = (Edge)i$.next();
                    if(!marked.contains(edge))
                    {
                        marked.add(edge);
                        if(community.contains(edge.getNode0()) && otherCommunity.contains(edge.getNode1()) || community.contains(edge.getNode1()) && otherCommunity.contains(edge.getNode0()))
                            if(weightMarker == null)
                                edgeCount++;
                            else
                            if(edge.hasAttribute(weightMarker))
                                edgeCount = (float)((double)edgeCount + ((Double)edge.getAttribute(weightMarker)).doubleValue());
                    }
                }
            }

        } else
        {
            for(Iterator i$ = community.iterator(); i$.hasNext();)
            {
                Node node = (Node)i$.next();
                Iterator i$ = node.getEdgeSet().iterator();
                while(i$.hasNext()) 
                {
                    Edge edge = (Edge)i$.next();
                    if(!marked.contains(edge))
                    {
                        marked.add(edge);
                        if(community.contains(edge.getNode0()) && community.contains(edge.getNode1()))
                            if(weightMarker == null)
                                edgeCount++;
                            else
                            if(edge.hasAttribute(weightMarker))
                                edgeCount = (float)((double)edgeCount + ((Double)edge.getAttribute(weightMarker)).doubleValue());
                    }
                }
            }

        }
        return (double)edgeCount;
    }

    public static double diameter(Graph graph)
    {
        return diameter(graph, null, false);
    }

    public static double diameter(Graph graph, String weightAttributeName, boolean directed)
    {
        double diameter = 4.9406564584124654E-324D;
        if(weightAttributeName == null)
        {
            int d = 0;
            Iterator i$ = graph.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node node = (Node)i$.next();
                d = unweightedEccentricity(node, directed);
                if((double)d > diameter)
                    diameter = d;
            } while(true);
        } else
        {
            APSP apsp = new APSP(graph, weightAttributeName, directed);
            apsp.compute();
            for(Iterator i$ = graph.iterator(); i$.hasNext();)
            {
                Node node = (Node)i$.next();
                APSP.APSPInfo info = (APSP.APSPInfo)node.getAttribute("APSPInfo");
                Iterator i$ = info.targets.values().iterator();
                while(i$.hasNext()) 
                {
                    APSP.TargetPath path = (APSP.TargetPath)i$.next();
                    if(path.distance > diameter)
                        diameter = path.distance;
                }
            }

        }
        return diameter;
    }

    public static int unweightedEccentricity(Node node, boolean directed)
    {
        BreadthFirstIterator k;
        for(k = new BreadthFirstIterator(node, directed); k.hasNext(); k.next());
        return k.getDepthMax();
    }

    public static boolean isClique(Collection nodes)
    {
        if(nodes.isEmpty())
            return false;
        Iterator i$ = nodes.iterator();
label0:
        do
            if(i$.hasNext())
            {
                Node x = (Node)i$.next();
                Iterator i$ = nodes.iterator();
                Node y;
                do
                {
                    if(!i$.hasNext())
                        continue label0;
                    y = (Node)i$.next();
                } while(x == y || x.getEdgeBetween(y.getId()) != null);
                break;
            } else
            {
                return true;
            }
        while(true);
        return false;
    }

    public static boolean isMaximalClique(Collection nodes, Graph graph)
    {
label0:
        {
            if(!isClique(nodes))
                return false;
            Iterator i$ = graph.iterator();
            boolean isXConnectedToAll;
label1:
            do
            {
                if(!i$.hasNext())
                    break label0;
                Node x = (Node)i$.next();
                String xId = x.getId();
                isXConnectedToAll = true;
                Iterator i$ = nodes.iterator();
                Node y;
                do
                {
                    if(!i$.hasNext())
                        continue label1;
                    y = (Node)i$.next();
                } while(y != x && y.getEdgeBetween(xId) != null);
                isXConnectedToAll = false;
            } while(!isXConnectedToAll);
            return false;
        }
        return true;
    }

    public static Iterator getMaximalCliqueIterator(Graph graph)
    {
        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            if(edge.isLoop())
                throw new IllegalArgumentException("The graph must not have loop edges");
        }

        return new BronKerboschIterator(graph);
    }

    public static Iterable getMaximalCliques(Graph graph)
    {
        return new Iterable(graph) {

            public Iterator iterator()
            {
                return Toolkit.getMaximalCliqueIterator(graph);
            }

            final Graph val$graph;

            
            {
                graph = graph1;
                super();
            }
        }
;
    }

    public static int getDegeneracy(Graph graph, List ordering)
    {
        int n = graph.getNodeCount();
        if(ordering != null)
            ordering.clear();
        int maxDeg = 0;
        Iterator i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node x = (Node)i$.next();
            if(x.getDegree() > maxDeg)
                maxDeg = x.getDegree();
        } while(true);
        List heads = new ArrayList(maxDeg + 1);
        for(int d = 0; d <= maxDeg; d++)
            heads.add(null);

        Map map = new HashMap((4 * (n + 2)) / 3);
        Node x;
        DegenEntry entry;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); map.put(x, entry))
        {
            x = (Node)i$.next();
            entry = new DegenEntry();
            entry.node = x;
            entry.deg = x.getDegree();
            entry.addToList(heads);
        }

        int degeneracy = 0;
label0:
        for(int j = 0; j < n; j++)
        {
            int i;
            DegenEntry entry;
            for(i = 0; (entry = (DegenEntry)heads.get(i)) == null; i++);
            if(i > degeneracy)
                degeneracy = i;
            entry.removeFromList(heads);
            entry.deg = -1;
            if(ordering != null)
                ordering.add(entry.node);
            Iterator neighborIt = entry.node.getNeighborNodeIterator();
            do
            {
                if(!neighborIt.hasNext())
                    continue label0;
                Node x = (Node)neighborIt.next();
                DegenEntry entryX = (DegenEntry)map.get(x);
                if(entryX.deg != -1)
                {
                    entryX.removeFromList(heads);
                    entryX.deg--;
                    entryX.addToList(heads);
                }
            } while(true);
        }

        if(ordering != null)
            Collections.reverse(ordering);
        return degeneracy;
    }

    public static void fillAdjacencyMatrix(Graph graph, int matrix[][])
    {
        for(int i = 0; i < matrix.length; i++)
            Arrays.fill(matrix[i], 0);

        Iterator i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge e = (Edge)i$.next();
            int i = e.getSourceNode().getIndex();
            int j = e.getTargetNode().getIndex();
            matrix[i][j]++;
            if(!e.isDirected())
                matrix[j][i]++;
        } while(true);
    }

    public static int[][] getAdjacencyMatrix(Graph graph)
    {
        int n = graph.getNodeCount();
        int matrix[][] = new int[n][n];
        fillAdjacencyMatrix(graph, matrix);
        return matrix;
    }

    public static void fillIncidenceMatrix(Graph graph, byte matrix[][])
    {
        for(int i = 0; i < matrix.length; i++)
            Arrays.fill(matrix[i], (byte)0);

        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext();)
        {
            Edge e = (Edge)i$.next();
            int j = e.getIndex();
            matrix[e.getSourceNode().getIndex()][j] += ((byte)(e.isDirected() ? -1 : 1));
            matrix[e.getTargetNode().getIndex()][j]++;
        }

    }

    public static byte[][] getIncidenceMatrix(Graph graph)
    {
        byte matrix[][] = new byte[graph.getNodeCount()][graph.getEdgeCount()];
        fillIncidenceMatrix(graph, matrix);
        return matrix;
    }

    public static void computeLayout(Graph g, Layout layout, double stab)
    {
        GraphReplay r = new GraphReplay(g.getId());
        stab = Math.min(stab, 1.0D);
        layout.addAttributeSink(g);
        r.addSink(layout);
        r.replay(g);
        r.removeSink(layout);
        layout.shake();
        layout.compute();
        do
            layout.compute();
        while(layout.getStabilization() < stab);
        layout.removeAttributeSink(g);
    }

    public static void computeLayout(Graph g, double stab)
    {
        computeLayout(g, ((Layout) (new SpringBox())), stab);
    }

    public static void computeLayout(Graph g)
    {
        computeLayout(g, ((Layout) (new SpringBox())), 0.98999999999999999D);
    }

    public static List randomNodeSet(Graph graph, int k)
    {
        return randomNodeSet(graph, k, new Random());
    }

    public static List randomNodeSet(Graph graph, int k, Random random)
    {
        if(k < 0 || k > graph.getNodeCount())
            throw new IllegalArgumentException((new StringBuilder()).append("k must be between 0 and ").append(graph.getNodeCount()).toString());
        Set subset = RandomTools.randomKsubset(graph.getNodeCount(), k, null, random);
        List result = new ArrayList(subset.size());
        int i;
        for(Iterator i$ = subset.iterator(); i$.hasNext(); result.add(graph.getNode(i)))
            i = ((Integer)i$.next()).intValue();

        return result;
    }

    public static List randomNodeSet(Graph graph, double p)
    {
        return randomNodeSet(graph, p, new Random());
    }

    public static List randomNodeSet(Graph graph, double p, Random random)
    {
        if(p < 0.0D || p > 1.0D)
            throw new IllegalArgumentException("p must be between 0 and 1");
        Set subset = RandomTools.randomPsubset(graph.getNodeCount(), p, null, random);
        List result = new ArrayList(subset.size());
        int i;
        for(Iterator i$ = subset.iterator(); i$.hasNext(); result.add(graph.getNode(i)))
            i = ((Integer)i$.next()).intValue();

        return result;
    }

    public static List randomEdgeSet(Graph graph, int k)
    {
        return randomEdgeSet(graph, k, new Random());
    }

    public static List randomEdgeSet(Graph graph, int k, Random random)
    {
        if(k < 0 || k > graph.getEdgeCount())
            throw new IllegalArgumentException((new StringBuilder()).append("k must be between 0 and ").append(graph.getEdgeCount()).toString());
        Set subset = RandomTools.randomKsubset(graph.getEdgeCount(), k, null, random);
        List result = new ArrayList(subset.size());
        int i;
        for(Iterator i$ = subset.iterator(); i$.hasNext(); result.add(graph.getEdge(i)))
            i = ((Integer)i$.next()).intValue();

        return result;
    }

    public static List randomEdgeSet(Graph graph, double p)
    {
        return randomEdgeSet(graph, p, new Random());
    }

    public static List randomEdgeSet(Graph graph, double p, Random random)
    {
        if(p < 0.0D || p > 1.0D)
            throw new IllegalArgumentException("p must be between 0 and 1");
        Set subset = RandomTools.randomPsubset(graph.getEdgeCount(), p, null, random);
        List result = new ArrayList(subset.size());
        int i;
        for(Iterator i$ = subset.iterator(); i$.hasNext(); result.add(graph.getEdge(i)))
            i = ((Integer)i$.next()).intValue();

        return result;
    }

    public static boolean isConnected(Graph graph)
    {
        if(graph.getNodeCount() == 0)
            return true;
        Iterator it = graph.getNode(0).getBreadthFirstIterator(false);
        int visited;
        for(visited = 0; it.hasNext(); visited++)
            it.next();

        return visited == graph.getNodeCount();
    }

    static final boolean $assertionsDisabled = !org/graphstream/algorithm/Toolkit.desiredAssertionStatus();

}
