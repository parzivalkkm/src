// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stmt_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Stmt;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public abstract class Stmt_c extends Term_c
    implements Stmt
{

    public Stmt_c(Position pos)
    {
        super(pos);
    }
}
