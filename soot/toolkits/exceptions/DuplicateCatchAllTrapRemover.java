// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DuplicateCatchAllTrapRemover.java

package soot.toolkits.exceptions;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.util.Chain;

public class DuplicateCatchAllTrapRemover extends BodyTransformer
{

    public DuplicateCatchAllTrapRemover(soot.Singletons.Global g)
    {
    }

    public static DuplicateCatchAllTrapRemover v()
    {
        return G.v().soot_toolkits_exceptions_DuplicateCatchAllTrapRemover();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
label0:
        {
            Iterator t1It = b.getTraps().snapshotIterator();
            do
            {
                Trap t1;
                do
                {
                    if(!t1It.hasNext())
                        break label0;
                    t1 = (Trap)t1It.next();
                } while(!t1.getException().getName().equals(Scene.v().getBaseExceptionType().toString()));
                Iterator t2It = b.getTraps().snapshotIterator();
label1:
                do
                {
                    if(!t2It.hasNext())
                        break;
                    Trap t2 = (Trap)t2It.next();
                    if(t1 == t2 || t1.getBeginUnit() != t2.getBeginUnit() || t1.getEndUnit() != t2.getEndUnit() || !t2.getException().getName().equals(Scene.v().getBaseExceptionType().toString()))
                        continue;
                    Iterator iterator = b.getTraps().iterator();
                    Trap t3;
                    do
                    {
                        do
                        {
                            if(!iterator.hasNext())
                                continue label1;
                            t3 = (Trap)iterator.next();
                        } while(t3 == t1 || t3 == t2 || !t3.getException().getName().equals(Scene.v().getBaseExceptionType().toString()));
                        if(!trapCoversUnit(b, t3, t1.getHandlerUnit()) || t3.getHandlerUnit() != t2.getHandlerUnit())
                            continue;
                        b.getTraps().remove(t2);
                        continue label1;
                    } while(!trapCoversUnit(b, t3, t2.getHandlerUnit()) || t3.getHandlerUnit() != t1.getHandlerUnit());
                    b.getTraps().remove(t1);
                } while(true);
            } while(true);
        }
    }

    private boolean trapCoversUnit(Body b, Trap trap, Unit unit)
    {
        for(Iterator unitIt = b.getUnits().iterator(trap.getBeginUnit(), trap.getEndUnit()); unitIt.hasNext();)
        {
            Unit u = (Unit)unitIt.next();
            if(u == unit)
                return true;
        }

        return false;
    }
}
