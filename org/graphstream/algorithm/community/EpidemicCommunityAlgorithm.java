// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EpidemicCommunityAlgorithm.java

package org.graphstream.algorithm.community;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.community:
//            DecentralizedCommunityAlgorithm

public class EpidemicCommunityAlgorithm extends DecentralizedCommunityAlgorithm
{

    public EpidemicCommunityAlgorithm()
    {
    }

    public EpidemicCommunityAlgorithm(Graph graph)
    {
        super(graph);
    }

    public EpidemicCommunityAlgorithm(Graph graph, String marker)
    {
        super(graph, marker);
    }

    public void computeNode(Node node)
    {
        communityScores(node);
        Object maxCommunity = null;
        Double maxScore = Double.valueOf((-1.0D / 0.0D));
        TreeMap scores = new TreeMap(communityScores);
        Iterator i$ = scores.keySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Object c = i$.next();
            Double s = (Double)communityScores.get(c);
            if(s.doubleValue() > maxScore.doubleValue() || s == maxScore && rng.nextDouble() >= 0.5D)
            {
                maxCommunity = c;
                maxScore = s;
            }
        } while(true);
        if(maxCommunity == null)
        {
            originateCommunity(node);
        } else
        {
            node.setAttribute(marker, new Object[] {
                maxCommunity
            });
            node.setAttribute((new StringBuilder()).append(marker).append(".score").toString(), new Object[] {
                maxScore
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
                if(communityScores.get(v.getAttribute(marker)) == null)
                    communityScores.put(v.getAttribute(marker), Double.valueOf(1.0D));
                else
                    communityScores.put(v.getAttribute(marker), Double.valueOf(((Double)communityScores.get(v.getAttribute(marker))).doubleValue() + 1.0D));
        } while(true);
    }

    protected void originateCommunity(Node node)
    {
        super.originateCommunity(node);
        node.setAttribute((new StringBuilder()).append(marker).append(".score").toString(), new Object[] {
            Double.valueOf(0.0D)
        });
    }

    protected HashMap communityScores;
}
