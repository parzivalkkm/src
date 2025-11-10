// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowDroidMemoryManager.java

package soot.jimple.infoflow.data;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Unit;
import soot.jimple.*;
import soot.jimple.infoflow.solver.memory.IMemoryManager;

// Referenced classes of package soot.jimple.infoflow.data:
//            AccessPath, Abstraction

public class FlowDroidMemoryManager
    implements IMemoryManager
{
    public static final class PathDataErasureMode extends Enum
    {

        public static PathDataErasureMode[] values()
        {
            return (PathDataErasureMode[])$VALUES.clone();
        }

        public static PathDataErasureMode valueOf(String name)
        {
            return (PathDataErasureMode)Enum.valueOf(soot/jimple/infoflow/data/FlowDroidMemoryManager$PathDataErasureMode, name);
        }

        public static final PathDataErasureMode EraseNothing;
        public static final PathDataErasureMode KeepOnlyContextData;
        public static final PathDataErasureMode EraseAll;
        private static final PathDataErasureMode $VALUES[];

        static 
        {
            EraseNothing = new PathDataErasureMode("EraseNothing", 0);
            KeepOnlyContextData = new PathDataErasureMode("KeepOnlyContextData", 1);
            EraseAll = new PathDataErasureMode("EraseAll", 2);
            $VALUES = (new PathDataErasureMode[] {
                EraseNothing, KeepOnlyContextData, EraseAll
            });
        }

        private PathDataErasureMode(String s, int i)
        {
            super(s, i);
        }
    }

    private static class AbstractionCacheKey
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * abs.hashCode();
            result = 31 * result + (abs.getPredecessor() != null ? abs.getPredecessor().hashCode() : 0);
            result = 31 * result + (abs.getCurrentStmt() != null ? abs.getCurrentStmt().hashCode() : 0);
            result = 31 * result + (abs.getCorrespondingCallSite() != null ? abs.getCorrespondingCallSite().hashCode() : 0);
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
            AbstractionCacheKey other = (AbstractionCacheKey)obj;
            if(!abs.equals(other.abs))
                return false;
            if(abs.getPredecessor() != other.abs.getPredecessor())
                return false;
            if(abs.getCurrentStmt() != other.abs.getCurrentStmt())
                return false;
            return abs.getCorrespondingCallSite() == other.abs.getCorrespondingCallSite();
        }

        private final Abstraction abs;

        public AbstractionCacheKey(Abstraction abs)
        {
            this.abs = abs;
        }
    }


    public FlowDroidMemoryManager()
    {
        this(false, PathDataErasureMode.EraseNothing);
    }

    public FlowDroidMemoryManager(boolean tracingEnabled, PathDataErasureMode erasePathData)
    {
        logger = LoggerFactory.getLogger(getClass());
        apCache = new ConcurrentHashMap();
        absCache = new ConcurrentHashMap();
        reuseCounter = new AtomicInteger();
        useAbstractionCache = false;
        this.tracingEnabled = tracingEnabled;
        this.erasePathData = erasePathData;
        logger.info("Initializing FlowDroid memory manager...");
        if(this.tracingEnabled)
            logger.info("FDMM: Tracing enabled. This may negatively affect performance.");
        if(this.erasePathData != PathDataErasureMode.EraseNothing)
            logger.info("FDMM: Path data erasure enabled");
    }

    private AccessPath getCachedAccessPath(AccessPath ap)
    {
        AccessPath oldAP = (AccessPath)apCache.putIfAbsent(ap, ap);
        if(oldAP == null)
            return ap;
        if(tracingEnabled && oldAP != ap)
            reuseCounter.incrementAndGet();
        return oldAP;
    }

    private Abstraction getCachedAbstraction(Abstraction abs)
    {
        Abstraction oldAbs = (Abstraction)absCache.putIfAbsent(new AbstractionCacheKey(abs), abs);
        if(oldAbs != null && oldAbs != abs && tracingEnabled)
            reuseCounter.incrementAndGet();
        return oldAbs;
    }

    public int getReuseCount()
    {
        return reuseCounter.get();
    }

    public Abstraction handleMemoryObject(Abstraction obj)
    {
        return obj;
    }

    public Abstraction handleGeneratedMemoryObject(Abstraction input, Abstraction output)
    {
        if(input == output)
            return output;
        if(input.equals(output) && (output.getCurrentStmt() == null || input.getCurrentStmt() == output.getCurrentStmt()))
            return input;
        AccessPath newAP = getCachedAccessPath(output.getAccessPath());
        output.setAccessPath(newAP);
        if(erasePathData != PathDataErasureMode.EraseNothing)
        {
            Abstraction predPred;
            for(Abstraction curAbs = output.getPredecessor(); curAbs != null && curAbs.getNeighbors() == null; curAbs = predPred)
            {
                predPred = curAbs.getPredecessor();
                if(predPred != null && predPred.equals(output))
                    output = predPred;
            }

        }
        erasePathData(output);
        if(useAbstractionCache)
        {
            Abstraction cachedAbs = getCachedAbstraction(output);
            if(cachedAbs != null)
                return cachedAbs;
        }
        return output;
    }

    protected void erasePathData(Abstraction output)
    {
        if(erasePathData != PathDataErasureMode.EraseNothing)
            if(erasePathData == PathDataErasureMode.EraseAll)
            {
                output.setCurrentStmt(null);
                output.setCorrespondingCallSite(null);
            } else
            if(erasePathData == PathDataErasureMode.KeepOnlyContextData && output.getCorrespondingCallSite() == output.getCurrentStmt())
            {
                output.setCurrentStmt(null);
                output.setCorrespondingCallSite(null);
            } else
            if(erasePathData == PathDataErasureMode.KeepOnlyContextData && output.getCorrespondingCallSite() == null && output.getCurrentStmt() != null && output.getCorrespondingCallSite() == null && output.getCurrentStmt() != null && !output.getCurrentStmt().containsInvokeExpr() && !(output.getCurrentStmt() instanceof ReturnStmt) && !(output.getCurrentStmt() instanceof ReturnVoidStmt))
            {
                output.setCurrentStmt(null);
                output.setCorrespondingCallSite(null);
            }
    }

    public void setUseAbstractionCache(boolean useAbstractionCache)
    {
        this.useAbstractionCache = useAbstractionCache;
    }

    public boolean isEssentialJoinPoint(Abstraction abs, Unit relatedCallSite)
    {
        return relatedCallSite != null && erasePathData != PathDataErasureMode.EraseAll;
    }

    public volatile boolean isEssentialJoinPoint(Object obj, Object obj1)
    {
        return isEssentialJoinPoint((Abstraction)obj, (Unit)obj1);
    }

    public volatile Object handleGeneratedMemoryObject(Object obj, Object obj1)
    {
        return handleGeneratedMemoryObject((Abstraction)obj, (Abstraction)obj1);
    }

    public volatile Object handleMemoryObject(Object obj)
    {
        return handleMemoryObject((Abstraction)obj);
    }

    private final Logger logger;
    private ConcurrentMap apCache;
    private ConcurrentHashMap absCache;
    private AtomicInteger reuseCounter;
    private final boolean tracingEnabled;
    private final PathDataErasureMode erasePathData;
    private boolean useAbstractionCache;
}
