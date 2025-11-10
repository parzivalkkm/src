// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EscapeAnalysis.java

package soot;

import soot.jimple.AnyNewExpr;

// Referenced classes of package soot:
//            Context

public interface EscapeAnalysis
{

    public abstract boolean mayEscapeMethod(AnyNewExpr anynewexpr);

    public abstract boolean mayEscapeMethod(Context context, AnyNewExpr anynewexpr);

    public abstract boolean mayEscapeThread(AnyNewExpr anynewexpr);

    public abstract boolean mayEscapeThread(Context context, AnyNewExpr anynewexpr);
}
