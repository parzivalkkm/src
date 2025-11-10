// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructNumbersMetric.java

package soot.toolkits.astmetrics;

import polyglot.ast.*;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class ConstructNumbersMetric extends ASTMetric
{

    public ConstructNumbersMetric(Node node)
    {
        super(node);
    }

    public void reset()
    {
        numIf = numIfElse = 0;
        numLabeledBlocks = 0;
        doLoop = forLoop = whileLoop = whileTrue = 0;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("If", new Integer(numIf)));
        data.addMetric(new MetricData("IfElse", new Integer(numIfElse)));
        data.addMetric(new MetricData("Total-Conditionals", new Integer(numIf + numIfElse)));
        data.addMetric(new MetricData("LabelBlock", new Integer(numLabeledBlocks)));
        data.addMetric(new MetricData("Do", new Integer(doLoop)));
        data.addMetric(new MetricData("For", new Integer(forLoop)));
        data.addMetric(new MetricData("While", new Integer(whileLoop)));
        data.addMetric(new MetricData("UnConditional", new Integer(whileTrue)));
        data.addMetric(new MetricData("Total Loops", new Integer(whileTrue + whileLoop + forLoop + doLoop)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof If)
        {
            If ifNode = (If)n;
            Stmt temp = ifNode.alternative();
            if(temp == null)
                numIf++;
            else
                numIfElse++;
        }
        if(n instanceof Labeled)
        {
            Stmt s = ((Labeled)n).statement();
            if(s instanceof Block)
                numLabeledBlocks++;
        }
        if(n instanceof Do)
            doLoop++;
        if(n instanceof For)
            forLoop++;
        if(n instanceof While)
            if(((While)n).condIsConstantTrue())
                whileTrue++;
            else
                whileLoop++;
        return enter(n);
    }

    private int numIf;
    private int numIfElse;
    private int numLabeledBlocks;
    private int doLoop;
    private int forLoop;
    private int whileLoop;
    private int whileTrue;
}
