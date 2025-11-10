// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbExpr.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Expr, Ambiguous

public interface AmbExpr
    extends Expr, Ambiguous
{

    public abstract String name();

    public abstract AmbExpr name(String s);
}
