// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfElseBreaker.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.Stmt;

public class IfElseBreaker
{

    public IfElseBreaker()
    {
        newIfNode = null;
        remainingBody = null;
    }

    public boolean isIfElseBreakingPossiblePatternOne(ASTIfElseNode node)
    {
        List ifBody = node.getIfBody();
        if(ifBody.size() != 1)
            return false;
        ASTNode onlyNode = (ASTNode)ifBody.get(0);
        boolean check = checkStmt(onlyNode, node);
        if(!check)
        {
            return false;
        } else
        {
            newIfNode = new ASTIfNode(node.get_Label(), node.get_Condition(), ifBody);
            remainingBody = node.getElseBody();
            return true;
        }
    }

    public boolean isIfElseBreakingPossiblePatternTwo(ASTIfElseNode node)
    {
        List elseBody = node.getElseBody();
        if(elseBody.size() != 1)
            return false;
        ASTNode onlyNode = (ASTNode)elseBody.get(0);
        boolean check = checkStmt(onlyNode, node);
        if(!check)
        {
            return false;
        } else
        {
            ASTCondition cond = node.get_Condition();
            cond.flip();
            newIfNode = new ASTIfNode(node.get_Label(), cond, elseBody);
            remainingBody = node.getIfBody();
            return true;
        }
    }

    private boolean checkStmt(ASTNode onlyNode, ASTIfElseNode node)
    {
        if(!(onlyNode instanceof ASTStatementSequenceNode))
            return false;
        ASTStatementSequenceNode stmtNode = (ASTStatementSequenceNode)onlyNode;
        List statements = stmtNode.getStatements();
        if(statements.size() != 1)
            return false;
        AugmentedStmt as = (AugmentedStmt)statements.get(0);
        Stmt stmt = as.get_Stmt();
        if(!(stmt instanceof DAbruptStmt))
            return false;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(!abStmt.is_Break() && !abStmt.is_Continue())
            return false;
        SETNodeLabel ifLabel = node.get_Label();
        if(ifLabel != null && ifLabel.toString() != null && abStmt.is_Break())
        {
            String breakLabel = abStmt.getLabel().toString();
            if(breakLabel != null && breakLabel.compareTo(ifLabel.toString()) == 0)
                return false;
        }
        return true;
    }

    public List createNewBody(List oldSubBody, int nodeNumber)
    {
        if(newIfNode == null)
            return null;
        List newSubBody = new ArrayList();
        if(oldSubBody.size() <= nodeNumber)
            return null;
        Iterator oldIt = oldSubBody.iterator();
        for(int index = 0; index != nodeNumber; index++)
            newSubBody.add(oldIt.next());

        ASTNode temp = (ASTNode)oldIt.next();
        if(!(temp instanceof ASTIfElseNode))
            return null;
        newSubBody.add(newIfNode);
        newSubBody.addAll(remainingBody);
        for(; oldIt.hasNext(); newSubBody.add(oldIt.next()));
        return newSubBody;
    }

    ASTIfNode newIfNode;
    List remainingBody;
}
