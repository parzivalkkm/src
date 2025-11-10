// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTCleaner.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            UselessLabeledBlockRemover, EmptyElseRemover, OrAggregatorThree

public class ASTCleaner extends DepthFirstAdapter
{

    public ASTCleaner()
    {
    }

    public ASTCleaner(boolean verbose)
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
                if(temp instanceof ASTLabeledBlockNode)
                {
                    ASTLabeledBlockNode labelBlock = (ASTLabeledBlockNode)temp;
                    SETNodeLabel label = labelBlock.get_Label();
                    if(label.toString() == null)
                    {
                        UselessLabeledBlockRemover.removeLabeledBlock(node, labelBlock, subBodyNumber, nodeNumber);
                        if(G.v().ASTTransformations_modified)
                            return;
                    }
                } else
                if(temp instanceof ASTIfElseNode)
                {
                    List elseBody = ((ASTIfElseNode)temp).getElseBody();
                    if(elseBody.size() == 0)
                        EmptyElseRemover.removeElseBody(node, (ASTIfElseNode)temp, subBodyNumber, nodeNumber);
                } else
                if((temp instanceof ASTIfNode) && it.hasNext())
                {
                    ASTNode nextNode = (ASTNode)((List)subBody).get(nodeNumber + 1);
                    if(nextNode instanceof ASTIfNode)
                    {
                        OrAggregatorThree.checkAndTransform(node, (ASTIfNode)temp, (ASTIfNode)nextNode, nodeNumber, subBodyNumber);
                        if(G.v().ASTTransformations_modified)
                            return;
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
            if(temp instanceof ASTLabeledBlockNode)
            {
                ASTLabeledBlockNode labelBlock = (ASTLabeledBlockNode)temp;
                SETNodeLabel label = labelBlock.get_Label();
                if(label.toString() == null)
                {
                    List newBody = UselessLabeledBlockRemover.createNewSubBody(tryBody, nodeNumber, labelBlock);
                    if(newBody != null)
                    {
                        node.replaceTryBody(newBody);
                        G.v().ASTTransformations_modified = true;
                    }
                }
            } else
            if(temp instanceof ASTIfElseNode)
            {
                List elseBody = ((ASTIfElseNode)temp).getElseBody();
                if(elseBody.size() == 0)
                {
                    List newBody = EmptyElseRemover.createNewNodeBody(tryBody, nodeNumber, (ASTIfElseNode)temp);
                    if(newBody != null)
                    {
                        node.replaceTryBody(newBody);
                        G.v().ASTTransformations_modified = true;
                        return;
                    }
                }
            } else
            if((temp instanceof ASTIfNode) && it.hasNext())
            {
                ASTNode nextNode = (ASTNode)tryBody.get(nodeNumber + 1);
                if(nextNode instanceof ASTIfNode)
                {
                    List newBody = OrAggregatorThree.createNewNodeBody(tryBody, nodeNumber, (ASTIfNode)temp, (ASTIfNode)nextNode);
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
                if(temp instanceof ASTLabeledBlockNode)
                {
                    ASTLabeledBlockNode labelBlock = (ASTLabeledBlockNode)temp;
                    SETNodeLabel label = labelBlock.get_Label();
                    if(label.toString() == null)
                    {
                        List newBody = UselessLabeledBlockRemover.createNewSubBody(body, nodeNumber, labelBlock);
                        if(newBody != null)
                        {
                            catchBody.replaceBody(newBody);
                            G.v().ASTTransformations_modified = true;
                        }
                    }
                } else
                if(temp instanceof ASTIfElseNode)
                {
                    List elseBody = ((ASTIfElseNode)temp).getElseBody();
                    if(elseBody.size() == 0)
                    {
                        List newBody = EmptyElseRemover.createNewNodeBody(body, nodeNumber, (ASTIfElseNode)temp);
                        if(newBody != null)
                        {
                            catchBody.replaceBody(newBody);
                            G.v().ASTTransformations_modified = true;
                            return;
                        }
                    }
                } else
                if((temp instanceof ASTIfNode) && itBody.hasNext())
                {
                    ASTNode nextNode = (ASTNode)body.get(nodeNumber + 1);
                    if(nextNode instanceof ASTIfNode)
                    {
                        List newBody = OrAggregatorThree.createNewNodeBody(body, nodeNumber, (ASTIfNode)temp, (ASTIfNode)nextNode);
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
                    if(temp instanceof ASTLabeledBlockNode)
                    {
                        ASTLabeledBlockNode labelBlock = (ASTLabeledBlockNode)temp;
                        SETNodeLabel label = labelBlock.get_Label();
                        if(label.toString() == null)
                        {
                            List newBody = UselessLabeledBlockRemover.createNewSubBody(body, nodeNumber, labelBlock);
                            if(newBody != null)
                            {
                                index2BodyList.put(currentIndex, newBody);
                                node.replaceIndex2BodyList(index2BodyList);
                                G.v().ASTTransformations_modified = true;
                            }
                        }
                    } else
                    if(temp instanceof ASTIfElseNode)
                    {
                        List elseBody = ((ASTIfElseNode)temp).getElseBody();
                        if(elseBody.size() == 0)
                        {
                            List newBody = EmptyElseRemover.createNewNodeBody(body, nodeNumber, (ASTIfElseNode)temp);
                            if(newBody != null)
                            {
                                index2BodyList.put(currentIndex, newBody);
                                node.replaceIndex2BodyList(index2BodyList);
                                G.v().ASTTransformations_modified = true;
                                return;
                            }
                        }
                    } else
                    if((temp instanceof ASTIfNode) && itBody.hasNext())
                    {
                        ASTNode nextNode = (ASTNode)body.get(nodeNumber + 1);
                        if(nextNode instanceof ASTIfNode)
                        {
                            List newBody = OrAggregatorThree.createNewNodeBody(body, nodeNumber, (ASTIfNode)temp, (ASTIfNode)nextNode);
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
