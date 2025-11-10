// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Leung.java

package org.graphstream.algorithm.community;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.community:
//            EpidemicCommunityAlgorithm

public class Leung extends EpidemicCommunityAlgorithm
{

    public Leung()
    {
        weightMarker = "weight";
        m = 0.10000000000000001D;
        delta = 0.050000000000000003D;
    }

    public Leung(Graph graph)
    {
        super(graph);
        weightMarker = "weight";
        m = 0.10000000000000001D;
        delta = 0.050000000000000003D;
    }

    public Leung(Graph graph, String marker)
    {
        super(graph, marker);
        weightMarker = "weight";
        m = 0.10000000000000001D;
        delta = 0.050000000000000003D;
    }

    public Leung(Graph graph, String marker, String weightMarker)
    {
        super(graph, marker);
        this.weightMarker = "weight";
        m = 0.10000000000000001D;
        delta = 0.050000000000000003D;
        this.weightMarker = weightMarker;
    }

    public Leung(Graph graph, double m, double delta)
    {
        super(graph);
        weightMarker = "weight";
        this.m = 0.10000000000000001D;
        this.delta = 0.050000000000000003D;
        setParameters(m, delta);
    }

    public Leung(Graph graph, String marker, double m, double delta)
    {
        super(graph, marker);
        weightMarker = "weight";
        this.m = 0.10000000000000001D;
        this.delta = 0.050000000000000003D;
        setParameters(m, delta);
    }

    public Leung(Graph graph, String marker, String weightMarker, double m, double delta)
    {
        super(graph, marker);
        this.weightMarker = "weight";
        this.m = 0.10000000000000001D;
        this.delta = 0.050000000000000003D;
        this.weightMarker = weightMarker;
        setParameters(m, delta);
    }

    public void setParameters(double m, double delta)
    {
        this.m = m;
        this.delta = delta;
    }

    public void computeNode(Node node)
    {
        Object previousCommunity = node.getAttribute(marker);
        Double previousScore = (Double)node.getAttribute((new StringBuilder()).append(marker).append(".score").toString());
        super.computeNode(node);
        if(previousCommunity == null)
        {
            previousCommunity = node.getAttribute(marker);
            previousScore = (Double)node.getAttribute((new StringBuilder()).append(marker).append(".score").toString());
        }
        if(node.getAttribute(marker).equals(previousCommunity) && previousScore.equals(Double.valueOf(1.0D)))
        {
            node.setAttribute((new StringBuilder()).append(marker).append(".score").toString(), new Object[] {
                Double.valueOf(1.0D)
            });
        } else
        {
            Double maxLabelScore = Double.valueOf((-1.0D / 0.0D));
            Iterator i$ = node.getEnteringEdgeSet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Edge e = (Edge)i$.next();
                Node v = e.getOpposite(node);
                if(v.hasAttribute(marker) && v.getAttribute(marker).equals(node.getAttribute(marker)) && ((Double)v.getAttribute((new StringBuilder()).append(marker).append(".score").toString())).doubleValue() > maxLabelScore.doubleValue())
                    maxLabelScore = (Double)v.getAttribute((new StringBuilder()).append(marker).append(".score").toString());
            } while(true);
            node.setAttribute((new StringBuilder()).append(marker).append(".score").toString(), new Object[] {
                Double.valueOf(maxLabelScore.doubleValue() - delta)
            });
        }
    }

    protected void communityScores(Node u)
    {
        communityScores = new HashMap();
        Iterator i$ = u.getEnteringEdgeSet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge e = (Edge)i$.next();
            Node v = e.getOpposite(u);
            if(v.hasAttribute(marker))
            {
                Double score = Double.valueOf(((Double)v.getAttribute((new StringBuilder()).append(marker).append(".score").toString())).doubleValue() * Math.pow(v.getInDegree(), m));
                Double weight;
                if(e.hasAttribute(weightMarker))
                {
                    if(e.isDirected())
                    {
                        Edge e2 = v.getEdgeToward(u.getId());
                        if(e2 != null && e2.hasAttribute(weightMarker))
                            weight = Double.valueOf(((Double)e.getAttribute(weightMarker)).doubleValue() + ((Double)e2.getAttribute(weightMarker)).doubleValue());
                        else
                            weight = (Double)e.getAttribute(weightMarker);
                    } else
                    {
                        weight = (Double)e.getAttribute(weightMarker);
                    }
                } else
                {
                    weight = Double.valueOf(1.0D);
                }
                if(communityScores.get(v.getAttribute(marker)) == null)
                    communityScores.put(v.getAttribute(marker), Double.valueOf(score.doubleValue() * weight.doubleValue()));
                else
                    communityScores.put(v.getAttribute(marker), Double.valueOf(((Double)communityScores.get(v.getAttribute(marker))).doubleValue() + score.doubleValue() * weight.doubleValue()));
            }
        } while(true);
    }

    protected void originateCommunity(Node node)
    {
        super.originateCommunity(node);
        node.setAttribute((new StringBuilder()).append(marker).append(".score").toString(), new Object[] {
            Double.valueOf(1.0D)
        });
    }

    protected String weightMarker;
    protected double m;
    protected double delta;
}
