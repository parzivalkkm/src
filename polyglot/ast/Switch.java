// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Switch.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            CompoundStmt, Expr

public interface Switch
    extends CompoundStmt
{

    public abstract Expr expr();

    public abstract Switch expr(Expr expr1);

    public abstract List elements();

    public abstract Switch elements(List list);
}
