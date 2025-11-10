// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   INativeCallHandler.java

package soot.jimple.infoflow.nativeCallHandler;

import java.util.Set;
import soot.Value;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

public interface INativeCallHandler
{

    public abstract void initialize(InfoflowManager infoflowmanager);

    public abstract Set getTaintedValues(Stmt stmt, Abstraction abstraction, Value avalue[]);

    public abstract boolean supportsCall(Stmt stmt);

    public abstract void shutdown();
}
