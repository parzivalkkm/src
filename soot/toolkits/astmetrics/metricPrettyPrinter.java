// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   metricPrettyPrinter.java

package soot.toolkits.astmetrics;

import polyglot.ast.Node;
import polyglot.util.CodeWriter;
import polyglot.visit.PrettyPrinter;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric

public class metricPrettyPrinter extends PrettyPrinter
{

    public metricPrettyPrinter(ASTMetric astMetric)
    {
        this.astMetric = astMetric;
    }

    public void print(Node parent, Node child, CodeWriter w)
    {
        astMetric.printAstMetric(child, w);
        super.print(parent, child, w);
    }

    ASTMetric astMetric;
}
