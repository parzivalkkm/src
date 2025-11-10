// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTCleanerTwo.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            IfElseBreaker

public class ASTCleanerTwo extends DepthFirstAdapter
{

    public ASTCleanerTwo()
    {
    }

    public ASTCleanerTwo(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void normalRetrieving(ASTNode node)
    {
        if(node instanceof ASTSwitchNode)
        {
            dealWithSwitchNode((ASTSwitchNode)node);
            return;
        }
        Iterator sbit = node.get_SubBodies().iterator();
        for(int subBodyNumber = 0; sbit.hasNext(); subBodyNumber++)
        {
            List subBody = (List)sbit.next();
            Iterator it = subBody.iterator();
            for(int nodeNumber = 0; it.hasNext(); nodeNumber++)
            {
                ASTNode temp = (ASTNode)it.next();
                if(temp instanceof ASTIfElseNode)
                {
                    IfElseBreaker breaker = new IfElseBreaker();
                    boolean success = false;
                    if(breaker.isIfElseBreakingPossiblePatternOne((ASTIfElseNode)temp))
                        success = true;
                    else
                    if(breaker.isIfElseBreakingPossiblePatternTwo((ASTIfElseNode)temp))
                        success = true;
                    if(success);
                    if(success)
                    {
                        List newBody = breaker.createNewBody(subBody, nodeNumber);
                        if(newBody != null)
                        {
                            if(node instanceof ASTIfElseNode)
                            {
                                if(subBodyNumber == 0)
                                {
                                    List subBodies = node.get_SubBodies();
                                    List ifElseBody = (List)subBodies.get(1);
                                    ((ASTIfElseNode)node).replaceBody(newBody, ifElseBody);
                                    G.v().ASTTransformations_modified = true;
                                    return;
                                }
                                if(subBodyNumber == 1)
                                {
                                    List subBodies = node.get_SubBodies();
                                    List ifBody = (List)subBodies.get(0);
                                    ((ASTIfElseNode)node).replaceBody(ifBody, newBody);
                                    G.v().ASTTransformations_modified = true;
                                    return;
                                } else
                                {
                                    throw new RuntimeException("Please report benchmark to programmer");
                                }
                            }
                            if(node instanceof ASTMethodNode)
                            {
                                ((ASTMethodNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTSynchronizedBlockNode)
                            {
                                ((ASTSynchronizedBlockNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTLabeledBlockNode)
                            {
                                ((ASTLabeledBlockNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTUnconditionalLoopNode)
                            {
                                ((ASTUnconditionalLoopNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTIfNode)
                            {
                                ((ASTIfNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTWhileNode)
                            {
                                ((ASTWhileNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTDoWhileNode)
                            {
                                ((ASTDoWhileNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                            if(node instanceof ASTForLoopNode)
                            {
                                ((ASTForLoopNode)node).replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                                return;
                            } else
                            {
                                throw new RuntimeException("Please report benchmark to programmer");
                            }
                        }
                    }
                }
                temp.apply(this);
            }

        }

    }

    public void caseASTTryNode(ASTTryNode node)
    {
        inASTTryNode(node);
        List tryBody = node.get_TryBody();
        Iterator it = tryBody.iterator();
        for(int nodeNumber = 0; it.hasNext(); nodeNumber++)
        {
            ASTNode temp = (ASTNode)it.next();
            if(temp instanceof ASTIfElseNode)
            {
                IfElseBreaker breaker = new IfElseBreaker();
                boolean success = false;
                if(breaker.isIfElseBreakingPossiblePatternOne((ASTIfElseNode)temp))
                    success = true;
                else
                if(breaker.isIfElseBreakingPossiblePatternTwo((ASTIfElseNode)temp))
                    success = true;
                if(G.v().ASTTransformations_modified)
                    return;
                if(success)
                {
                    List newBody = breaker.createNewBody(tryBody, nodeNumber);
                    if(newBody != null)
                    {
                        node.replaceTryBody(newBody);
                        G.v().ASTTransformations_modified = true;
                        return;
                    }
                }
            }
            temp.apply(this);
        }

        Map exceptionMap = node.get_ExceptionMap();
        Map paramMap = node.get_ParamMap();
        List catchList = node.get_CatchList();
        Iterator itBody = null;
        for(it = catchList.iterator(); it.hasNext();)
        {
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            SootClass sootClass = (SootClass)exceptionMap.get(catchBody);
            Type type = sootClass.getType();
            caseType(type);
            Local local = (Local)paramMap.get(catchBody);
            decideCaseExprOrRef(local);
            List body = (List)catchBody.o;
            itBody = body.iterator();
            int nodeNumber = 0;
            while(itBody.hasNext()) 
            {
                ASTNode temp = (ASTNode)itBody.next();
                if(temp instanceof ASTIfElseNode)
                {
                    IfElseBreaker breaker = new IfElseBreaker();
                    boolean success = false;
                    if(breaker.isIfElseBreakingPossiblePatternOne((ASTIfElseNode)temp))
                        success = true;
                    else
                    if(breaker.isIfElseBreakingPossiblePatternTwo((ASTIfElseNode)temp))
                        success = true;
                    if(G.v().ASTTransformations_modified)
                        return;
                    if(success)
                    {
                        List newBody = breaker.createNewBody(body, nodeNumber);
                        if(newBody != null)
                        {
                            catchBody.replaceBody(newBody);
                            G.v().ASTTransformations_modified = true;
                            return;
                        }
                    }
                }
                temp.apply(this);
                nodeNumber++;
            }
        }

        outASTTryNode(node);
    }

    private void dealWithSwitchNode(ASTSwitchNode node)
    {
        List indexList = node.getIndexList();
        Map index2BodyList = node.getIndex2BodyList();
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object currentIndex = it.next();
            List body = (List)index2BodyList.get(currentIndex);
            if(body != null)
            {
                Iterator itBody = body.iterator();
                int nodeNumber = 0;
                while(itBody.hasNext()) 
                {
                    ASTNode temp = (ASTNode)itBody.next();
                    if(temp instanceof ASTIfElseNode)
                    {
                        IfElseBreaker breaker = new IfElseBreaker();
                        boolean success = false;
                        if(breaker.isIfElseBreakingPossiblePatternOne((ASTIfElseNode)temp))
                            success = true;
                        else
                        if(breaker.isIfElseBreakingPossiblePatternTwo((ASTIfElseNode)temp))
                            success = true;
                        if(G.v().ASTTransformations_modified)
                            return;
                        if(success)
                        {
                            List newBody = breaker.createNewBody(body, nodeNumber);
                            if(newBody != null)
                            {
                                index2BodyList.put(currentIndex, newBody);
                                node.replaceIndex2BodyList(index2BodyList);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                        }
                    }
                    temp.apply(this);
                    nodeNumber++;
                }
            }
        } while(true);
    }
}
