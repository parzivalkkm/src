// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZeroedFlowFunctions.java

package heros;

import java.util.*;

// Referenced classes of package heros:
//            FlowFunctions, FlowFunction

public class ZeroedFlowFunctions
    implements FlowFunctions
{
    protected class ZeroedFlowFunction
        implements FlowFunction
    {

        public Set computeTargets(Object source)
        {
            if(source == zeroValue)
            {
                HashSet res = new LinkedHashSet(del.computeTargets(source));
                res.add(zeroValue);
                return res;
            } else
            {
                return del.computeTargets(source);
            }
        }

        protected FlowFunction del;
        final ZeroedFlowFunctions this$0;

        private ZeroedFlowFunction(FlowFunction del)
        {
            this.this$0 = ZeroedFlowFunctions.this;
            super();
            this.del = del;
        }

    }


    public ZeroedFlowFunctions(FlowFunctions delegate, Object zeroValue)
    {
        _flddelegate = delegate;
        this.zeroValue = zeroValue;
    }

    public FlowFunction getNormalFlowFunction(Object curr, Object succ)
    {
        return new ZeroedFlowFunction(_flddelegate.getNormalFlowFunction(curr, succ));
    }

    public FlowFunction getCallFlowFunction(Object callStmt, Object destinationMethod)
    {
        return new ZeroedFlowFunction(_flddelegate.getCallFlowFunction(callStmt, destinationMethod));
    }

    public FlowFunction getReturnFlowFunction(Object callSite, Object calleeMethod, Object exitStmt, Object returnSite)
    {
        return new ZeroedFlowFunction(_flddelegate.getReturnFlowFunction(callSite, calleeMethod, exitStmt, returnSite));
    }

    public FlowFunction getCallToReturnFlowFunction(Object callSite, Object returnSite)
    {
        return new ZeroedFlowFunction(_flddelegate.getCallToReturnFlowFunction(callSite, returnSite));
    }

    protected final FlowFunctions _flddelegate;
    protected final Object zeroValue;
}
