// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecrementIncrementStmtCreation.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.Iterator;
import java.util.List;
import soot.Value;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DDecrementStmt;
import soot.dava.internal.javaRep.DIncrementStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;

public class DecrementIncrementStmtCreation extends DepthFirstAdapter
{

    public DecrementIncrementStmtCreation()
    {
    }

    public DecrementIncrementStmtCreation(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
            {
                Value left = ((DefinitionStmt)s).getLeftOp();
                Value right = ((DefinitionStmt)s).getRightOp();
                if(right instanceof SubExpr)
                {
                    Value op1 = ((SubExpr)right).getOp1();
                    Value op2 = ((SubExpr)right).getOp2();
                    if(left.toString().compareTo(op1.toString()) == 0 && (op2 instanceof IntConstant))
                        if(((IntConstant)op2).value == 1)
                        {
                            DDecrementStmt newStmt = new DDecrementStmt(left, right);
                            as.set_Stmt(newStmt);
                        } else
                        if(((IntConstant)op2).value == -1)
                        {
                            DIncrementStmt newStmt = new DIncrementStmt(left, right);
                            as.set_Stmt(newStmt);
                        }
                } else
                if(right instanceof AddExpr)
                {
                    Value op1 = ((AddExpr)right).getOp1();
                    Value op2 = ((AddExpr)right).getOp2();
                    if(left.toString().compareTo(op1.toString()) == 0 && (op2 instanceof IntConstant))
                        if(((IntConstant)op2).value == 1)
                        {
                            DIncrementStmt newStmt = new DIncrementStmt(left, right);
                            as.set_Stmt(newStmt);
                        } else
                        if(((IntConstant)op2).value == -1)
                        {
                            DDecrementStmt newStmt = new DDecrementStmt(left, right);
                            as.set_Stmt(newStmt);
                        }
                }
            }
        } while(true);
    }
}
