// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumLocalsMetric.java

package soot.toolkits.astmetrics;

import polyglot.ast.LocalDecl;
import polyglot.ast.Node;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class NumLocalsMetric extends ASTMetric
{

    public NumLocalsMetric(Node node)
    {
        super(node);
    }

    public void reset()
    {
        numLocals = 0;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("Number-Locals", new Integer(numLocals)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof LocalDecl)
            numLocals++;
        return enter(n);
    }

    int numLocals;
}
