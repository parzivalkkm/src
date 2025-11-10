// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrAggregatorTwo.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.ArrayList;
import java.util.List;
import soot.G;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.Stmt;

public class OrAggregatorTwo extends DepthFirstAdapter
{

    public OrAggregatorTwo()
    {
        DEBUG = false;
    }

    public OrAggregatorTwo(boolean verbose)
    {
        super(verbose);
        DEBUG = false;
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        List ifBody = node.getIfBody();
        List elseBody = node.getElseBody();
        List innerIfBody = checkElseHasOnlyIf(elseBody);
        if(innerIfBody == null || ifBody.toString().compareTo(innerIfBody.toString()) != 0)
        {
            matchPatternTwo(node);
            return;
        } else
        {
            ASTCondition leftCond = node.get_Condition();
            ASTCondition rightCond = getRightCond(elseBody);
            ASTCondition newCond = new ASTOrCondition(leftCond, rightCond);
            node.set_Condition(newCond);
            node.replaceElseBody(new ArrayList());
            G.v().ASTTransformations_modified = true;
            return;
        }
    }

    public ASTCondition getRightCond(List elseBody)
    {
        ASTIfNode innerIfNode = (ASTIfNode)elseBody.get(0);
        return innerIfNode.get_Condition();
    }

    public List checkElseHasOnlyIf(List elseBody)
    {
        if(elseBody.size() != 1)
            return null;
        ASTNode temp = (ASTNode)elseBody.get(0);
        if(!(temp instanceof ASTIfNode))
        {
            return null;
        } else
        {
            ASTIfNode innerIfNode = (ASTIfNode)temp;
            List innerIfBody = innerIfNode.getIfBody();
            return innerIfBody;
        }
    }

    public void matchPatternTwo(ASTIfElseNode node)
    {
        debug("OrAggregatorTwo", "matchPatternTwo", "Did not match patternOne...trying patternTwo");
        List ifBody = node.getIfBody();
        if(ifBody.size() != 1)
            return;
        ASTNode onlyNode = (ASTNode)ifBody.get(0);
        if(!(onlyNode instanceof ASTStatementSequenceNode))
            return;
        ASTStatementSequenceNode stmtNode = (ASTStatementSequenceNode)onlyNode;
        List statements = stmtNode.getStatements();
        if(statements.size() != 1)
            return;
        AugmentedStmt as = (AugmentedStmt)statements.get(0);
        Stmt stmt = as.get_Stmt();
        if(!(stmt instanceof DAbruptStmt))
            return;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(!abStmt.is_Break() && !abStmt.is_Continue())
        {
            return;
        } else
        {
            ASTCondition cond = node.get_Condition();
            cond.flip();
            List elseBody = node.getElseBody();
            soot.dava.internal.SET.SETNodeLabel label = node.get_Label();
            node.replace(label, cond, elseBody, ifBody);
            debug("", "", "REVERSED CONDITIONS AND BODIES");
            debug("", "", (new StringBuilder()).append("elseBody is").append(elseBody).toString());
            debug("", "", (new StringBuilder()).append("ifBody is").append(ifBody).toString());
            G.v().ASTIfElseFlipped = true;
            return;
        }
    }
}
