// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Loop.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            CompoundStmt, Expr, Stmt, Term

public interface Loop
    extends CompoundStmt
{

    public abstract Expr cond();

    public abstract boolean condIsConstant();

    public abstract boolean condIsConstantTrue();

    public abstract Stmt body();

    public abstract Term continueTarget();
}
