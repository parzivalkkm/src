// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrAggregatorThree.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.G;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;

public class OrAggregatorThree
{

    public OrAggregatorThree()
    {
    }

    public static void checkAndTransform(ASTNode node, ASTIfNode ifOne, ASTIfNode ifTwo, int nodeNumber, int subBodyNumber)
    {
        if(!(node instanceof ASTIfElseNode))
        {
            List subBodies = node.get_SubBodies();
            if(subBodies.size() != 1)
                throw new RuntimeException("Please report this benchmark to the programmer");
            List onlySubBody = (List)subBodies.get(0);
            List newBody = createNewNodeBody(onlySubBody, nodeNumber, ifOne, ifTwo);
            if(newBody == null)
                return;
            if(node instanceof ASTMethodNode)
            {
                ((ASTMethodNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTSynchronizedBlockNode)
            {
                ((ASTSynchronizedBlockNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTLabeledBlockNode)
            {
                ((ASTLabeledBlockNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTUnconditionalLoopNode)
            {
                ((ASTUnconditionalLoopNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTIfNode)
            {
                ((ASTIfNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTWhileNode)
            {
                ((ASTWhileNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            if(node instanceof ASTDoWhileNode)
            {
                ((ASTDoWhileNode)node).replaceBody(newBody);
                G.v().ASTTransformations_modified = true;
            } else
            {
                return;
            }
        } else
        {
            if(subBodyNumber != 0 && subBodyNumber != 1)
                return;
            List subBodies = node.get_SubBodies();
            if(subBodies.size() != 2)
                throw new RuntimeException("Please report this benchmark to the programmer");
            List toModifySubBody = (List)subBodies.get(subBodyNumber);
            List newBody = createNewNodeBody(toModifySubBody, nodeNumber, ifOne, ifTwo);
            if(newBody == null)
                return;
            if(subBodyNumber == 0)
            {
                G.v().ASTTransformations_modified = true;
                ((ASTIfElseNode)node).replaceBody(newBody, (List)subBodies.get(1));
            } else
            if(subBodyNumber == 1)
            {
                G.v().ASTTransformations_modified = true;
                ((ASTIfElseNode)node).replaceBody((List)subBodies.get(0), newBody);
            }
        }
    }

    public static List createNewNodeBody(List oldSubBody, int nodeNumber, ASTIfNode ifOne, ASTIfNode ifTwo)
    {
        if(!matchPattern(ifOne, ifTwo))
            return null;
        List newSubBody = new ArrayList();
        Iterator it = oldSubBody.iterator();
        for(int index = 0; index != nodeNumber; index++)
        {
            if(!it.hasNext())
                return null;
            newSubBody.add(it.next());
        }

        ASTNode isItIfOne = (ASTNode)it.next();
        if(!(isItIfOne instanceof ASTIfNode))
            return null;
        ASTNode isItIfTwo = (ASTNode)it.next();
        if(!(isItIfTwo instanceof ASTIfNode) || !matchPattern((ASTIfNode)isItIfOne, (ASTIfNode)isItIfTwo))
            return null;
        ASTIfNode firstOne = (ASTIfNode)isItIfOne;
        ASTIfNode secondOne = (ASTIfNode)isItIfTwo;
        ASTCondition firstCond = firstOne.get_Condition();
        ASTCondition secondCond = secondOne.get_Condition();
        ASTCondition newCond = new ASTOrCondition(firstCond, secondCond);
        ASTIfNode newNode = new ASTIfNode(firstOne.get_Label(), newCond, firstOne.getIfBody());
        newSubBody.add(newNode);
        for(; it.hasNext(); newSubBody.add(it.next()));
        return newSubBody;
    }

    private static boolean matchPattern(ASTIfNode one, ASTIfNode two)
    {
        List subBodiesOne = one.get_SubBodies();
        List subBodiesTwo = two.get_SubBodies();
        if(subBodiesOne.size() != 1 || subBodiesTwo.size() != 1)
            return false;
        List onlySubBodyOne = (List)subBodiesOne.get(0);
        List onlySubBodyTwo = (List)subBodiesTwo.get(0);
        if(onlySubBodyOne.size() != 1 || onlySubBodyTwo.size() != 1)
            return false;
        ASTNode onlyASTNodeOne = (ASTNode)onlySubBodyOne.get(0);
        ASTNode onlyASTNodeTwo = (ASTNode)onlySubBodyTwo.get(0);
        if(!(onlyASTNodeOne instanceof ASTStatementSequenceNode) || !(onlyASTNodeTwo instanceof ASTStatementSequenceNode))
            return false;
        ASTStatementSequenceNode stmtSeqOne = (ASTStatementSequenceNode)onlyASTNodeOne;
        ASTStatementSequenceNode stmtSeqTwo = (ASTStatementSequenceNode)onlyASTNodeTwo;
        List stmtsOne = stmtSeqOne.getStatements();
        List stmtsTwo = stmtSeqTwo.getStatements();
        if(stmtsOne.size() != 1 || stmtsTwo.size() != 1)
            return false;
        AugmentedStmt asOne = (AugmentedStmt)stmtsOne.get(0);
        AugmentedStmt asTwo = (AugmentedStmt)stmtsTwo.get(0);
        Stmt s1 = asOne.get_Stmt();
        Stmt s2 = asTwo.get_Stmt();
        if(s1.toString().compareTo(s2.toString()) != 0)
            return false;
        if((s1 instanceof DAbruptStmt) && (s2 instanceof DAbruptStmt))
            return true;
        if((s1 instanceof ReturnStmt) && (s2 instanceof ReturnStmt))
            return true;
        return (s1 instanceof ReturnVoidStmt) && (s2 instanceof ReturnVoidStmt);
    }
}
