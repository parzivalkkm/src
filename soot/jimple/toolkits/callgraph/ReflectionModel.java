// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionModel.java

package soot.jimple.toolkits.callgraph;

import soot.SootMethod;
import soot.jimple.Stmt;

public interface ReflectionModel
{

    public abstract void methodInvoke(SootMethod sootmethod, Stmt stmt);

    public abstract void classNewInstance(SootMethod sootmethod, Stmt stmt);

    public abstract void contructorNewInstance(SootMethod sootmethod, Stmt stmt);

    public abstract void classForName(SootMethod sootmethod, Stmt stmt);
}
