// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETLabeledBlockNode.java

package soot.dava.internal.SET;

import java.util.LinkedList;
import java.util.Map;
import soot.dava.internal.AST.ASTLabeledBlockNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode

public class SETLabeledBlockNode extends SETNode
{

    public SETLabeledBlockNode(IterableSet body)
    {
        super(body);
        add_SubBody(body);
    }

    public IterableSet get_NaturalExits()
    {
        return ((SETNode)((IterableSet)body2childChain.get(subBodies.get(0))).getLast()).get_NaturalExits();
    }

    public ASTNode emit_AST()
    {
        return new ASTLabeledBlockNode(get_Label(), emit_ASTBody((IterableSet)body2childChain.get(subBodies.get(0))));
    }

    public AugmentedStmt get_EntryStmt()
    {
        return ((SETNode)((IterableSet)body2childChain.get(subBodies.get(0))).getFirst()).get_EntryStmt();
    }

    protected boolean resolve(SETNode parent)
    {
        throw new RuntimeException("Attempting auto-nest a SETLabeledBlockNode.");
    }
}
