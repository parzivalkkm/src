// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClosenessCentrality.java

package org.graphstream.algorithm.measure;

import java.io.PrintStream;
import org.graphstream.algorithm.APSP;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.measure:
//            AbstractCentrality

public class ClosenessCentrality extends AbstractCentrality
{

    public ClosenessCentrality()
    {
        this("closeness");
    }

    public ClosenessCentrality(String attribute)
    {
        this(attribute, AbstractCentrality.NormalizationMode.NONE);
    }

    public ClosenessCentrality(String attribute, AbstractCentrality.NormalizationMode normalize)
    {
        this(attribute, normalize, true, false);
    }

    public ClosenessCentrality(String centralityAttribute, AbstractCentrality.NormalizationMode normalize, boolean computeAPSP, boolean useDangalchevMethod)
    {
        super(centralityAttribute, normalize);
        this.useDangalchevMethod = false;
        this.computeAPSP = computeAPSP;
        this.useDangalchevMethod = useDangalchevMethod;
    }

    public void init(Graph graph)
    {
        super.init(graph);
        if(computeAPSP)
        {
            apsp = new APSP();
            apsp.init(graph);
        }
    }

    protected void computeCentrality()
    {
        int count = graph.getNodeCount();
        if(computeAPSP)
            apsp.compute();
        for(int idx = 0; idx < count; idx++)
        {
            Node node = graph.getNode(idx);
            data[idx] = 0.0D;
            org.graphstream.algorithm.APSP.APSPInfo info = (org.graphstream.algorithm.APSP.APSPInfo)node.getAttribute("APSPInfo");
            if(info == null)
                System.err.printf("APSPInfo missing. Did you compute APSP before ?\n", new Object[0]);
            for(int idx2 = 0; idx2 < count; idx2++)
            {
                if(idx == idx2)
                    continue;
                Node other = graph.getNode(idx2);
                double d = info.getLengthTo(other.getId());
                if(useDangalchevMethod)
                {
                    data[idx] += Math.pow(2D, -d);
                    continue;
                }
                if(d < 0.0D)
                    System.err.printf("Found a negative length value in centroid algorithm. Is graph connected ?\n", new Object[0]);
                else
                    data[idx] += d;
            }

            if(!useDangalchevMethod)
                data[idx] = 1.0D / data[idx];
        }

    }

    public static final String DEFAULT_ATTRIBUTE_KEY = "closeness";
    protected boolean computeAPSP;
    protected boolean useDangalchevMethod;
    private APSP apsp;
}
