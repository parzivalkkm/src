// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Loop_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Expr;
import polyglot.ast.Loop;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public abstract class Loop_c extends Stmt_c
    implements Loop
{

    public Loop_c(Position pos)
    {
        super(pos);
    }

    public boolean condIsConstant()
    {
        return cond().isConstant();
    }

    public boolean condIsConstantTrue()
    {
        return Boolean.TRUE.equals(cond().constantValue());
    }
}
