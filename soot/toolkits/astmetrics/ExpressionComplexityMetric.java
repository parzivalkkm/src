// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExpressionComplexityMetric.java

package soot.toolkits.astmetrics;

import polyglot.ast.Expr;
import polyglot.ast.Node;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class ExpressionComplexityMetric extends ASTMetric
{

    public ExpressionComplexityMetric(Node node)
    {
        super(node);
    }

    public void reset()
    {
        currentExprDepth = 0;
        exprDepthSum = 0;
        exprCount = 0;
        inExpr = 0;
    }

    public void addMetrics(ClassData data)
    {
        double a = exprDepthSum;
        double b = exprCount;
        data.addMetric(new MetricData("Expr-Complexity", new Double(a)));
        data.addMetric(new MetricData("Expr-Count", new Double(b)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof Expr)
        {
            inExpr++;
            currentExprDepth++;
        }
        return enter(n);
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(n instanceof Expr)
        {
            if(currentExprDepth == 1)
            {
                exprCount++;
                exprDepthSum += inExpr;
                inExpr = 0;
            }
            currentExprDepth--;
        }
        return super.leave(old, n, v);
    }

    int currentExprDepth;
    int exprDepthSum;
    int exprCount;
    int inExpr;
}
