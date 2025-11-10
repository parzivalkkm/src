// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbAssign_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.util.Position;
import polyglot.visit.AmbiguityRemover;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Assign_c

public class AmbAssign_c extends Assign_c
    implements AmbAssign
{

    public AmbAssign_c(Position pos, Expr left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos, left, op, right);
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
        v.visitCFG(right(), this);
    }

    protected void acceptCFGOpAssign(CFGBuilder v)
    {
        v.edge(left(), right().entry());
        v.visitCFG(right(), this);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        Assign n = (Assign)super.disambiguate(ar);
        if(n.left() instanceof Local)
            return ar.nodeFactory().LocalAssign(n.position(), (Local)left(), operator(), right());
        if(n.left() instanceof Field)
            return ar.nodeFactory().FieldAssign(n.position(), (Field)left(), operator(), right());
        if(n.left() instanceof ArrayAccess)
            return ar.nodeFactory().ArrayAccessAssign(n.position(), (ArrayAccess)left(), operator(), right());
        else
            throw new SemanticException("Could not disambiguate left side of assignment!", n.position());
    }
}
