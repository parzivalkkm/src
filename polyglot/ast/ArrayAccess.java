// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayAccess.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Variable, Expr

public interface ArrayAccess
    extends Variable
{

    public abstract Expr array();

    public abstract ArrayAccess array(Expr expr);

    public abstract Expr index();

    public abstract ArrayAccess index(Expr expr);
}
