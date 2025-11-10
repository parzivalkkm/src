// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Conditional.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Expr

public interface Conditional
    extends Expr
{

    public abstract Expr cond();

    public abstract Conditional cond(Expr expr);

    public abstract Expr consequent();

    public abstract Conditional consequent(Expr expr);

    public abstract Expr alternative();

    public abstract Conditional alternative(Expr expr);
}
