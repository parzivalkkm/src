// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SideEffectAnalysis.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            MethodRWSet, RWSet, SiteRWSet, StmtRWSet, 
//            UnionFactory, FullObjectSet, Union

public class SideEffectAnalysis
{

    private SideEffectAnalysis(PointsToAnalysis pa, CallGraph cg, TransitiveTargets tt)
    {
        methodToNTReadSet = new HashMap();
        methodToNTWriteSet = new HashMap();
        if(G.v().Union_factory == null)
            G.v().Union_factory = new UnionFactory() {

                public Union newUnion()
                {
                    return FullObjectSet.v();
                }

                final SideEffectAnalysis this$0;

            
            {
                this.this$0 = SideEffectAnalysis.this;
                super();
            }
            }
;
        this.pa = pa;
        this.cg = cg;
        this.tt = tt;
    }

    public SideEffectAnalysis(PointsToAnalysis pa, CallGraph cg)
    {
        this(pa, cg, new TransitiveTargets(cg));
    }

    public SideEffectAnalysis(PointsToAnalysis pa, CallGraph cg, Filter filter)
    {
        this(pa, cg, new TransitiveTargets(cg, filter));
    }

    public void findNTRWSets(SootMethod method)
    {
        if(methodToNTReadSet.containsKey(method) && methodToNTWriteSet.containsKey(method))
            return;
        MethodRWSet read = null;
        MethodRWSet write = null;
        Iterator iterator = method.retrieveActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit next = (Unit)iterator.next();
            Stmt s = (Stmt)next;
            RWSet ntr = ntReadSet(method, s);
            if(ntr != null)
            {
                if(read == null)
                    read = new MethodRWSet();
                read.union(ntr);
            }
            RWSet ntw = ntWriteSet(method, s);
            if(ntw != null)
            {
                if(write == null)
                    write = new MethodRWSet();
                write.union(ntw);
            }
        } while(true);
        methodToNTReadSet.put(method, read);
        methodToNTWriteSet.put(method, write);
    }

    public RWSet nonTransitiveReadSet(SootMethod method)
    {
        findNTRWSets(method);
        return (RWSet)methodToNTReadSet.get(method);
    }

    public RWSet nonTransitiveWriteSet(SootMethod method)
    {
        findNTRWSets(method);
        return (RWSet)methodToNTWriteSet.get(method);
    }

    private RWSet ntReadSet(SootMethod method, Stmt stmt)
    {
        if(stmt instanceof AssignStmt)
            return addValue(((AssignStmt)stmt).getRightOp(), method, stmt);
        else
            return null;
    }

    public RWSet readSet(SootMethod method, Stmt stmt)
    {
        RWSet ret = null;
        Iterator targets = tt.iterator(stmt);
        do
        {
            if(!targets.hasNext())
                break;
            SootMethod target = (SootMethod)targets.next();
            if(target.isNative())
            {
                if(ret == null)
                    ret = new SiteRWSet();
                ret.setCallsNative();
            } else
            if(target.isConcrete())
            {
                RWSet ntr = nonTransitiveReadSet(target);
                if(ntr != null)
                {
                    if(ret == null)
                        ret = new SiteRWSet();
                    ret.union(ntr);
                }
            }
        } while(true);
        if(ret == null)
        {
            return ntReadSet(method, stmt);
        } else
        {
            ret.union(ntReadSet(method, stmt));
            return ret;
        }
    }

    private RWSet ntWriteSet(SootMethod method, Stmt stmt)
    {
        if(stmt instanceof AssignStmt)
            return addValue(((AssignStmt)stmt).getLeftOp(), method, stmt);
        else
            return null;
    }

    public RWSet writeSet(SootMethod method, Stmt stmt)
    {
        RWSet ret = null;
        Iterator targets = tt.iterator(stmt);
        do
        {
            if(!targets.hasNext())
                break;
            SootMethod target = (SootMethod)targets.next();
            if(target.isNative())
            {
                if(ret == null)
                    ret = new SiteRWSet();
                ret.setCallsNative();
            } else
            if(target.isConcrete())
            {
                RWSet ntw = nonTransitiveWriteSet(target);
                if(ntw != null)
                {
                    if(ret == null)
                        ret = new SiteRWSet();
                    ret.union(ntw);
                }
            }
        } while(true);
        if(ret == null)
        {
            return ntWriteSet(method, stmt);
        } else
        {
            ret.union(ntWriteSet(method, stmt));
            return ret;
        }
    }

    protected RWSet addValue(Value v, SootMethod m, Stmt s)
    {
        RWSet ret = null;
        if(v instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)v;
            soot.PointsToSet base = pa.reachingObjects((Local)ifr.getBase());
            ret = new StmtRWSet();
            ret.addFieldRef(base, ifr.getField());
        } else
        if(v instanceof StaticFieldRef)
        {
            StaticFieldRef sfr = (StaticFieldRef)v;
            ret = new StmtRWSet();
            ret.addGlobal(sfr.getField());
        } else
        if(v instanceof ArrayRef)
        {
            ArrayRef ar = (ArrayRef)v;
            soot.PointsToSet base = pa.reachingObjects((Local)ar.getBase());
            ret = new StmtRWSet();
            ret.addFieldRef(base, "ARRAY_ELEMENTS_NODE");
        }
        return ret;
    }

    public String toString()
    {
        return (new StringBuilder()).append("SideEffectAnalysis: PA=").append(pa).append(" CG=").append(cg).toString();
    }

    private final Map methodToNTReadSet;
    private final Map methodToNTWriteSet;
    private final PointsToAnalysis pa;
    private final CallGraph cg;
    private final TransitiveTargets tt;
}
