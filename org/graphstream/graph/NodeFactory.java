// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeFactory.java

package org.graphstream.graph;


// Referenced classes of package org.graphstream.graph:
//            Graph, Node

public interface NodeFactory
{

    public abstract Node newInstance(String s, Graph graph);
}
