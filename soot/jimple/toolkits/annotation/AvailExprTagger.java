// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AvailExprTagger.java

package soot.jimple.toolkits.annotation;

import java.util.Map;
import soot.*;
import soot.jimple.NaiveSideEffectTester;
import soot.jimple.toolkits.pointer.PASideEffectTester;
import soot.jimple.toolkits.scalar.PessimisticAvailableExpressionsAnalysis;
import soot.jimple.toolkits.scalar.SlowAvailableExpressionsAnalysis;
import soot.options.AETOptions;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;

public class AvailExprTagger extends BodyTransformer
{

    public AvailExprTagger(soot.Singletons.Global g)
    {
    }

    public static AvailExprTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_AvailExprTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map opts)
    {
        SideEffectTester sideEffect;
        if(Scene.v().hasCallGraph() && !PhaseOptions.getBoolean(opts, "naive-side-effect"))
            sideEffect = new PASideEffectTester();
        else
            sideEffect = new NaiveSideEffectTester();
        sideEffect.newMethod(b.getMethod());
        AETOptions options = new AETOptions(opts);
        if(options.kind() == 1)
            new SlowAvailableExpressionsAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
        else
            new PessimisticAvailableExpressionsAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b), b.getMethod(), sideEffect);
    }
}
