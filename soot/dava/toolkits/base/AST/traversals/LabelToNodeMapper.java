// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabelToNodeMapper.java

package soot.dava.toolkits.base.AST.traversals;

import java.util.HashMap;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

public class LabelToNodeMapper extends DepthFirstAdapter
{

    public LabelToNodeMapper()
    {
        labelsToNode = new HashMap();
    }

    public LabelToNodeMapper(boolean verbose)
    {
        super(verbose);
        labelsToNode = new HashMap();
    }

    public Object getTarget(String label)
    {
        return labelsToNode.get(label);
    }

    private void addToMap(ASTLabeledNode node)
    {
        String str = node.get_Label().toString();
        if(str != null)
            labelsToNode.put(str, node);
    }

    public void inASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        addToMap(node);
    }

    public void inASTTryNode(ASTTryNode node)
    {
        addToMap(node);
    }

    public void inASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        addToMap(node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        addToMap(node);
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        addToMap(node);
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        addToMap(node);
    }

    public void inASTIfNode(ASTIfNode node)
    {
        addToMap(node);
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        addToMap(node);
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        addToMap(node);
    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        addToMap(node);
    }

    private final HashMap labelsToNode;
}
