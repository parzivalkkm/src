// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Eval.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            ForInit, ForUpdate, Expr

public interface Eval
    extends ForInit, ForUpdate
{

    public abstract Expr expr();

    public abstract Eval expr(Expr expr1);
}
