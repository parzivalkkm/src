// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UselessLabeledBlockRemover.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.G;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            UselessLabelFinder

public class UselessLabeledBlockRemover extends DepthFirstAdapter
{

    public UselessLabeledBlockRemover()
    {
        changed = false;
    }

    public UselessLabeledBlockRemover(boolean verbose)
    {
        super(verbose);
        changed = false;
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        if(changed)
            G.v().ASTTransformations_modified = true;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        changed = UselessLabelFinder.v().findAndKill(node);
    }

    public void outASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTSwitchNode(ASTSwitchNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTIfNode(ASTIfNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public void outASTTryNode(ASTTryNode node)
    {
        boolean modified = UselessLabelFinder.v().findAndKill(node);
        if(modified)
            changed = true;
    }

    public static void removeLabeledBlock(ASTNode node, ASTLabeledBlockNode labelBlock, int subBodyNumber, int nodeNumber)
    {
        if(!(node instanceof ASTIfElseNode))
        {
            List subBodies = node.get_SubBodies();
            if(subBodies.size() != 1)
                throw new RuntimeException("Please report this benchmark to the programmer");
            List onlySubBody = (List)subBodies.get(0);
            List newBody = createNewSubBody(onlySubBody, nodeNumber, labelBlock);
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
            List newBody = createNewSubBody(toModifySubBody, nodeNumber, labelBlock);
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

    public static List createNewSubBody(List oldSubBody, int nodeNumber, ASTLabeledBlockNode labelBlock)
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
        if(!(toRemove instanceof ASTLabeledBlockNode))
            return null;
        ASTLabeledBlockNode toRemoveNode = (ASTLabeledBlockNode)toRemove;
        SETNodeLabel label = toRemoveNode.get_Label();
        if(label.toString() != null)
            return null;
        List blocksSubBodies = toRemoveNode.get_SubBodies();
        List onlySubBodyOfLabeledBlock = (List)blocksSubBodies.get(0);
        newSubBody.addAll(onlySubBodyOfLabeledBlock);
        for(; it.hasNext(); newSubBody.add(it.next()));
        return newSubBody;
    }

    boolean changed;
}
