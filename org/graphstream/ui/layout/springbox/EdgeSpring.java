// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeSpring.java

package org.graphstream.ui.layout.springbox;

import org.graphstream.ui.geom.Vector3;

// Referenced classes of package org.graphstream.ui.layout.springbox:
//            NodeParticle

public class EdgeSpring
{

    public EdgeSpring(String id, NodeParticle n0, NodeParticle n1)
    {
        weight = 1.0D;
        spring = new Vector3();
        ignored = false;
        this.id = id;
        node0 = n0;
        node1 = n1;
    }

    public NodeParticle getOpposite(NodeParticle node)
    {
        return node0 != node ? node0 : node1;
    }

    public String id;
    public NodeParticle node0;
    public NodeParticle node1;
    public double weight;
    public Vector3 spring;
    public boolean ignored;
    public double attE;
}
