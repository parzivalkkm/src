// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Edge.java

package org.graphstream.graph;


// Referenced classes of package org.graphstream.graph:
//            Element, Node

public interface Edge
    extends Element
{

    public abstract boolean isDirected();

    public abstract boolean isLoop();

    public abstract Node getNode0();

    public abstract Node getNode1();

    public abstract Node getSourceNode();

    public abstract Node getTargetNode();

    public abstract Node getOpposite(Node node);
}
