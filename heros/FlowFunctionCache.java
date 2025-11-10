// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowFunctionCache.java

package heros;

import com.google.common.cache.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros:
//            FlowFunction, FlowFunctions

public class FlowFunctionCache
    implements FlowFunctions
{
    private class ReturnKey extends CallKey
    {

        public Object getExitStmt()
        {
            return exitStmt;
        }

        public Object getReturnSite()
        {
            return returnSite;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + (exitStmt != null ? exitStmt.hashCode() : 0);
            result = 31 * result + (returnSite != null ? returnSite.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj))
                return false;
            if(getClass() != obj.getClass())
                return false;
            ReturnKey other = (ReturnKey)obj;
            if(exitStmt == null)
            {
                if(other.exitStmt != null)
                    return false;
            } else
            if(!exitStmt.equals(other.exitStmt))
                return false;
            if(returnSite == null)
            {
                if(other.returnSite != null)
                    return false;
            } else
            if(!returnSite.equals(other.returnSite))
                return false;
            return true;
        }

        private final Object exitStmt;
        private final Object returnSite;
        final FlowFunctionCache this$0;

        private ReturnKey(Object callStmt, Object destinationMethod, Object exitStmt, Object returnSite)
        {
            this$0 = FlowFunctionCache.this;
            super(callStmt, destinationMethod);
            this.exitStmt = exitStmt;
            this.returnSite = returnSite;
        }

    }

    private class CallKey
    {

        public Object getCallStmt()
        {
            return callStmt;
        }

        public Object getDestinationMethod()
        {
            return destinationMethod;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (callStmt != null ? callStmt.hashCode() : 0);
            result = 31 * result + (destinationMethod != null ? destinationMethod.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            CallKey other = (CallKey)obj;
            if(callStmt == null)
            {
                if(other.callStmt != null)
                    return false;
            } else
            if(!callStmt.equals(other.callStmt))
                return false;
            if(destinationMethod == null)
            {
                if(other.destinationMethod != null)
                    return false;
            } else
            if(!destinationMethod.equals(other.destinationMethod))
                return false;
            return true;
        }

        private final Object callStmt;
        private final Object destinationMethod;
        final FlowFunctionCache this$0;

        private CallKey(Object callStmt, Object destinationMethod)
        {
            this$0 = FlowFunctionCache.this;
            super();
            this.callStmt = callStmt;
            this.destinationMethod = destinationMethod;
        }

    }

    private class NNKey
    {

        public Object getCurr()
        {
            return curr;
        }

        public Object getSucc()
        {
            return succ;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (curr != null ? curr.hashCode() : 0);
            result = 31 * result + (succ != null ? succ.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            NNKey other = (NNKey)obj;
            if(curr == null)
            {
                if(other.curr != null)
                    return false;
            } else
            if(!curr.equals(other.curr))
                return false;
            if(succ == null)
            {
                if(other.succ != null)
                    return false;
            } else
            if(!succ.equals(other.succ))
                return false;
            return true;
        }

        private final Object curr;
        private final Object succ;
        final FlowFunctionCache this$0;

        private NNKey(Object curr, Object succ)
        {
            this$0 = FlowFunctionCache.this;
            super();
            this.curr = curr;
            this.succ = succ;
        }

    }


    public FlowFunctionCache(final FlowFunctions delegate, CacheBuilder builder)
    {
        _flddelegate = delegate;
        normalCache = builder.build(new CacheLoader() {

            public FlowFunction load(NNKey key)
                throws Exception
            {
                return delegate.getNormalFlowFunction(key.getCurr(), key.getSucc());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((NNKey)obj);
            }

            final FlowFunctions val$delegate;
            final FlowFunctionCache this$0;

            
            {
                this.this$0 = FlowFunctionCache.this;
                delegate = flowfunctions;
                super();
            }
        }
);
        callCache = builder.build(new CacheLoader() {

            public FlowFunction load(CallKey key)
                throws Exception
            {
                return delegate.getCallFlowFunction(key.getCallStmt(), key.getDestinationMethod());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((CallKey)obj);
            }

            final FlowFunctions val$delegate;
            final FlowFunctionCache this$0;

            
            {
                this.this$0 = FlowFunctionCache.this;
                delegate = flowfunctions;
                super();
            }
        }
);
        returnCache = builder.build(new CacheLoader() {

            public FlowFunction load(ReturnKey key)
                throws Exception
            {
                return delegate.getReturnFlowFunction(key.getCallStmt(), key.getDestinationMethod(), key.getExitStmt(), key.getReturnSite());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((ReturnKey)obj);
            }

            final FlowFunctions val$delegate;
            final FlowFunctionCache this$0;

            
            {
                this.this$0 = FlowFunctionCache.this;
                delegate = flowfunctions;
                super();
            }
        }
);
        callToReturnCache = builder.build(new CacheLoader() {

            public FlowFunction load(NNKey key)
                throws Exception
            {
                return delegate.getCallToReturnFlowFunction(key.getCurr(), key.getSucc());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((NNKey)obj);
            }

            final FlowFunctions val$delegate;
            final FlowFunctionCache this$0;

            
            {
                this.this$0 = FlowFunctionCache.this;
                delegate = flowfunctions;
                super();
            }
        }
);
    }

    public FlowFunction getNormalFlowFunction(Object curr, Object succ)
    {
        return (FlowFunction)normalCache.getUnchecked(new NNKey(curr, succ));
    }

    public FlowFunction getCallFlowFunction(Object callStmt, Object destinationMethod)
    {
        return (FlowFunction)callCache.getUnchecked(new CallKey(callStmt, destinationMethod));
    }

    public FlowFunction getReturnFlowFunction(Object callSite, Object calleeMethod, Object exitStmt, Object returnSite)
    {
        return (FlowFunction)returnCache.getUnchecked(new ReturnKey(callSite, calleeMethod, exitStmt, returnSite));
    }

    public FlowFunction getCallToReturnFlowFunction(Object callSite, Object returnSite)
    {
        return (FlowFunction)callToReturnCache.getUnchecked(new NNKey(callSite, returnSite));
    }

    public void printStats()
    {
        logger.debug("Stats for flow-function cache:\nNormal:         {}\nCall:           {}\nReturn:         {}\nCall-to-return: {}\n", new Object[] {
            normalCache.stats(), callCache.stats(), returnCache.stats(), callToReturnCache.stats()
        });
    }

    public void invalidate()
    {
        callCache.invalidateAll();
        callToReturnCache.invalidateAll();
        normalCache.invalidateAll();
        returnCache.invalidateAll();
    }

    protected final FlowFunctions _flddelegate;
    protected final LoadingCache normalCache;
    protected final LoadingCache callCache;
    protected final LoadingCache returnCache;
    protected final LoadingCache callToReturnCache;
    private final Logger logger = LoggerFactory.getLogger(getClass());
}
