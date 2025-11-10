// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   If.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            CompoundStmt, Expr, Stmt

public interface If
    extends CompoundStmt
{

    public abstract Expr cond();

    public abstract If cond(Expr expr);

    public abstract Stmt consequent();

    public abstract If consequent(Stmt stmt);

    public abstract Stmt alternative();

    public abstract If alternative(Stmt stmt);
}
