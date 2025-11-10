// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cast.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Expr, TypeNode

public interface Cast
    extends Expr
{

    public abstract TypeNode castType();

    public abstract Cast castType(TypeNode typenode);

    public abstract Expr expr();

    public abstract Cast expr(Expr expr1);
}
