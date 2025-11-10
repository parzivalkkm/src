// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PASideEffectTester.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            RWSet, SideEffectAnalysis, UnionFactory, FullObjectSet, 
//            Union

public class PASideEffectTester
    implements SideEffectTester
{

    public PASideEffectTester()
    {
        if(G.v().Union_factory == null)
            G.v().Union_factory = new UnionFactory() {

                public Union newUnion()
                {
                    return FullObjectSet.v();
                }

                final PASideEffectTester this$0;

            
            {
                this.this$0 = PASideEffectTester.this;
                super();
            }
            }
;
    }

    public void newMethod(SootMethod m)
    {
        unitToRead = new HashMap();
        unitToWrite = new HashMap();
        localToReachingObjects = new HashMap();
        currentMethod = m;
        sea.findNTRWSets(m);
    }

    protected RWSet readSet(Unit u)
    {
        RWSet ret = (RWSet)unitToRead.get(u);
        if(ret == null)
            unitToRead.put(u, ret = sea.readSet(currentMethod, (Stmt)u));
        return ret;
    }

    protected RWSet writeSet(Unit u)
    {
        RWSet ret = (RWSet)unitToWrite.get(u);
        if(ret == null)
            unitToWrite.put(u, ret = sea.writeSet(currentMethod, (Stmt)u));
        return ret;
    }

    protected PointsToSet reachingObjects(Local l)
    {
        PointsToSet ret = (PointsToSet)localToReachingObjects.get(l);
        if(ret == null)
            localToReachingObjects.put(l, ret = pa.reachingObjects(l));
        return ret;
    }

    public boolean unitCanReadFrom(Unit u, Value v)
    {
        return valueTouchesRWSet(readSet(u), v, u.getUseBoxes());
    }

    public boolean unitCanWriteTo(Unit u, Value v)
    {
        return valueTouchesRWSet(writeSet(u), v, u.getDefBoxes());
    }

    protected boolean valueTouchesRWSet(RWSet s, Value v, List boxes)
    {
        for(Iterator iterator = v.getUseBoxes().iterator(); iterator.hasNext();)
        {
            ValueBox use = (ValueBox)iterator.next();
            if(valueTouchesRWSet(s, use.getValue(), boxes))
                return true;
        }

        if(v instanceof Constant)
            return false;
        if(v instanceof Expr)
            throw new RuntimeException("can't deal with expr");
        for(Iterator iterator1 = boxes.iterator(); iterator1.hasNext();)
        {
            ValueBox box = (ValueBox)iterator1.next();
            if(box.getValue().equivTo(v))
                return true;
        }

        if(v instanceof Local)
            return false;
        if(v instanceof InstanceFieldRef)
        {
            if(s == null)
                return false;
            InstanceFieldRef ifr = (InstanceFieldRef)v;
            PointsToSet o1 = s.getBaseForField(ifr.getField());
            if(o1 == null)
                return false;
            PointsToSet o2 = reachingObjects((Local)ifr.getBase());
            if(o2 == null)
                return false;
            else
                return o1.hasNonEmptyIntersection(o2);
        }
        if(v instanceof ArrayRef)
        {
            if(s == null)
                return false;
            PointsToSet o1 = s.getBaseForField("ARRAY_ELEMENTS_NODE");
            if(o1 == null)
                return false;
            ArrayRef ar = (ArrayRef)v;
            PointsToSet o2 = reachingObjects((Local)ar.getBase());
            if(o2 == null)
                return false;
            else
                return o1.hasNonEmptyIntersection(o2);
        }
        if(v instanceof StaticFieldRef)
        {
            if(s == null)
            {
                return false;
            } else
            {
                StaticFieldRef sfr = (StaticFieldRef)v;
                return s.getGlobals().contains(sfr.getField());
            }
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Forgot to handle value ").append(v).toString());
        }
    }

    private final PointsToAnalysis pa = Scene.v().getPointsToAnalysis();
    private final SideEffectAnalysis sea = Scene.v().getSideEffectAnalysis();
    private HashMap unitToRead;
    private HashMap unitToWrite;
    private HashMap localToReachingObjects;
    private SootMethod currentMethod;
}
