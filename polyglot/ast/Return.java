// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Return.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Stmt, Expr

public interface Return
    extends Stmt
{

    public abstract Expr expr();

    public abstract Return expr(Expr expr1);
}
