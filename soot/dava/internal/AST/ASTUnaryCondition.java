// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTUnaryCondition.java

package soot.dava.internal.AST;

import soot.UnitPrinter;
import soot.Value;
import soot.dava.internal.javaRep.DNotExpr;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTUnaryBinaryCondition

public class ASTUnaryCondition extends ASTUnaryBinaryCondition
{

    public ASTUnaryCondition(Value value)
    {
        this.value = value;
    }

    public void apply(Analysis a)
    {
        a.caseASTUnaryCondition(this);
    }

    public Value getValue()
    {
        return value;
    }

    public void setValue(Value value)
    {
        this.value = value;
    }

    public String toString()
    {
        return value.toString();
    }

    public void toString(UnitPrinter up)
    {
        value.toString(up);
    }

    public void flip()
    {
        if(value instanceof DNotExpr)
            value = ((DNotExpr)value).getOp();
        else
            value = new DNotExpr(value);
    }

    public boolean isNotted()
    {
        return value instanceof DNotExpr;
    }

    Value value;
}
