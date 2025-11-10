// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTStatementSequenceNode.java

package soot.dava.internal.AST;

import java.util.Iterator;
import java.util.List;
import soot.Unit;
import soot.UnitPrinter;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.*;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTNode

public class ASTStatementSequenceNode extends ASTNode
{

    public ASTStatementSequenceNode(List statementSequence)
    {
        this.statementSequence = statementSequence;
    }

    public Object clone()
    {
        return new ASTStatementSequenceNode(statementSequence);
    }

    public void perform_Analysis(ASTAnalysis a)
    {
        if(a.getAnalysisDepth() > 0)
        {
            AugmentedStmt as;
            for(Iterator iterator = statementSequence.iterator(); iterator.hasNext(); ASTWalker.v().walk_stmt(a, as.get_Stmt()))
                as = (AugmentedStmt)iterator.next();

        }
        if(a instanceof TryContentsFinder)
            TryContentsFinder.v().add_ExceptionSet(this, TryContentsFinder.v().remove_CurExceptionSet());
    }

    public void toString(UnitPrinter up)
    {
        for(Iterator iterator = statementSequence.iterator(); iterator.hasNext(); up.newline())
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Unit u = as.get_Stmt();
            up.startUnit(u);
            u.toString(up);
            up.literal(";");
            up.endUnit(u);
        }

    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        for(Iterator iterator = statementSequence.iterator(); iterator.hasNext(); b.append("\n"))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            b.append(as.get_Stmt().toString());
            b.append(";");
        }

        return b.toString();
    }

    public List getStatements()
    {
        return statementSequence;
    }

    public void apply(Analysis a)
    {
        a.caseASTStatementSequenceNode(this);
    }

    public void setStatements(List statementSequence)
    {
        this.statementSequence = statementSequence;
    }

    private List statementSequence;
}
