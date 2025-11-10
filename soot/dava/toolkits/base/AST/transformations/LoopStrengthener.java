// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopStrengthener.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            StrengthenByIf, StrengthenByIfElse, UselessLabelFinder

public class LoopStrengthener extends DepthFirstAdapter
{

    public LoopStrengthener()
    {
    }

    public LoopStrengthener(boolean verbose)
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
            Object subBody = sbit.next();
            Iterator it = ((List)subBody).iterator();
            for(int nodeNumber = 0; it.hasNext(); nodeNumber++)
            {
                ASTNode temp = (ASTNode)it.next();
                if((temp instanceof ASTWhileNode) || (temp instanceof ASTUnconditionalLoopNode) || (temp instanceof ASTDoWhileNode))
                {
                    ASTNode oneNode = getOnlySubNode(temp);
                    if(oneNode != null)
                    {
                        List newNode = null;
                        if(oneNode instanceof ASTIfNode)
                            newNode = StrengthenByIf.getNewNode(temp, (ASTIfNode)oneNode);
                        else
                        if(oneNode instanceof ASTIfElseNode)
                            newNode = StrengthenByIfElse.getNewNode(temp, (ASTIfElseNode)oneNode);
                        if(newNode != null)
                        {
                            replaceNode(node, subBodyNumber, nodeNumber, temp, newNode);
                            UselessLabelFinder.v().findAndKill(node);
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
            if((temp instanceof ASTWhileNode) || (temp instanceof ASTUnconditionalLoopNode) || (temp instanceof ASTDoWhileNode))
            {
                ASTNode oneNode = getOnlySubNode(temp);
                if(oneNode != null)
                {
                    List newNode = null;
                    if(oneNode instanceof ASTIfNode)
                        newNode = StrengthenByIf.getNewNode(temp, (ASTIfNode)oneNode);
                    else
                    if(oneNode instanceof ASTIfElseNode)
                        newNode = StrengthenByIfElse.getNewNode(temp, (ASTIfElseNode)oneNode);
                    if(newNode != null)
                    {
                        List newBody = createNewSubBody(tryBody, nodeNumber, temp, newNode);
                        if(newBody != null)
                        {
                            node.replaceTryBody(newBody);
                            G.v().ASTTransformations_modified = true;
                        }
                        UselessLabelFinder.v().findAndKill(node);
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
                if((temp instanceof ASTWhileNode) || (temp instanceof ASTUnconditionalLoopNode) || (temp instanceof ASTDoWhileNode))
                {
                    ASTNode oneNode = getOnlySubNode(temp);
                    if(oneNode != null)
                    {
                        List newNode = null;
                        if(oneNode instanceof ASTIfNode)
                            newNode = StrengthenByIf.getNewNode(temp, (ASTIfNode)oneNode);
                        else
                        if(oneNode instanceof ASTIfElseNode)
                            newNode = StrengthenByIfElse.getNewNode(temp, (ASTIfElseNode)oneNode);
                        if(newNode != null)
                        {
                            List newBody = createNewSubBody(body, nodeNumber, temp, newNode);
                            if(newBody != null)
                            {
                                catchBody.replaceBody(newBody);
                                G.v().ASTTransformations_modified = true;
                            }
                            UselessLabelFinder.v().findAndKill(node);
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
                    if((temp instanceof ASTWhileNode) || (temp instanceof ASTUnconditionalLoopNode) || (temp instanceof ASTDoWhileNode))
                    {
                        ASTNode oneNode = getOnlySubNode(temp);
                        if(oneNode != null)
                        {
                            List newNode = null;
                            if(oneNode instanceof ASTIfNode)
                                newNode = StrengthenByIf.getNewNode(temp, (ASTIfNode)oneNode);
                            else
                            if(oneNode instanceof ASTIfElseNode)
                                newNode = StrengthenByIfElse.getNewNode(temp, (ASTIfElseNode)oneNode);
                            if(newNode != null)
                            {
                                List newBody = createNewSubBody(body, nodeNumber, temp, newNode);
                                if(newBody != null)
                                {
                                    index2BodyList.put(currentIndex, newBody);
                                    node.replaceIndex2BodyList(index2BodyList);
                                    G.v().ASTTransformations_modified = true;
                                }
                                UselessLabelFinder.v().findAndKill(node);
                            }
                        }
                    }
                    temp.apply(this);
                    nodeNumber++;
                }
            }
        } while(true);
    }

    private ASTNode getOnlySubNode(ASTNode node)
    {
        if(!(node instanceof ASTWhileNode) && !(node instanceof ASTDoWhileNode) && !(node instanceof ASTUnconditionalLoopNode))
            return null;
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
            return null;
        List subBody = (List)subBodies.get(0);
        if(subBody.size() != 1)
            return null;
        else
            return (ASTNode)subBody.get(0);
    }

    private void replaceNode(ASTNode node, int subBodyNumber, int nodeNumber, ASTNode loopNode, List newNode)
    {
        if(!(node instanceof ASTIfElseNode))
        {
            List subBodies = node.get_SubBodies();
            if(subBodies.size() != 1)
                throw new RuntimeException("Please report this benchmark to the programmer");
            List onlySubBody = (List)subBodies.get(0);
            List newBody = createNewSubBody(onlySubBody, nodeNumber, loopNode, newNode);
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
            List newBody = createNewSubBody(toModifySubBody, nodeNumber, loopNode, newNode);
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
            } else
            {
                return;
            }
        }
    }

    public static List createNewSubBody(List oldSubBody, int nodeNumber, ASTNode oldNode, List newNode)
    {
        List newSubBody = new ArrayList();
        Iterator it = oldSubBody.iterator();
        for(int index = 0; index != nodeNumber; index++)
        {
            if(!it.hasNext())
                return null;
            newSubBody.add(it.next());
        }

        ASTNode toRemove = (ASTNode)it.next();
        if(toRemove.toString().compareTo(oldNode.toString()) != 0)
        {
            System.out.println("The replace nodes dont match please report benchmark to developer");
            return null;
        }
        newSubBody.addAll(newNode);
        for(; it.hasNext(); newSubBody.add(it.next()));
        return newSubBody;
    }
}
