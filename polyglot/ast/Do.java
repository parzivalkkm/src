// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Do.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Loop, Stmt, Expr

public interface Do
    extends Loop
{

    public abstract Do body(Stmt stmt);

    public abstract Do cond(Expr expr);
}
