// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrengthenByIf.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;

public class StrengthenByIf
{

    public StrengthenByIf()
    {
    }

    public static List getNewNode(ASTNode loopNode, ASTIfNode ifNode)
    {
label0:
        {
            List ifBody = ifNode.getIfBody();
            String label = isItOnlyBreak(ifBody);
            if(label != null)
            {
                if(((ASTLabeledNode)loopNode).get_Label().toString() != null && ((ASTLabeledNode)loopNode).get_Label().toString().compareTo(label) == 0)
                {
                    if(loopNode instanceof ASTWhileNode)
                    {
                        ASTCondition outerCond = ((ASTWhileNode)loopNode).get_Condition();
                        ASTCondition innerCond = ifNode.get_Condition();
                        innerCond.flip();
                        ASTCondition newCond = new ASTAndCondition(outerCond, innerCond);
                        List newWhileBody = new ArrayList();
                        SETNodeLabel newLabel = new SETNodeLabel();
                        List toReturn = new ArrayList();
                        toReturn.add(new ASTWhileNode(newLabel, newCond, newWhileBody));
                        return toReturn;
                    }
                    if(loopNode instanceof ASTDoWhileNode)
                        return null;
                    if(loopNode instanceof ASTUnconditionalLoopNode)
                    {
                        ASTCondition innerCond = ifNode.get_Condition();
                        innerCond.flip();
                        List newWhileBody = new ArrayList();
                        SETNodeLabel newLabel = new SETNodeLabel();
                        List toReturn = new ArrayList();
                        toReturn.add(new ASTWhileNode(newLabel, innerCond, newWhileBody));
                        return toReturn;
                    }
                }
                break label0;
            }
            if(!(loopNode instanceof ASTUnconditionalLoopNode) || ifBody.size() != 1)
                break label0;
            ASTNode tempNode = (ASTNode)ifBody.get(0);
            if(!(tempNode instanceof ASTStatementSequenceNode))
                break label0;
            List statements = ((ASTStatementSequenceNode)tempNode).getStatements();
            Iterator stIt = statements.iterator();
            Stmt stmt;
label1:
            do
            {
                String loopLabel;
                String breakLabel;
                do
                {
                    DAbruptStmt abStmt;
                    do
                    {
                        if(!stIt.hasNext())
                            break label0;
                        AugmentedStmt as = (AugmentedStmt)stIt.next();
                        stmt = as.get_Stmt();
                        if(!(stmt instanceof DAbruptStmt) || stIt.hasNext())
                            continue label1;
                        abStmt = (DAbruptStmt)stmt;
                    } while(!abStmt.is_Break());
                    loopLabel = ((ASTLabeledNode)loopNode).get_Label().toString();
                    breakLabel = abStmt.getLabel().toString();
                } while(loopLabel == null || breakLabel == null || loopLabel.compareTo(breakLabel) != 0);
                ASTCondition innerCond = ifNode.get_Condition();
                innerCond.flip();
                List newWhileBody = new ArrayList();
                SETNodeLabel newLabel = ((ASTUnconditionalLoopNode)loopNode).get_Label();
                List toReturn = new ArrayList();
                toReturn.add(new ASTWhileNode(newLabel, innerCond, newWhileBody));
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
                return toReturn;
            } while(!(stmt instanceof ReturnStmt) && !(stmt instanceof ReturnVoidStmt) || stIt.hasNext());
            ASTCondition innerCond = ifNode.get_Condition();
            innerCond.flip();
            List newWhileBody = new ArrayList();
            SETNodeLabel newLabel = new SETNodeLabel();
            List toReturn = new ArrayList();
            toReturn.add(new ASTWhileNode(newLabel, innerCond, newWhileBody));
            Iterator tempIt = statements.iterator();
            List newStmts = new ArrayList();
            for(; tempIt.hasNext(); newStmts.add(tempIt.next()));
            toReturn.add(new ASTStatementSequenceNode(newStmts));
            return toReturn;
        }
        return null;
    }

    private static String isItOnlyBreak(List body)
    {
        if(body.size() != 1)
            return null;
        ASTNode tempNode = (ASTNode)body.get(0);
        if(!(tempNode instanceof ASTStatementSequenceNode))
            return null;
        List statements = ((ASTStatementSequenceNode)tempNode).getStatements();
        if(statements.size() != 1)
            return null;
        AugmentedStmt as = (AugmentedStmt)statements.get(0);
        Stmt stmt = as.get_Stmt();
        if(!(stmt instanceof DAbruptStmt))
            return null;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(!abStmt.is_Break())
            return null;
        else
            return abStmt.getLabel().toString();
    }
}
