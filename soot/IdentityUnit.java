// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityUnit.java

package soot;


// Referenced classes of package soot:
//            Unit, Value, ValueBox

public interface IdentityUnit
    extends Unit
{

    public abstract Value getLeftOp();

    public abstract Value getRightOp();

    public abstract ValueBox getLeftOpBox();

    public abstract ValueBox getRightOpBox();
}
