// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowFunctions.java

package heros;


// Referenced classes of package heros:
//            FlowFunction

public interface FlowFunctions
{

    public abstract FlowFunction getNormalFlowFunction(Object obj, Object obj1);

    public abstract FlowFunction getCallFlowFunction(Object obj, Object obj1);

    public abstract FlowFunction getReturnFlowFunction(Object obj, Object obj1, Object obj2, Object obj3);

    public abstract FlowFunction getCallToReturnFlowFunction(Object obj, Object obj1);
}
