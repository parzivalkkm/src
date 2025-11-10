// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SurpriseMeasure.java

package org.graphstream.algorithm.measure;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.graphstream.algorithm.Algorithm;
import org.graphstream.graph.*;

public class SurpriseMeasure
    implements Algorithm
{

    public SurpriseMeasure()
    {
        this("meta.index");
    }

    public SurpriseMeasure(String communityAttributeKey)
    {
        this(communityAttributeKey, "measure.surprise");
    }

    public SurpriseMeasure(String communityAttributeKey, String surpriseAttributeKey)
    {
        this.communityAttributeKey = communityAttributeKey;
        this.surpriseAttributeKey = surpriseAttributeKey;
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        HashMap communities = new HashMap();
        ArrayList communitiesCount = new ArrayList();
        for(int i = 0; i < graph.getNodeCount(); i++)
        {
            Object community = graph.getNode(i).getAttribute(communityAttributeKey);
            if(community == null)
                community = NULL;
            if(!communities.containsKey(community))
            {
                communities.put(community, Integer.valueOf(communities.size()));
                communitiesCount.add(Integer.valueOf(0));
            }
            int idx = ((Integer)communities.get(community)).intValue();
            communitiesCount.set(idx, Integer.valueOf(((Integer)communitiesCount.get(idx)).intValue() + 1));
        }

        if(communities.containsKey(NULL))
            System.err.printf("[WARNING] Some nodes do not have community.\n", new Object[0]);
        double F = (graph.getNodeCount() * (graph.getNodeCount() - 1)) / 2;
        double p = 0.0D;
        double M = 0.0D;
        double n = graph.getEdgeCount();
        double S = 0.0D;
        for(int i = 0; i < graph.getEdgeCount(); i++)
        {
            Edge e = graph.getEdge(i);
            Object idx0 = e.getNode0().getAttribute(communityAttributeKey);
            Object idx1 = e.getNode1().getAttribute(communityAttributeKey);
            if(idx0.equals(idx1))
                p++;
        }

        for(int i = 0; i < communitiesCount.size(); i++)
        {
            int k = ((Integer)communitiesCount.get(i)).intValue();
            M += (k * (k - 1)) / 2;
        }

        double W = Math.min(M, n);
        S = cumulativeHypergeometricDistribution(p, W, F, n, M);
        S = -Math.log(S);
        graph.setAttribute(surpriseAttributeKey, new Object[] {
            Double.valueOf(S)
        });
    }

    public double getSurprise()
    {
        if(graph == null)
            throw new NullPointerException("Graph is null. Is this algorithm initialized ?");
        if(!graph.hasNumber(surpriseAttributeKey))
            throw new RuntimeException("No surprise value found. Have you called the compute() method ?");
        else
            return graph.getNumber(surpriseAttributeKey);
    }

    public static double binomialCoefficient(double n, double r)
    {
        if(r > n)
            return 0.0D;
        if(r == 0.0D || n == r)
            return 1.0D;
        double C = n;
        double t = 1.0D;
        for(int i = 1; (double)i < r; i++)
        {
            C *= n - (double)i;
            t *= i + 1;
        }

        return C / t;
    }

    public static double hypergeometricDistribution(double x, double N, double n, double k)
    {
        return (binomialCoefficient(k, x) * binomialCoefficient(N - k, n - x)) / binomialCoefficient(N, n);
    }

    public static double cumulativeHypergeometricDistribution(double xStart, double xEnd, double N, double n, 
            double k)
    {
        double chd = 0.0D;
        for(double x = xStart; x <= xEnd; x++)
            chd += hypergeometricDistribution(x, N, n, k);

        return chd;
    }

    public static final String ATTRIBUTE = "measure.surprise";
    private static final Object NULL = new Object();
    protected String communityAttributeKey;
    protected String surpriseAttributeKey;
    protected Graph graph;

}
