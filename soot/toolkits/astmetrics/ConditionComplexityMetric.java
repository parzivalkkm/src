// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionComplexityMetric.java

package soot.toolkits.astmetrics;

import polyglot.ast.*;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class ConditionComplexityMetric extends ASTMetric
{

    public ConditionComplexityMetric(Node node)
    {
        super(node);
    }

    public void reset()
    {
        loopComplexity = ifComplexity = 0;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("Loop-Cond-Complexity", new Integer(loopComplexity)));
        data.addMetric(new MetricData("If-Cond-Complexity", new Integer(ifComplexity)));
        data.addMetric(new MetricData("Total-Cond-Complexity", new Integer(loopComplexity + ifComplexity)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof Loop)
        {
            Expr expr = ((Loop)n).cond();
            loopComplexity += condComplexity(expr);
        } else
        if(n instanceof If)
        {
            Expr expr = ((If)n).cond();
            ifComplexity += condComplexity(expr);
        }
        return enter(n);
    }

    private double condComplexity(Expr expr)
    {
        if(expr instanceof Binary)
        {
            Binary b = (Binary)expr;
            if(b.operator() == Binary.COND_AND || b.operator() == Binary.COND_OR)
                return 1.0D + condComplexity(b.left()) + condComplexity(b.right());
            else
                return 0.5D + condComplexity(b.left()) + condComplexity(b.right());
        }
        if(expr instanceof Unary)
        {
            if(((Unary)expr).operator() == Unary.NOT)
                return 0.5D + condComplexity(((Unary)expr).expr());
            else
                return condComplexity(((Unary)expr).expr());
        } else
        {
            return 1.0D;
        }
    }

    int loopComplexity;
    int ifComplexity;
}
