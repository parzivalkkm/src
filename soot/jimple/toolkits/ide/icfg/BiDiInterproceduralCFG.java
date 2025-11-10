// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDiInterproceduralCFG.java

package soot.jimple.toolkits.ide.icfg;

import heros.InterproceduralCFG;
import java.util.*;
import soot.toolkits.graph.DirectedGraph;

public interface BiDiInterproceduralCFG
    extends InterproceduralCFG
{

    public abstract List getPredsOf(Object obj);

    public abstract Collection getEndPointsOf(Object obj);

    public abstract List getPredsOfCallAt(Object obj);

    public abstract Set allNonCallEndNodes();

    public abstract DirectedGraph getOrCreateUnitGraph(Object obj);

    public abstract List getParameterRefs(Object obj);

    public abstract boolean isReturnSite(Object obj);

    public abstract boolean isReachable(Object obj);
}
