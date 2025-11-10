// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IValueProvider.java

package soot.jimple.infoflow.values;

import soot.SootMethod;
import soot.Value;
import soot.jimple.Stmt;

public interface IValueProvider
{

    public abstract Object getValue(SootMethod sootmethod, Stmt stmt, Value value, Class class1);
}
