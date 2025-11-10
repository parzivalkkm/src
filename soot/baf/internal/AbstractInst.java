// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInst.java

package soot.baf.internal;

import soot.AbstractUnit;
import soot.UnitPrinter;
import soot.baf.Inst;

public abstract class AbstractInst extends AbstractUnit
    implements Inst
{

    public AbstractInst()
    {
    }

    public abstract String getName();

    public Object clone()
    {
        throw new RuntimeException((new StringBuilder()).append("undefined clone for: ").append(toString()).toString());
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(getParameters()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal(getName());
        getParameters(up);
    }

    public int getInCount()
    {
        throw new RuntimeException((new StringBuilder()).append("undefined ").append(toString()).append("!").toString());
    }

    public int getOutCount()
    {
        throw new RuntimeException((new StringBuilder()).append("undefined ").append(toString()).append("!").toString());
    }

    public int getNetCount()
    {
        return getOutCount() - getInCount();
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }

    public int getInMachineCount()
    {
        throw new RuntimeException((new StringBuilder()).append("undefined").append(toString()).append("!").toString());
    }

    public int getOutMachineCount()
    {
        throw new RuntimeException((new StringBuilder()).append("undefined").append(toString()).append("!").toString());
    }

    public int getNetMachineCount()
    {
        return getOutMachineCount() - getInMachineCount();
    }

    String getParameters()
    {
        return "";
    }

    protected void getParameters(UnitPrinter unitprinter)
    {
    }

    public boolean containsInvokeExpr()
    {
        return false;
    }

    public boolean containsArrayRef()
    {
        return false;
    }

    public boolean containsFieldRef()
    {
        return false;
    }

    public boolean containsNewExpr()
    {
        return false;
    }
}
