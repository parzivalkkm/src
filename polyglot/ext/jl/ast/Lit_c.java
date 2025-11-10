// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lit_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public abstract class Lit_c extends Expr_c
    implements Lit
{

    public Lit_c(Position pos)
    {
        super(pos);
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public Term entry()
    {
        return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    public boolean isConstant()
    {
        return true;
    }

    public abstract Object constantValue();
}
