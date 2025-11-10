// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayAccessAssign_c.java

package polyglot.ext.jl.ast;

import java.util.ArrayList;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Assign_c

public class ArrayAccessAssign_c extends Assign_c
    implements ArrayAccessAssign
{

    public ArrayAccessAssign_c(Position pos, ArrayAccess left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos, left, op, right);
    }

    public Assign left(Expr left)
    {
        ArrayAccessAssign_c n = (ArrayAccessAssign_c)super.left(left);
        n.assertLeftType();
        return n;
    }

    private void assertLeftType()
    {
        if(!(left() instanceof ArrayAccess))
            throw new InternalCompilerError("left expression of an ArrayAccessAssign must be an array access");
        else
            return;
    }

    public Term entry()
    {
        return left().entry();
    }

    protected void acceptCFGAssign(CFGBuilder v)
    {
        ArrayAccess a = (ArrayAccess)left();
        v.visitCFG(a.array(), a.index().entry());
        v.visitCFG(a.index(), right().entry());
        v.visitCFG(right(), this);
    }

    protected void acceptCFGOpAssign(CFGBuilder v)
    {
        ArrayAccess a = (ArrayAccess)left();
        v.visitCFG(a.array(), a.index().entry());
        v.visitCFG(a.index(), a);
        v.visitThrow(a);
        v.edge(a, right().entry());
        v.visitCFG(right(), this);
    }

    public List throwTypes(TypeSystem ts)
    {
        List l = new ArrayList(super.throwTypes(ts));
        if(throwsArrayStoreException())
            l.add(ts.ArrayStoreException());
        l.add(ts.NullPointerException());
        l.add(ts.OutOfBoundsException());
        return l;
    }

    public boolean throwsArrayStoreException()
    {
        return op == Assign.ASSIGN && left.type().isReference();
    }
}
