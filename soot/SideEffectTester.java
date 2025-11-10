// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SideEffectTester.java

package soot;


// Referenced classes of package soot:
//            Unit, Value, SootMethod

public interface SideEffectTester
{

    public abstract boolean unitCanReadFrom(Unit unit, Value value);

    public abstract boolean unitCanWriteTo(Unit unit, Value value);

    public abstract void newMethod(SootMethod sootmethod);
}
