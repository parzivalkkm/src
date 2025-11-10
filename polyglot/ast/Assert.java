// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assert.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Stmt, Expr

public interface Assert
    extends Stmt
{

    public abstract Expr cond();

    public abstract Assert cond(Expr expr);

    public abstract Expr errorMessage();

    public abstract Assert errorMessage(Expr expr);
}
