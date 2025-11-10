// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PathTrackingIFDSSolver.java

package heros.solver;

import com.google.common.collect.Maps;
import heros.EdgeFunction;
import heros.IFDSTabulationProblem;
import java.util.Map;

// Referenced classes of package heros.solver:
//            IFDSSolver, LinkedNode

/**
 * @deprecated Class PathTrackingIFDSSolver is deprecated
 */

public class PathTrackingIFDSSolver extends IFDSSolver
{
    private class CacheEntry
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (sourceVal != null ? sourceVal.hashCode() : 0);
            result = 31 * result + (targetVal != null ? targetVal.hashCode() : 0);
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
            if(sourceVal == null)
            {
                if(other.sourceVal != null)
                    return false;
            } else
            if(!sourceVal.equals(other.sourceVal))
                return false;
            if(targetVal == null)
            {
                if(other.targetVal != null)
                    return false;
            } else
            if(!targetVal.equals(other.targetVal))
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
        private LinkedNode sourceVal;
        private LinkedNode targetVal;
        final PathTrackingIFDSSolver this$0;

        public CacheEntry(Object n, LinkedNode sourceVal, LinkedNode targetVal)
        {
            this$0 = PathTrackingIFDSSolver.this;
            super();
            this.n = n;
            this.sourceVal = sourceVal;
            this.targetVal = targetVal;
        }
    }


    public PathTrackingIFDSSolver(IFDSTabulationProblem ifdsProblem)
    {
        super(ifdsProblem);
    }

    protected void propagate(LinkedNode sourceVal, Object target, LinkedNode targetVal, EdgeFunction f, Object relatedCallSite, boolean isUnbalancedReturn)
    {
        CacheEntry currentCacheEntry = new CacheEntry(target, sourceVal, targetVal);
        boolean propagate = false;
        synchronized(this)
        {
            if(cache.containsKey(currentCacheEntry))
            {
                LinkedNode existingTargetVal = (LinkedNode)cache.get(currentCacheEntry);
                if(existingTargetVal != targetVal)
                    existingTargetVal.addNeighbor(targetVal);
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
        propagate((LinkedNode)obj, obj1, (LinkedNode)obj2, edgefunction, obj3, flag);
    }

    protected final Map cache = Maps.newHashMap();
}
