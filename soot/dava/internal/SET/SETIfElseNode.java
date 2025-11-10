// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETIfElseNode.java

package soot.dava.internal.SET;

import java.util.List;
import java.util.Map;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.misc.ConditionFlipper;
import soot.jimple.ConditionExpr;
import soot.jimple.IfStmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETDagNode, SETNode

public class SETIfElseNode extends SETDagNode
{

    public SETIfElseNode(AugmentedStmt characterizingStmt, IterableSet body, IterableSet ifBody, IterableSet elseBody)
    {
        super(characterizingStmt, body);
        this.ifBody = ifBody;
        this.elseBody = elseBody;
        add_SubBody(ifBody);
        add_SubBody(elseBody);
    }

    public IterableSet get_NaturalExits()
    {
        IterableSet c = new IterableSet();
        IterableSet ifChain = (IterableSet)body2childChain.get(ifBody);
        if(!ifChain.isEmpty())
            c.addAll(((SETNode)ifChain.getLast()).get_NaturalExits());
        IterableSet elseChain = (IterableSet)body2childChain.get(elseBody);
        if(!elseChain.isEmpty())
            c.addAll(((SETNode)elseChain.getLast()).get_NaturalExits());
        return c;
    }

    public ASTNode emit_AST()
    {
        List astBody0 = emit_ASTBody((IterableSet)body2childChain.get(ifBody));
        List astBody1 = emit_ASTBody((IterableSet)body2childChain.get(elseBody));
        ConditionExpr ce = (ConditionExpr)((IfStmt)get_CharacterizingStmt().get_Stmt()).getCondition();
        if(astBody0.isEmpty())
        {
            List tbody = astBody0;
            astBody0 = astBody1;
            astBody1 = tbody;
            ce = ConditionFlipper.flip(ce);
        }
        if(astBody1.isEmpty())
            return new ASTIfNode(get_Label(), ce, astBody0);
        else
            return new ASTIfElseNode(get_Label(), ce, astBody0, astBody1);
    }

    private IterableSet ifBody;
    private IterableSet elseBody;
}
