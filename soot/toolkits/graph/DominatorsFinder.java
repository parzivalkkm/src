// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorsFinder.java

package soot.toolkits.graph;

import java.util.Collection;
import java.util.List;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public interface DominatorsFinder
{

    public abstract DirectedGraph getGraph();

    public abstract List getDominators(Object obj);

    public abstract Object getImmediateDominator(Object obj);

    public abstract boolean isDominatedBy(Object obj, Object obj1);

    public abstract boolean isDominatedByAll(Object obj, Collection collection);
}
