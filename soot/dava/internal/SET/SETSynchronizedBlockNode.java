// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETSynchronizedBlockNode.java

package soot.dava.internal.SET;

import java.util.*;
import soot.Value;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTSynchronizedBlockNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.finders.ExceptionNode;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode

public class SETSynchronizedBlockNode extends SETNode
{

    public SETSynchronizedBlockNode(ExceptionNode en, Value local)
    {
        super(en.get_Body());
        add_SubBody(en.get_TryBody());
        add_SubBody(en.get_CatchBody());
        this.local = local;
    }

    public IterableSet get_NaturalExits()
    {
        return ((SETNode)((IterableSet)body2childChain.get(subBodies.get(0))).getLast()).get_NaturalExits();
    }

    public ASTNode emit_AST()
    {
        return new ASTSynchronizedBlockNode(get_Label(), emit_ASTBody((IterableSet)body2childChain.get(subBodies.get(0))), local);
    }

    public AugmentedStmt get_EntryStmt()
    {
        return ((SETNode)((IterableSet)body2childChain.get(subBodies.get(0))).getFirst()).get_EntryStmt();
    }

    protected boolean resolve(SETNode parent)
    {
        for(Iterator sbit = parent.get_SubBodies().iterator(); sbit.hasNext();)
        {
            IterableSet subBody = (IterableSet)sbit.next();
            if(subBody.intersects(get_Body()))
                return subBody.isSupersetOf(get_Body());
        }

        return true;
    }

    private Value local;
}
