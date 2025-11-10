// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtSumWeightedByDepth.java

package soot.toolkits.astmetrics;

import java.io.PrintStream;
import java.util.*;
import polyglot.ast.*;
import polyglot.util.CodeWriter;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class StmtSumWeightedByDepth extends ASTMetric
{

    public StmtSumWeightedByDepth(Node node)
    {
        super(node);
        labelNodesSoFar = new Stack();
        blocksWithAbruptFlow = new ArrayList();
        stmtToMetric = new HashMap();
        stmtToMetricDepth = new HashMap();
    }

    public void printAstMetric(Node n, CodeWriter w)
    {
        if((n instanceof Stmt) && stmtToMetric.containsKey(n))
            w.write((new StringBuilder()).append(" // sum= ").append(stmtToMetric.get(n)).append(" : depth= ").append(stmtToMetricDepth.get(n)).append("\t").toString());
    }

    public void reset()
    {
        currentDepth = 1;
        maxDepth = 1;
        sum = 0;
        numNodes = 0;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("D-W-Complexity", new Double(sum)));
        data.addMetric(new MetricData("AST-Node-Count", new Integer(numNodes)));
    }

    private void increaseDepth()
    {
        System.out.println("Increasing depth");
        currentDepth++;
        if(currentDepth > maxDepth)
            maxDepth = currentDepth;
    }

    private void decreaseDepth()
    {
        System.out.println("Decreasing depth");
        currentDepth--;
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        numNodes++;
        if(n instanceof CodeDecl)
            labelNodesSoFar.push(new ArrayList());
        else
        if(n instanceof Labeled)
            ((ArrayList)labelNodesSoFar.peek()).add(((Labeled)n).label());
        if((n instanceof If) || (n instanceof Loop) || (n instanceof Try) || (n instanceof Switch) || (n instanceof LocalClassDecl) || (n instanceof Synchronized) || (n instanceof ProcedureDecl) || (n instanceof Initializer))
        {
            sum += currentDepth * 2;
            System.out.println(n);
            increaseDepth();
        } else
        if((parent instanceof Block) && (n instanceof Block))
        {
            tmpAbruptChecker = false;
            n.visit(new NodeVisitor() {

                public NodeVisitor enter(Node parent, Node node)
                {
                    if(node instanceof Branch)
                    {
                        Branch b = (Branch)node;
                        if(b.label() != null && ((ArrayList)labelNodesSoFar.peek()).contains(b.label()))
                            StmtSumWeightedByDepth.tmpAbruptChecker = true;
                    }
                    return enter(node);
                }

                public Node override(Node parent, Node node)
                {
                    if(StmtSumWeightedByDepth.tmpAbruptChecker)
                        return node;
                    else
                        return null;
                }

                final StmtSumWeightedByDepth this$0;

            
            {
                this.this$0 = StmtSumWeightedByDepth.this;
                super();
            }
            }
);
            if(tmpAbruptChecker)
            {
                blocksWithAbruptFlow.add(n);
                sum += currentDepth * 2;
                System.out.println(n);
                increaseDepth();
            }
        } else
        if((n instanceof Expr) || (n instanceof Formal))
        {
            System.out.print((new StringBuilder()).append(sum).append("  ").append(n).append("  ").toString());
            sum += currentDepth * 2;
            System.out.println(sum);
        }
        if(n instanceof Stmt)
        {
            stmtToMetric.put(n, new Integer(sum));
            stmtToMetricDepth.put(n, new Integer(currentDepth));
        }
        return enter(n);
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(n instanceof CodeDecl)
            labelNodesSoFar.pop();
        if((n instanceof If) || (n instanceof Loop) || (n instanceof Try) || (n instanceof Switch) || (n instanceof LocalClassDecl) || (n instanceof Synchronized) || (n instanceof ProcedureDecl) || (n instanceof Initializer))
            decreaseDepth();
        else
        if((n instanceof Block) && blocksWithAbruptFlow.contains(n))
            decreaseDepth();
        return n;
    }

    int currentDepth;
    int sum;
    int maxDepth;
    int numNodes;
    Stack labelNodesSoFar;
    ArrayList blocksWithAbruptFlow;
    HashMap stmtToMetric;
    HashMap stmtToMetricDepth;
    public static boolean tmpAbruptChecker = false;

}
