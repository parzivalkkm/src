// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalAssign_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Assign_c

public class LocalAssign_c extends Assign_c
    implements LocalAssign
{

    public LocalAssign_c(Position pos, Local left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos, left, op, right);
    }

    public Assign left(Expr left)
    {
        LocalAssign_c n = (LocalAssign_c)super.left(left);
        n.assertLeftType();
        return n;
    }

    private void assertLeftType()
    {
        if(!(left() instanceof Local))
            throw new InternalCompilerError("left expression of an LocalAssign must be a local");
        else
            return;
    }

    public Term entry()
    {
        if(operator() != Assign.ASSIGN)
            return left();
        else
            return right().entry();
    }

    protected void acceptCFGAssign(CFGBuilder v)
    {
        Local l = (Local)left();
        v.visitCFG(right(), this);
    }

    protected void acceptCFGOpAssign(CFGBuilder v)
    {
        Local l = (Local)left();
        v.visitThrow(l);
        v.edge(l, right().entry());
        v.visitCFG(right(), this);
    }
}
