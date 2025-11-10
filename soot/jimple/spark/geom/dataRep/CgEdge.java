// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CgEdge.java

package soot.jimple.spark.geom.dataRep;

import soot.jimple.spark.pag.VarNode;
import soot.jimple.toolkits.callgraph.Edge;

public class CgEdge
{

    public CgEdge(int ss, int tt, Edge se, CgEdge ne)
    {
        scc_edge = false;
        is_obsoleted = false;
        base_var = null;
        next = null;
        s = ss;
        t = tt;
        sootEdge = se;
        next = ne;
    }

    public CgEdge duplicate()
    {
        CgEdge new_edge = new CgEdge(s, t, sootEdge, null);
        new_edge.map_offset = map_offset;
        new_edge.scc_edge = scc_edge;
        new_edge.base_var = base_var;
        return new_edge;
    }

    public String toString()
    {
        if(sootEdge != null)
            return sootEdge.toString();
        else
            return (new StringBuilder()).append("(").append(s).append("->").append(t).append(", ").append(map_offset).append(")").toString();
    }

    public Edge sootEdge;
    public int s;
    public int t;
    public long map_offset;
    public boolean scc_edge;
    public boolean is_obsoleted;
    public VarNode base_var;
    public CgEdge next;
}
