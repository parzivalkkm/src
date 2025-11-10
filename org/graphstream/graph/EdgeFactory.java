// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeFactory.java

package org.graphstream.graph;


// Referenced classes of package org.graphstream.graph:
//            Node, Edge

public interface EdgeFactory
{

    public abstract Edge newInstance(String s, Node node, Node node1, boolean flag);
}
