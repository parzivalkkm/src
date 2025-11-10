// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Case.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            SwitchElement, Expr

public interface Case
    extends SwitchElement
{

    public abstract Expr expr();

    public abstract Case expr(Expr expr1);

    public abstract boolean isDefault();

    public abstract long value();

    public abstract Case value(long l);
}
