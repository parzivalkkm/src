// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComputeASTMetrics.java

package soot.toolkits.astmetrics;

import java.util.ArrayList;
import java.util.Iterator;
import polyglot.ast.Node;
import soot.options.Options;

// Referenced classes of package soot.toolkits.astmetrics:
//            AbruptEdgesMetric, NumLocalsMetric, ConstructNumbersMetric, StmtSumWeightedByDepth, 
//            ConditionComplexityMetric, ExpressionComplexityMetric, IdentifiersMetric, ASTMetric

public class ComputeASTMetrics
{

    public ComputeASTMetrics(Node astNode)
    {
        metrics = new ArrayList();
        metrics.add(new AbruptEdgesMetric(astNode));
        metrics.add(new NumLocalsMetric(astNode));
        metrics.add(new ConstructNumbersMetric(astNode));
        metrics.add(new StmtSumWeightedByDepth(astNode));
        metrics.add(new ConditionComplexityMetric(astNode));
        metrics.add(new ExpressionComplexityMetric(astNode));
        metrics.add(new IdentifiersMetric(astNode));
    }

    public void apply()
    {
        if(!Options.v().ast_metrics())
            return;
        for(Iterator metricIt = metrics.iterator(); metricIt.hasNext(); ((ASTMetric)metricIt.next()).execute());
    }

    ArrayList metrics;
}
