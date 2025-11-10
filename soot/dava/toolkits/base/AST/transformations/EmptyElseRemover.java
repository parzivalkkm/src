// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyElseRemover.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.G;
import soot.dava.internal.AST.*;

public class EmptyElseRemover
{

    public EmptyElseRemover()
    {
    }

    public static void removeElseBody(ASTNode node, ASTIfElseNode ifElseNode, int subBodyNumber, int nodeNumber)
    {
        if(!(node instanceof ASTIfElseNode))
        {
            List subBodies = node.get_SubBodies();
            if(subBodies.size() != 1)
                throw new RuntimeException("Please report this benchmark to the programmer");
            List onlySubBody = (List)subBodies.get(0);
            List newBody = createNewNodeBody(onlySubBody, nodeNumber, ifElseNode);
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
            List newBody = createNewNodeBody(toModifySubBody, nodeNumber, ifElseNode);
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

    public static List createNewNodeBody(List oldSubBody, int nodeNumber, ASTIfElseNode ifElseNode)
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
        if(!(toRemove instanceof ASTIfElseNode))
            return null;
        ASTIfElseNode toRemoveNode = (ASTIfElseNode)toRemove;
        List elseBody = toRemoveNode.getElseBody();
        if(elseBody.size() != 0)
            return null;
        ASTIfNode newNode = new ASTIfNode(toRemoveNode.get_Label(), toRemoveNode.get_Condition(), toRemoveNode.getIfBody());
        newSubBody.add(newNode);
        for(; it.hasNext(); newSubBody.add(it.next()));
        return newSubBody;
    }
}
