// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTControlFlowNode.java

package soot.dava.internal.AST;

import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.*;
import soot.jimple.ConditionExpr;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTBinaryCondition, ASTCondition

public abstract class ASTControlFlowNode extends ASTLabeledNode
{

    public ASTControlFlowNode(SETNodeLabel label, ConditionExpr condition)
    {
        super(label);
        this.condition = new ASTBinaryCondition(condition);
    }

    public ASTControlFlowNode(SETNodeLabel label, ASTCondition condition)
    {
        super(label);
        this.condition = condition;
    }

    public ASTCondition get_Condition()
    {
        return condition;
    }

    public void set_Condition(ASTCondition condition)
    {
        this.condition = condition;
    }

    public void perform_Analysis(ASTAnalysis a)
    {
        if(condition instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)condition).getConditionExpr();
            ASTWalker.v().walk_value(a, condExpr);
        }
        if(a instanceof TryContentsFinder)
            TryContentsFinder.v().add_ExceptionSet(this, TryContentsFinder.v().remove_CurExceptionSet());
        perform_AnalysisOnSubBodies(a);
    }

    ASTCondition condition;
}
