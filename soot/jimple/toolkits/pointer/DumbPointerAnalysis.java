// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumbPointerAnalysis.java

package soot.jimple.toolkits.pointer;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            FullObjectSet

public class DumbPointerAnalysis
    implements PointsToAnalysis
{

    public DumbPointerAnalysis(soot.Singletons.Global g)
    {
    }

    public static DumbPointerAnalysis v()
    {
        return G.v().soot_jimple_toolkits_pointer_DumbPointerAnalysis();
    }

    public PointsToSet reachingObjects(Local l)
    {
        Type t = l.getType();
        if(t instanceof RefType)
            return FullObjectSet.v((RefType)t);
        if(t instanceof PrimType)
            return FullObjectSet.v((PrimType)t);
        else
            return FullObjectSet.v();
    }

    public PointsToSet reachingObjects(Context c, Local l)
    {
        return reachingObjects(l);
    }

    public PointsToSet reachingObjects(SootField f)
    {
        Type t = f.getType();
        return (t instanceof RefType) ? FullObjectSet.v((RefType)t) : FullObjectSet.v();
    }

    public PointsToSet reachingObjects(PointsToSet s, SootField f)
    {
        return reachingObjects(f);
    }

    public PointsToSet reachingObjects(Local l, SootField f)
    {
        return reachingObjects(f);
    }

    public PointsToSet reachingObjects(Context c, Local l, SootField f)
    {
        return reachingObjects(f);
    }

    public PointsToSet reachingObjectsOfArrayElement(PointsToSet s)
    {
        return FullObjectSet.v();
    }
}
