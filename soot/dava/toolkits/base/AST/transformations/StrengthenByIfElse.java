// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrengthenByIfElse.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;

public class StrengthenByIfElse
{

    public StrengthenByIfElse()
    {
    }

    public static List getNewNode(ASTNode loopNode, ASTIfElseNode ifElseNode)
    {
label0:
        {
            List elseBody = ifElseNode.getElseBody();
            if(elseBody.size() != 1)
                return null;
            ASTNode tempNode = (ASTNode)elseBody.get(0);
            if(!(tempNode instanceof ASTStatementSequenceNode))
                return null;
            List statements = ((ASTStatementSequenceNode)tempNode).getStatements();
            Iterator stmtIt = statements.iterator();
            Stmt stmt;
label1:
            do
            {
                String labelBroken;
                String loopLabel;
                do
                {
                    if(!stmtIt.hasNext())
                        break label0;
                    AugmentedStmt as = (AugmentedStmt)stmtIt.next();
                    stmt = as.get_Stmt();
                    if(!(stmt instanceof DAbruptStmt))
                        continue label1;
                    DAbruptStmt abStmt = (DAbruptStmt)stmt;
                    if(!abStmt.is_Break())
                        return null;
                    if(stmtIt.hasNext())
                        return null;
                    SETNodeLabel label = abStmt.getLabel();
                    labelBroken = label.toString();
                    loopLabel = ((ASTLabeledNode)loopNode).get_Label().toString();
                } while(labelBroken == null || loopLabel == null || labelBroken.compareTo(loopLabel) != 0);
                if((loopNode instanceof ASTWhileNode) && statements.size() != 1)
                    return null;
                ASTWhileNode newWhileNode = makeWhileNode(ifElseNode, loopNode);
                if(newWhileNode == null)
                    return null;
                List toReturn = new ArrayList();
                toReturn.add(newWhileNode);
                if(statements.size() != 1)
                {
                    Iterator tempIt = statements.iterator();
                    List newStmts = new ArrayList();
                    do
                    {
                        if(!tempIt.hasNext())
                            break;
                        AugmentedStmt tempStmt = (AugmentedStmt)tempIt.next();
                        if(tempIt.hasNext())
                            newStmts.add(tempStmt);
                    } while(true);
                    toReturn.add(new ASTStatementSequenceNode(newStmts));
                }
                return toReturn;
            } while(!(stmt instanceof ReturnStmt) && !(stmt instanceof ReturnVoidStmt));
            if(!(loopNode instanceof ASTUnconditionalLoopNode) || stmtIt.hasNext())
                return null;
            ASTWhileNode newWhileNode = makeWhileNode(ifElseNode, loopNode);
            if(newWhileNode == null)
            {
                return null;
            } else
            {
                List toReturn = new ArrayList();
                toReturn.add(newWhileNode);
                List newStmts = new ArrayList(statements);
                toReturn.add(new ASTStatementSequenceNode(newStmts));
                return toReturn;
            }
        }
        return null;
    }

    private static ASTWhileNode makeWhileNode(ASTIfElseNode ifElseNode, ASTNode loopNode)
    {
        ASTCondition outerCond = null;
        ASTCondition innerCond = ifElseNode.get_Condition();
        ASTCondition newCond = null;
        if(loopNode instanceof ASTWhileNode)
        {
            outerCond = ((ASTWhileNode)loopNode).get_Condition();
            newCond = new ASTAndCondition(outerCond, innerCond);
        } else
        if(loopNode instanceof ASTUnconditionalLoopNode)
            newCond = innerCond;
        else
            return null;
        List loopBody = ifElseNode.getIfBody();
        SETNodeLabel newLabel = ((ASTLabeledNode)loopNode).get_Label();
        return new ASTWhileNode(newLabel, newCond, loopBody);
    }
}
