// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinLog.java

package org.graphstream.ui.layout.springbox.implementations;

import java.util.Random;
import org.graphstream.ui.layout.springbox.BarnesHutLayout;
import org.graphstream.ui.layout.springbox.NodeParticle;

// Referenced classes of package org.graphstream.ui.layout.springbox.implementations:
//            LinLogNodeParticle

public class LinLog extends BarnesHutLayout
{

    public LinLog()
    {
        this(false);
    }

    public LinLog(boolean is3D)
    {
        this(is3D, new Random(System.currentTimeMillis()));
    }

    public LinLog(boolean is3D, Random randomNumberGenerator)
    {
        super(is3D, randomNumberGenerator);
        k = 1.0D;
        aFactor = 1.0D;
        rFactor = 1.0D;
        edgeBased = true;
        maxR = 0.5D;
        a = 0.0D;
        r = -1.2D;
        setQuality(1.0D);
        force = 3D;
    }

    public void configure(double a, double r, boolean edgeBased, double force)
    {
        this.a = a;
        this.r = r;
        this.edgeBased = edgeBased;
        this.force = force;
    }

    public String getLayoutAlgorithmName()
    {
        return "LinLog";
    }

    public void setQuality(double qualityLevel)
    {
        super.setQuality(qualityLevel);
        if(quality >= 1.0D)
            viewZone = -1D;
        else
            viewZone = k;
    }

    public void compute()
    {
        if(viewZone > 0.0D)
            viewZone = area / 1.5D;
        super.compute();
    }

    protected void chooseNodePosition(NodeParticle nodeparticle, NodeParticle nodeparticle1)
    {
    }

    public NodeParticle newNodeParticle(String id)
    {
        return new LinLogNodeParticle(this, id);
    }

    protected double k;
    protected double aFactor;
    protected double rFactor;
    protected boolean edgeBased;
    protected double maxR;
    protected double a;
    protected double r;
}
