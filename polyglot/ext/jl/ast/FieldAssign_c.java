// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAssign_c.java

package polyglot.ext.jl.ast;

import java.util.ArrayList;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.TypeSystem;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Assign_c

public class FieldAssign_c extends Assign_c
    implements FieldAssign
{

    public FieldAssign_c(Position pos, Field left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos, left, op, right);
    }

    public Assign left(Expr left)
    {
        FieldAssign_c n = (FieldAssign_c)super.left(left);
        n.assertLeftType();
        return n;
    }

    private void assertLeftType()
    {
        if(!(left() instanceof Field))
            throw new InternalCompilerError("left expression of an FieldAssign must be a field");
        else
            return;
    }

    public Term entry()
    {
        Field f = (Field)left();
        if(f.target() instanceof Expr)
            return ((Expr)f.target()).entry();
        if(operator() != Assign.ASSIGN)
            return f;
        else
            return right().entry();
    }

    protected void acceptCFGAssign(CFGBuilder v)
    {
        Field f = (Field)left();
        if(f.target() instanceof Expr)
        {
            Expr o = (Expr)f.target();
            v.visitCFG(o, right().entry());
            v.visitCFG(right(), this);
        } else
        {
            v.visitCFG(right(), this);
        }
    }

    protected void acceptCFGOpAssign(CFGBuilder v)
    {
        Field f = (Field)left();
        if(f.target() instanceof Expr)
        {
            Expr o = (Expr)f.target();
            v.visitCFG(o, f);
            v.visitThrow(f);
            v.edge(f, right().entry());
            v.visitCFG(right(), this);
        } else
        {
            v.visitThrow(f);
            v.edge(f, right().entry());
            v.visitCFG(right(), this);
        }
    }

    public List throwTypes(TypeSystem ts)
    {
        List l = new ArrayList(super.throwTypes(ts));
        Field f = (Field)left();
        if(f.target() instanceof Expr)
            l.add(ts.NullPointerException());
        return l;
    }
}
