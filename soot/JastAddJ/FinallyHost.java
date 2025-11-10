// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinallyHost.java

package soot.JastAddJ;

import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Variable, Body

public interface FinallyHost
{

    public abstract boolean isDUafterFinally(Variable variable);

    public abstract boolean isDAafterFinally(Variable variable);

    public abstract void emitFinallyCode(Body body);

    public abstract Stmt label_finally_block();
}
