// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProfiledFlowFunctions.java

package heros;


// Referenced classes of package heros:
//            FlowFunctions, FlowFunction

public class ProfiledFlowFunctions
    implements FlowFunctions
{

    public ProfiledFlowFunctions(FlowFunctions delegate)
    {
        _flddelegate = delegate;
    }

    public FlowFunction getNormalFlowFunction(Object curr, Object succ)
    {
        long before = System.currentTimeMillis();
        FlowFunction ret = _flddelegate.getNormalFlowFunction(curr, succ);
        long duration = System.currentTimeMillis() - before;
        durationNormal += duration;
        return ret;
    }

    public FlowFunction getCallFlowFunction(Object callStmt, Object destinationMethod)
    {
        long before = System.currentTimeMillis();
        FlowFunction res = _flddelegate.getCallFlowFunction(callStmt, destinationMethod);
        long duration = System.currentTimeMillis() - before;
        durationCall += duration;
        return res;
    }

    public FlowFunction getReturnFlowFunction(Object callSite, Object calleeMethod, Object exitStmt, Object returnSite)
    {
        long before = System.currentTimeMillis();
        FlowFunction res = _flddelegate.getReturnFlowFunction(callSite, calleeMethod, exitStmt, returnSite);
        long duration = System.currentTimeMillis() - before;
        durationReturn += duration;
        return res;
    }

    public FlowFunction getCallToReturnFlowFunction(Object callSite, Object returnSite)
    {
        long before = System.currentTimeMillis();
        FlowFunction res = _flddelegate.getCallToReturnFlowFunction(callSite, returnSite);
        long duration = System.currentTimeMillis() - before;
        durationCallReturn += duration;
        return res;
    }

    protected final FlowFunctions _flddelegate;
    public long durationNormal;
    public long durationCall;
    public long durationReturn;
    public long durationCallReturn;
}
