// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETDoWhileNode.java

package soot.dava.internal.SET;

import java.util.LinkedList;
import java.util.Map;
import soot.dava.internal.AST.ASTDoWhileNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.jimple.ConditionExpr;
import soot.jimple.IfStmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETCycleNode

public class SETDoWhileNode extends SETCycleNode
{

    public SETDoWhileNode(AugmentedStmt characterizingStmt, AugmentedStmt entryPoint, IterableSet body)
    {
        super(characterizingStmt, body);
        this.entryPoint = entryPoint;
        IterableSet subBody = (IterableSet)body.clone();
        subBody.remove(characterizingStmt);
        add_SubBody(subBody);
    }

    public IterableSet get_NaturalExits()
    {
        IterableSet c = new IterableSet();
        c.add(get_CharacterizingStmt());
        return c;
    }

    public ASTNode emit_AST()
    {
        return new ASTDoWhileNode(get_Label(), (ConditionExpr)((IfStmt)get_CharacterizingStmt().get_Stmt()).getCondition(), emit_ASTBody((IterableSet)body2childChain.get(subBodies.get(0))));
    }

    public AugmentedStmt get_EntryStmt()
    {
        return entryPoint;
    }

    private AugmentedStmt entryPoint;
}
