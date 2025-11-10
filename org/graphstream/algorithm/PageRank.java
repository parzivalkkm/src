// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PageRank.java

package org.graphstream.algorithm;

import java.io.PrintStream;
import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.stream.ElementSink;

// Referenced classes of package org.graphstream.algorithm:
//            DynamicAlgorithm

public class PageRank
    implements DynamicAlgorithm, ElementSink
{

    public PageRank()
    {
        this(0.84999999999999998D, 1.0000000000000001E-005D, "PageRank");
    }

    public PageRank(double dampingFactor, double precision, String rankAttribute)
    {
        setDampingFactor(dampingFactor);
        setPrecision(precision);
        setRankAttribute(rankAttribute);
        verbose = false;
    }

    public double getDampingFactor()
    {
        return dampingFactor;
    }

    public void setDampingFactor(double dampingFactor)
        throws IllegalArgumentException
    {
        if(dampingFactor < 0.01D || dampingFactor > 0.98999999999999999D)
        {
            throw new IllegalArgumentException("The damping factor must be between 0.01 and 0.99");
        } else
        {
            this.dampingFactor = dampingFactor;
            upToDate = false;
            return;
        }
    }

    public double getPrecision()
    {
        return precision;
    }

    public void setPrecision(double precision)
        throws IllegalArgumentException
    {
        if(precision < 9.9999999999999995E-008D)
        {
            throw new IllegalArgumentException("Precision is too small");
        } else
        {
            this.precision = precision;
            upToDate = false;
            return;
        }
    }

    public String getRankAttribute()
    {
        return rankAttribute;
    }

    public void setRankAttribute(String rankAttribute)
        throws IllegalStateException
    {
        if(graph != null)
        {
            throw new IllegalStateException("this method can be called only before init");
        } else
        {
            this.rankAttribute = rankAttribute;
            return;
        }
    }

    public void setVerbose(boolean verbose)
    {
        this.verbose = verbose;
    }

    public void init(Graph graph)
    {
        this.graph = graph;
        graph.addElementSink(this);
        double initialRank = 1.0D / (double)graph.getNodeCount();
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); node.addAttribute(rankAttribute, new Object[] {
    Double.valueOf(initialRank)
}))
            node = (Node)i$.next();

        newRanks = new ArrayList(graph.getNodeCount());
        upToDate = false;
        iterationCount = 0;
    }

    public void compute()
    {
        if(upToDate)
            return;
        do
        {
            iteration();
            if(verbose)
                System.err.printf("%6d%16.8f%n", new Object[] {
                    Integer.valueOf(iterationCount), Double.valueOf(normDiff)
                });
        } while(normDiff > precision);
        upToDate = true;
    }

    public void terminate()
    {
        graph.removeElementSink(this);
        newRanks.clear();
        newRanks = null;
        graph = null;
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        graph.getNode(nodeId).addAttribute(rankAttribute, new Object[] {
            Double.valueOf(graph.getNodeCount() != 1 ? 0.0D : 1.0D)
        });
        upToDate = false;
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        double part = graph.getNode(nodeId).getNumber(rankAttribute) / (double)(graph.getNodeCount() - 1);
        Iterator i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            if(!node.getId().equals(nodeId))
                node.addAttribute(rankAttribute, new Object[] {
                    Double.valueOf(node.getNumber(rankAttribute) + part)
                });
        } while(true);
        upToDate = false;
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        upToDate = false;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        upToDate = false;
    }

    public void graphCleared(String sourceId, long timeId)
    {
        upToDate = true;
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    protected void iteration()
    {
        double dampingTerm = (1.0D - dampingFactor) / (double)graph.getNodeCount();
        newRanks.clear();
        double danglingRank = 0.0D;
        for(int i = 0; i < graph.getNodeCount(); i++)
        {
            Node node = graph.getNode(i);
            double sum = 0.0D;
            for(int j = 0; j < node.getInDegree(); j++)
            {
                Node other = node.getEnteringEdge(j).getOpposite(node);
                sum += other.getNumber(rankAttribute) / (double)other.getOutDegree();
            }

            newRanks.add(Double.valueOf(dampingTerm + dampingFactor * sum));
            if(node.getOutDegree() == 0)
                danglingRank += node.getNumber(rankAttribute);
        }

        danglingRank *= dampingFactor / (double)graph.getNodeCount();
        normDiff = 0.0D;
        for(int i = 0; i < graph.getNodeCount(); i++)
        {
            Node node = graph.getNode(i);
            double currentRank = node.getNumber(rankAttribute);
            double newRank = ((Double)newRanks.get(i)).doubleValue() + danglingRank;
            normDiff += Math.abs(newRank - currentRank);
            node.addAttribute(rankAttribute, new Object[] {
                Double.valueOf(newRank)
            });
        }

        iterationCount++;
    }

    public double getRank(Node node)
    {
        compute();
        return node.getNumber(rankAttribute);
    }

    public int getIterationCount()
    {
        return iterationCount;
    }

    public static final double DEFAULT_DAMPING_FACTOR = 0.84999999999999998D;
    public static final double DEFAULT_PRECISION = 1.0000000000000001E-005D;
    public static final String DEFAULT_RANK_ATTRIBUTE = "PageRank";
    protected double dampingFactor;
    protected double precision;
    protected String rankAttribute;
    protected Graph graph;
    protected boolean upToDate;
    protected double normDiff;
    protected List newRanks;
    protected int iterationCount;
    protected boolean verbose;
}
