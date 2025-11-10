// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IThreadLocalObjectsAnalysis.java

package soot.jimple.toolkits.thread;

import soot.SootMethod;
import soot.Value;

public interface IThreadLocalObjectsAnalysis
{

    public abstract boolean isObjectThreadLocal(Value value, SootMethod sootmethod);
}
