// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyncEpidemicCommunityAlgorithm.java

package org.graphstream.algorithm.community;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.community:
//            EpidemicCommunityAlgorithm

public class SyncEpidemicCommunityAlgorithm extends EpidemicCommunityAlgorithm
{

    public SyncEpidemicCommunityAlgorithm()
    {
        iteration = 0;
    }

    public SyncEpidemicCommunityAlgorithm(Graph graph)
    {
        super(graph);
        iteration = 0;
    }

    public SyncEpidemicCommunityAlgorithm(Graph graph, String marker)
    {
        super(graph, marker);
        iteration = 0;
    }

    public void terminate()
    {
        iteration = 0;
    }

    public void compute()
    {
        super.compute();
        iteration++;
    }

    public void computeNode(Node node)
    {
        if(node.hasAttribute(marker))
            node.setAttribute((new StringBuilder()).append(marker).append(".previous").toString(), new Object[] {
                node.getAttribute(marker)
            });
        super.computeNode(node);
        node.setAttribute((new StringBuilder()).append(marker).append(".step").toString(), new Object[] {
            Integer.valueOf(iteration)
        });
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
            if(v.hasAttribute((new StringBuilder()).append(marker).append(".step").toString()))
            {
                String syncMarker = marker;
                int updateStep = ((Integer)v.getAttribute((new StringBuilder()).append(marker).append(".step").toString())).intValue();
                if(updateStep == iteration)
                    syncMarker = (new StringBuilder()).append(syncMarker).append(".previous").toString();
                if(v.hasAttribute(syncMarker))
                    if(communityScores.get(v.getAttribute(syncMarker)) == null)
                        communityScores.put(v.getAttribute(syncMarker), Double.valueOf(1.0D));
                    else
                        communityScores.put(v.getAttribute(syncMarker), Double.valueOf(((Double)communityScores.get(v.getAttribute(syncMarker))).doubleValue() + 1.0D));
            }
        } while(true);
    }

    protected int iteration;
}
