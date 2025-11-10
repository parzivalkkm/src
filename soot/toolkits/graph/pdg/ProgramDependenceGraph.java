// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProgramDependenceGraph.java

package soot.toolkits.graph.pdg;

import java.util.List;
import soot.toolkits.graph.BlockGraph;
import soot.toolkits.graph.MutableEdgeLabelledDirectedGraph;

// Referenced classes of package soot.toolkits.graph.pdg:
//            IRegion, PDGNode

public interface ProgramDependenceGraph
    extends MutableEdgeLabelledDirectedGraph
{

    public abstract List getWeakRegions();

    public abstract List getStrongRegions();

    public abstract List getPDGRegions();

    public abstract IRegion GetStartRegion();

    public abstract BlockGraph getBlockGraph();

    public abstract PDGNode GetStartNode();

    public abstract boolean dependentOn(PDGNode pdgnode, PDGNode pdgnode1);

    public abstract List getDependents(PDGNode pdgnode);

    public abstract PDGNode getPDGNode(Object obj);

    public abstract String toString();
}
