// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JoinHandlingNodesIFDSSolver.java

package heros.solver;

import com.google.common.collect.Maps;
import heros.EdgeFunction;
import heros.IFDSTabulationProblem;
import java.util.Map;

// Referenced classes of package heros.solver:
//            IFDSSolver, JoinHandlingNode

public class JoinHandlingNodesIFDSSolver extends IFDSSolver
{
    private class CacheEntry
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (sourceKey != null ? sourceKey.hashCode() : 0);
            result = 31 * result + (targetKey != null ? targetKey.hashCode() : 0);
            result = 31 * result + (n != null ? n.hashCode() : 0);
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
            CacheEntry other = (CacheEntry)obj;
            if(sourceKey == null)
            {
                if(other.sourceKey != null)
                    return false;
            } else
            if(!sourceKey.equals(other.sourceKey))
                return false;
            if(targetKey == null)
            {
                if(other.targetKey != null)
                    return false;
            } else
            if(!targetKey.equals(other.targetKey))
                return false;
            if(n == null)
            {
                if(other.n != null)
                    return false;
            } else
            if(!n.equals(other.n))
                return false;
            return true;
        }

        private Object n;
        private JoinHandlingNode.JoinKey sourceKey;
        private JoinHandlingNode.JoinKey targetKey;
        final JoinHandlingNodesIFDSSolver this$0;

        public CacheEntry(Object n, JoinHandlingNode.JoinKey sourceKey, JoinHandlingNode.JoinKey targetKey)
        {
            this$0 = JoinHandlingNodesIFDSSolver.this;
            super();
            this.n = n;
            this.sourceKey = sourceKey;
            this.targetKey = targetKey;
        }
    }


    public JoinHandlingNodesIFDSSolver(IFDSTabulationProblem ifdsProblem)
    {
        super(ifdsProblem);
    }

    protected void propagate(JoinHandlingNode sourceVal, Object target, JoinHandlingNode targetVal, EdgeFunction f, Object relatedCallSite, boolean isUnbalancedReturn)
    {
        CacheEntry currentCacheEntry = new CacheEntry(target, sourceVal.createJoinKey(), targetVal.createJoinKey());
        boolean propagate = false;
        synchronized(this)
        {
            if(cache.containsKey(currentCacheEntry))
            {
                JoinHandlingNode existingTargetVal = (JoinHandlingNode)cache.get(currentCacheEntry);
                if(!existingTargetVal.handleJoin(targetVal))
                    propagate = true;
            } else
            {
                cache.put(currentCacheEntry, targetVal);
                propagate = true;
            }
        }
        if(propagate)
            super.propagate(sourceVal, target, targetVal, f, relatedCallSite, isUnbalancedReturn);
    }

    protected volatile void propagate(Object obj, Object obj1, Object obj2, EdgeFunction edgefunction, Object obj3, boolean flag)
    {
        propagate((JoinHandlingNode)obj, obj1, (JoinHandlingNode)obj2, edgefunction, obj3, flag);
    }

    protected final Map cache = Maps.newHashMap();
}
