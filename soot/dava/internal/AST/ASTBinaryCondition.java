// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTBinaryCondition.java

package soot.dava.internal.AST;

import soot.UnitPrinter;
import soot.ValueBox;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.dava.toolkits.base.misc.ConditionFlipper;
import soot.jimple.ConditionExpr;
import soot.jimple.Jimple;

// Referenced classes of package soot.dava.internal.AST:
//            ASTUnaryBinaryCondition

public class ASTBinaryCondition extends ASTUnaryBinaryCondition
{

    public ASTBinaryCondition(ConditionExpr condition)
    {
        this.condition = condition;
    }

    public ConditionExpr getConditionExpr()
    {
        return condition;
    }

    public void apply(Analysis a)
    {
        a.caseASTBinaryCondition(this);
    }

    public String toString()
    {
        return condition.toString();
    }

    public void toString(UnitPrinter up)
    {
        Jimple.v().newConditionExprBox(condition).toString(up);
    }

    public void flip()
    {
        condition = ConditionFlipper.flip(condition);
    }

    public boolean isNotted()
    {
        return true;
    }

    ConditionExpr condition;
}
