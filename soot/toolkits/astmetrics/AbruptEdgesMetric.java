// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbruptEdgesMetric.java

package soot.toolkits.astmetrics;

import java.io.PrintStream;
import polyglot.ast.Branch;
import polyglot.ast.Node;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class AbruptEdgesMetric extends ASTMetric
{

    public AbruptEdgesMetric(Node astNode)
    {
        super(astNode);
    }

    public void reset()
    {
        iBreaks = eBreaks = iContinues = eContinues = 0;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("Total-breaks", new Integer(iBreaks + eBreaks)));
        data.addMetric(new MetricData("I-breaks", new Integer(iBreaks)));
        data.addMetric(new MetricData("E-breaks", new Integer(eBreaks)));
        data.addMetric(new MetricData("Total-continues", new Integer(iContinues + eContinues)));
        data.addMetric(new MetricData("I-continues", new Integer(iContinues)));
        data.addMetric(new MetricData("E-continues", new Integer(eContinues)));
        data.addMetric(new MetricData("Total-Abrupt", new Integer(iBreaks + eBreaks + iContinues + eContinues)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof Branch)
        {
            Branch branch = (Branch)n;
            if(branch.kind().equals(Branch.BREAK))
            {
                if(branch.label() != null)
                    eBreaks++;
                else
                    iBreaks++;
            } else
            if(branch.kind().equals(Branch.CONTINUE))
            {
                if(branch.label() != null)
                    eContinues++;
                else
                    iContinues++;
            } else
            {
                System.out.println((new StringBuilder()).append("\t Error:'").append(branch.toString()).append("'").toString());
            }
        }
        return enter(n);
    }

    private int iBreaks;
    private int eBreaks;
    private int iContinues;
    private int eContinues;
}
