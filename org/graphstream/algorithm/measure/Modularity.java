// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Modularity.java

package org.graphstream.algorithm.measure;

import org.graphstream.algorithm.Toolkit;

// Referenced classes of package org.graphstream.algorithm.measure:
//            CommunityMeasure

public class Modularity extends CommunityMeasure
{

    public Modularity()
    {
        super("community");
        weightMarker = null;
    }

    public Modularity(String marker)
    {
        super(marker);
        weightMarker = null;
    }

    public Modularity(String marker, String weightMarker)
    {
        super(marker);
        this.weightMarker = null;
        this.weightMarker = weightMarker;
    }

    public void setWeightMarker(String weightMarker)
    {
        this.weightMarker = weightMarker;
    }

    public void compute()
    {
        if(graphChanged)
        {
            double E[][] = Toolkit.modularityMatrix(graph, communities, weightMarker);
            M = Toolkit.modularity(E);
            graphChanged = false;
        }
    }

    protected String weightMarker;
}
