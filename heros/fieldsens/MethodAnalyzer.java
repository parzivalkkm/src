// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAnalyzer.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFactAtStatement;

// Referenced classes of package heros.fieldsens:
//            CallEdge

public interface MethodAnalyzer
{

    public abstract void addIncomingEdge(CallEdge calledge);

    public abstract void addInitialSeed(Object obj, Object obj1);

    public abstract void addUnbalancedReturnFlow(WrappedFactAtStatement wrappedfactatstatement, Object obj);
}
