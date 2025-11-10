// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTAggregatedCondition.java

package soot.dava.internal.AST;


// Referenced classes of package soot.dava.internal.AST:
//            ASTCondition

public abstract class ASTAggregatedCondition extends ASTCondition
{

    public ASTAggregatedCondition(ASTCondition left, ASTCondition right)
    {
        not = false;
        this.left = left;
        this.right = right;
    }

    public ASTCondition getLeftOp()
    {
        return left;
    }

    public ASTCondition getRightOp()
    {
        return right;
    }

    public void setLeftOp(ASTCondition left)
    {
        this.left = left;
    }

    public void setRightOp(ASTCondition right)
    {
        this.right = right;
    }

    public void flip()
    {
        if(not)
            not = false;
        else
            not = true;
    }

    public boolean isNotted()
    {
        return not;
    }

    ASTCondition left;
    ASTCondition right;
    boolean not;
}
