// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETDagNode.java

package soot.dava.internal.SET;

import soot.dava.internal.asg.AugmentedStmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETControlFlowNode

public abstract class SETDagNode extends SETControlFlowNode
{

    public SETDagNode(AugmentedStmt characterizingStmt, IterableSet body)
    {
        super(characterizingStmt, body);
    }

    public AugmentedStmt get_EntryStmt()
    {
        return get_CharacterizingStmt();
    }
}
