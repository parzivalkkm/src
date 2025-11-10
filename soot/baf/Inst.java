// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Inst.java

package soot.baf;

import soot.Unit;

public interface Inst
    extends Unit
{

    public abstract int getInCount();

    public abstract int getOutCount();

    public abstract int getNetCount();

    public abstract int getInMachineCount();

    public abstract int getOutMachineCount();

    public abstract int getNetMachineCount();

    public abstract boolean containsInvokeExpr();

    public abstract boolean containsFieldRef();

    public abstract boolean containsArrayRef();

    public abstract boolean containsNewExpr();
}
