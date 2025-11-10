// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionalUnitGraphFactory.java

package soot.toolkits.graph;

import soot.*;
import soot.options.Options;
import soot.toolkits.exceptions.ThrowAnalysis;

// Referenced classes of package soot.toolkits.graph:
//            ExceptionalUnitGraph

public class ExceptionalUnitGraphFactory
{

    public ExceptionalUnitGraphFactory(soot.Singletons.Global g)
    {
    }

    public static ExceptionalUnitGraphFactory v()
    {
        return G.v().soot_toolkits_graph_ExceptionalUnitGraphFactory();
    }

    public static ExceptionalUnitGraph createExceptionalUnitGraph(Body body)
    {
        return v().newExceptionalUnitGraph(body, Scene.v().getDefaultThrowAnalysis(), Options.v().omit_excepting_unit_edges());
    }

    public static ExceptionalUnitGraph createExceptionalUnitGraph(Body body, ThrowAnalysis throwAnalysis)
    {
        return v().newExceptionalUnitGraph(body, throwAnalysis, Options.v().omit_excepting_unit_edges());
    }

    public static ExceptionalUnitGraph createExceptionalUnitGraph(Body body, ThrowAnalysis throwAnalysis, boolean omitExceptingUnitEdges)
    {
        return v().newExceptionalUnitGraph(body, throwAnalysis, omitExceptingUnitEdges);
    }

    protected ExceptionalUnitGraph newExceptionalUnitGraph(Body body, ThrowAnalysis throwAnalysis, boolean omitExceptingUnitEdges)
    {
        return new ExceptionalUnitGraph(body, throwAnalysis, omitExceptingUnitEdges);
    }
}
