// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedBodyGraph.java

package soot.toolkits.graph;

import soot.Body;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public interface DirectedBodyGraph
    extends DirectedGraph
{

    public abstract Body getBody();
}
