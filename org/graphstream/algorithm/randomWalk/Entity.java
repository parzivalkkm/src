// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Entity.java

package org.graphstream.algorithm.randomWalk;

import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.randomWalk:
//            RandomWalk

public abstract class Entity
{

    public Entity()
    {
    }

    void init(RandomWalk.Context context, Node start)
    {
        current = start;
        this.context = context;
    }

    abstract void step();

    protected double weight(Edge e)
    {
        if(!e.hasAttribute(context.weightAttribute))
            return 1.0D;
        else
            return e.getNumber(context.weightAttribute);
    }

    protected RandomWalk.Context context;
    protected Node current;
}
