// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   For.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            Loop, Expr, Stmt

public interface For
    extends Loop
{

    public abstract List inits();

    public abstract For inits(List list);

    public abstract For cond(Expr expr);

    public abstract List iters();

    public abstract For iters(List list);

    public abstract For body(Stmt stmt);
}
