// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTMetric.java

package soot.toolkits.astmetrics;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import polyglot.ast.ClassDecl;
import polyglot.ast.Node;
import polyglot.util.CodeWriter;
import polyglot.visit.NodeVisitor;
import soot.G;

// Referenced classes of package soot.toolkits.astmetrics:
//            StmtSumWeightedByDepth, metricPrettyPrinter, ClassData, MetricInterface

public abstract class ASTMetric extends NodeVisitor
    implements MetricInterface
{

    public ASTMetric(Node astNode)
    {
        className = null;
        this.astNode = astNode;
        reset();
    }

    public final NodeVisitor enter(Node n)
    {
        if(n instanceof ClassDecl)
        {
            className = ((ClassDecl)n).name();
            System.out.println((new StringBuilder()).append("Starting processing: ").append(className).toString());
        }
        return this;
    }

    public final Node leave(Node parent, Node old, Node n, NodeVisitor v)
    {
        if(n instanceof ClassDecl)
        {
            if(className == null)
                throw new RuntimeException("className is null");
            System.out.println((new StringBuilder()).append("Done with class ").append(className).toString());
            ClassData data = getClassData();
            addMetrics(data);
            reset();
        }
        return leave(old, n, v);
    }

    public abstract void reset();

    public abstract void addMetrics(ClassData classdata);

    public final void execute()
    {
        astNode.visit(this);
        System.out.println("\n\n\n PRETTY P{RINTING");
        if(this instanceof StmtSumWeightedByDepth)
        {
            metricPrettyPrinter p = new metricPrettyPrinter(this);
            p.printAst(astNode, new CodeWriter(System.out, 80));
        }
    }

    public void printAstMetric(Node node, CodeWriter codewriter)
    {
    }

    public final ClassData getClassData()
    {
        if(className == null)
            throw new RuntimeException("className is null");
        for(Iterator it = G.v().ASTMetricsData.iterator(); it.hasNext();)
        {
            ClassData tempData = (ClassData)it.next();
            if(tempData.classNameEquals(className))
                return tempData;
        }

        ClassData data = new ClassData(className);
        G.v().ASTMetricsData.add(data);
        return data;
    }

    Node astNode;
    String className;
}
