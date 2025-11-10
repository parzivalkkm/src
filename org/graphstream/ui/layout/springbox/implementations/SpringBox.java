// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpringBox.java

package org.graphstream.ui.layout.springbox.implementations;

import java.util.Collection;
import java.util.Random;
import org.graphstream.ui.layout.springbox.BarnesHutLayout;
import org.graphstream.ui.layout.springbox.NodeParticle;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.graphstream.ui.layout.springbox.implementations:
//            SpringBoxNodeParticle

public class SpringBox extends BarnesHutLayout
{

    public SpringBox()
    {
        this(false);
    }

    public SpringBox(boolean is3D)
    {
        this(is3D, new Random(System.currentTimeMillis()));
    }

    public SpringBox(boolean is3D, Random randomNumberGenerator)
    {
        super(is3D, randomNumberGenerator);
        k = 1.0D;
        K1 = 0.059999998658895493D;
        K2 = 0.024000000208616257D;
        setQuality(0.10000000000000001D);
    }

    public String getLayoutAlgorithmName()
    {
        return "SpringBox";
    }

    public void setQuality(double qualityLevel)
    {
        super.setQuality(qualityLevel);
        if(quality >= 1.0D)
            viewZone = -1D;
        else
        if(quality <= 0.0D)
            viewZone = k;
        else
            viewZone = k + k * 10D * quality;
    }

    protected void chooseNodePosition(NodeParticle n0, NodeParticle n1)
    {
        if(n0.frozen || n1.frozen)
            return;
        double delta = random.nextDouble();
        if(n0.getEdges().size() == 1 && n1.getEdges().size() > 1)
        {
            Point3 pos = n1.getPosition();
            n0.moveTo(pos.x + delta, pos.y + delta, pos.z + delta);
        } else
        if(n1.getEdges().size() == 1 && n0.getEdges().size() > 1)
        {
            Point3 pos = n0.getPosition();
            n1.moveTo(pos.x + delta, pos.y + delta, pos.z + delta);
        }
    }

    public NodeParticle newNodeParticle(String id)
    {
        return new SpringBoxNodeParticle(this, id);
    }

    protected double k;
    protected double K1;
    protected double K2;
}
