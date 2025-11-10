// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeFunctionCache.java

package heros;

import com.google.common.cache.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros:
//            EdgeFunction, EdgeFunctions

public class EdgeFunctionCache
    implements EdgeFunctions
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
        final EdgeFunctionCache this$0;

        public ReturnKey(Object callSite, Object calleeMethod, Object exitStmt, Object exitNode, Object returnSite, Object retNode)
        {
            this$0 = EdgeFunctionCache.this;
            super(callSite, exitNode, calleeMethod, retNode);
            this.exitStmt = exitStmt;
            this.returnSite = returnSite;
        }
    }

    private class CallKey
    {

        public Object getCallSite()
        {
            return callSite;
        }

        public Object getD1()
        {
            return d1;
        }

        public Object getCalleeMethod()
        {
            return calleeMethod;
        }

        public Object getD2()
        {
            return d2;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (d1 != null ? d1.hashCode() : 0);
            result = 31 * result + (d2 != null ? d2.hashCode() : 0);
            result = 31 * result + (callSite != null ? callSite.hashCode() : 0);
            result = 31 * result + (calleeMethod != null ? calleeMethod.hashCode() : 0);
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
            if(d1 == null)
            {
                if(other.d1 != null)
                    return false;
            } else
            if(!d1.equals(other.d1))
                return false;
            if(d2 == null)
            {
                if(other.d2 != null)
                    return false;
            } else
            if(!d2.equals(other.d2))
                return false;
            if(callSite == null)
            {
                if(other.callSite != null)
                    return false;
            } else
            if(!callSite.equals(other.callSite))
                return false;
            if(calleeMethod == null)
            {
                if(other.calleeMethod != null)
                    return false;
            } else
            if(!calleeMethod.equals(other.calleeMethod))
                return false;
            return true;
        }

        private final Object callSite;
        private final Object calleeMethod;
        private final Object d1;
        private final Object d2;
        final EdgeFunctionCache this$0;

        public CallKey(Object callSite, Object d1, Object calleeMethod, Object d2)
        {
            this$0 = EdgeFunctionCache.this;
            super();
            this.callSite = callSite;
            this.calleeMethod = calleeMethod;
            this.d1 = d1;
            this.d2 = d2;
        }
    }

    private class NDNDKey
    {

        public Object getN1()
        {
            return n1;
        }

        public Object getD1()
        {
            return d1;
        }

        public Object getN2()
        {
            return n2;
        }

        public Object getD2()
        {
            return d2;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (d1 != null ? d1.hashCode() : 0);
            result = 31 * result + (d2 != null ? d2.hashCode() : 0);
            result = 31 * result + (n1 != null ? n1.hashCode() : 0);
            result = 31 * result + (n2 != null ? n2.hashCode() : 0);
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
            NDNDKey other = (NDNDKey)obj;
            if(d1 == null)
            {
                if(other.d1 != null)
                    return false;
            } else
            if(!d1.equals(other.d1))
                return false;
            if(d2 == null)
            {
                if(other.d2 != null)
                    return false;
            } else
            if(!d2.equals(other.d2))
                return false;
            if(n1 == null)
            {
                if(other.n1 != null)
                    return false;
            } else
            if(!n1.equals(other.n1))
                return false;
            if(n2 == null)
            {
                if(other.n2 != null)
                    return false;
            } else
            if(!n2.equals(other.n2))
                return false;
            return true;
        }

        private final Object n1;
        private final Object n2;
        private final Object d1;
        private final Object d2;
        final EdgeFunctionCache this$0;

        public NDNDKey(Object n1, Object d1, Object n2, Object d2)
        {
            this$0 = EdgeFunctionCache.this;
            super();
            this.n1 = n1;
            this.n2 = n2;
            this.d1 = d1;
            this.d2 = d2;
        }
    }


    public EdgeFunctionCache(final EdgeFunctions delegate, CacheBuilder builder)
    {
        logger = LoggerFactory.getLogger(getClass());
        _flddelegate = delegate;
        normalCache = builder.build(new CacheLoader() {

            public EdgeFunction load(NDNDKey key)
                throws Exception
            {
                return delegate.getNormalEdgeFunction(key.getN1(), key.getD1(), key.getN2(), key.getD2());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((NDNDKey)obj);
            }

            final EdgeFunctions val$delegate;
            final EdgeFunctionCache this$0;

            
            {
                this.this$0 = EdgeFunctionCache.this;
                delegate = edgefunctions;
                super();
            }
        }
);
        callCache = builder.build(new CacheLoader() {

            public EdgeFunction load(CallKey key)
                throws Exception
            {
                return delegate.getCallEdgeFunction(key.getCallSite(), key.getD1(), key.getCalleeMethod(), key.getD2());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((CallKey)obj);
            }

            final EdgeFunctions val$delegate;
            final EdgeFunctionCache this$0;

            
            {
                this.this$0 = EdgeFunctionCache.this;
                delegate = edgefunctions;
                super();
            }
        }
);
        returnCache = builder.build(new CacheLoader() {

            public EdgeFunction load(ReturnKey key)
                throws Exception
            {
                return delegate.getReturnEdgeFunction(key.getCallSite(), key.getCalleeMethod(), key.getExitStmt(), key.getD1(), key.getReturnSite(), key.getD2());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((ReturnKey)obj);
            }

            final EdgeFunctions val$delegate;
            final EdgeFunctionCache this$0;

            
            {
                this.this$0 = EdgeFunctionCache.this;
                delegate = edgefunctions;
                super();
            }
        }
);
        callToReturnCache = builder.build(new CacheLoader() {

            public EdgeFunction load(NDNDKey key)
                throws Exception
            {
                return delegate.getCallToReturnEdgeFunction(key.getN1(), key.getD1(), key.getN2(), key.getD2());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((NDNDKey)obj);
            }

            final EdgeFunctions val$delegate;
            final EdgeFunctionCache this$0;

            
            {
                this.this$0 = EdgeFunctionCache.this;
                delegate = edgefunctions;
                super();
            }
        }
);
    }

    public EdgeFunction getNormalEdgeFunction(Object curr, Object currNode, Object succ, Object succNode)
    {
        return (EdgeFunction)normalCache.getUnchecked(new NDNDKey(curr, currNode, succ, succNode));
    }

    public EdgeFunction getCallEdgeFunction(Object callStmt, Object srcNode, Object destinationMethod, Object destNode)
    {
        return (EdgeFunction)callCache.getUnchecked(new CallKey(callStmt, srcNode, destinationMethod, destNode));
    }

    public EdgeFunction getReturnEdgeFunction(Object callSite, Object calleeMethod, Object exitStmt, Object exitNode, Object returnSite, Object retNode)
    {
        return (EdgeFunction)returnCache.getUnchecked(new ReturnKey(callSite, calleeMethod, exitStmt, exitNode, returnSite, retNode));
    }

    public EdgeFunction getCallToReturnEdgeFunction(Object callSite, Object callNode, Object returnSite, Object returnSideNode)
    {
        return (EdgeFunction)callToReturnCache.getUnchecked(new NDNDKey(callSite, callNode, returnSite, returnSideNode));
    }

    public void printStats()
    {
        logger.debug("Stats for edge-function cache:\nNormal:         {}\nCall:           {}\nReturn:         {}\nCall-to-return: {}\n", new Object[] {
            normalCache.stats(), callCache.stats(), returnCache.stats(), callToReturnCache.stats()
        });
    }

    protected final EdgeFunctions _flddelegate;
    protected final LoadingCache normalCache;
    protected final LoadingCache callCache;
    protected final LoadingCache returnCache;
    protected final LoadingCache callToReturnCache;
    Logger logger;
}
