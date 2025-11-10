// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitPatchingChain.java

package soot;

import java.util.*;
import soot.jimple.GotoStmt;
import soot.jimple.Jimple;
import soot.util.Chain;

// Referenced classes of package soot:
//            PatchingChain, Unit, UnitBox

public class UnitPatchingChain extends PatchingChain
{

    public UnitPatchingChain(Chain aChain)
    {
        super(aChain);
    }

    public void insertOnEdge(Collection toInsert, Unit point_src, Unit point_tgt)
    {
        if(toInsert == null)
            throw new RuntimeException("Tried to insert a null Collection into the Chain!");
        if(point_src == null && point_tgt == null)
            throw new RuntimeException("insertOnEdge failed! Both source unit and target points are null.");
        if(toInsert.isEmpty())
            return;
        Unit firstInserted;
        if(point_src == null)
            if(!$assertionsDisabled && point_tgt == null)
            {
                throw new AssertionError();
            } else
            {
                firstInserted = (Unit)toInsert.iterator().next();
                point_tgt.redirectJumpsToThisTo(firstInserted);
                innerChain.insertBefore(toInsert, point_tgt);
                return;
            }
        if(point_tgt == null)
            if(!$assertionsDisabled && point_src == null)
            {
                throw new AssertionError();
            } else
            {
                innerChain.insertAfter(toInsert, point_src);
                return;
            }
        if(getSuccOf(point_src) == point_tgt)
        {
            firstInserted = (Unit)toInsert.iterator().next();
            Iterator iterator = point_src.getUnitBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                UnitBox box = (UnitBox)iterator.next();
                if(box.getUnit() == point_tgt)
                    box.setUnit(firstInserted);
            } while(true);
            innerChain.insertAfter(toInsert, point_src);
            return;
        }
        firstInserted = (Unit)toInsert.iterator().next();
        boolean validEdgeFound = false;
        Unit originalPred = getPredOf(point_tgt);
        Unit goto_unit = point_src.getUnitBoxes().iterator();
        do
        {
            if(!goto_unit.hasNext())
                break;
            UnitBox box = (UnitBox)goto_unit.next();
            if(box.getUnit() == point_tgt)
            {
                if(point_src instanceof GotoStmt)
                {
                    box.setUnit(firstInserted);
                    innerChain.insertAfter(toInsert, point_src);
                    Unit goto_unit = Jimple.v().newGotoStmt(point_tgt);
                    if(toInsert instanceof List)
                    {
                        List l = (List)toInsert;
                        innerChain.insertAfter(goto_unit, l.get(l.size() - 1));
                    } else
                    {
                        innerChain.insertAfter(goto_unit, (Unit)toInsert.toArray()[toInsert.size() - 1]);
                    }
                    return;
                }
                box.setUnit(firstInserted);
                validEdgeFound = true;
            }
        } while(true);
        if(validEdgeFound)
        {
            innerChain.insertBefore(toInsert, point_tgt);
            if(originalPred != point_src)
            {
                if(originalPred instanceof GotoStmt)
                    return;
                goto_unit = Jimple.v().newGotoStmt(point_tgt);
                innerChain.insertBefore(Collections.singletonList(goto_unit), firstInserted);
            }
            return;
        }
        Unit succ = getSuccOf(point_src);
        if((succ instanceof GotoStmt) && ((UnitBox)succ.getUnitBoxes().get(0)).getUnit() == point_tgt)
        {
            succ.redirectJumpsToThisTo(firstInserted);
            innerChain.insertBefore(toInsert, succ);
            return;
        } else
        {
            throw new RuntimeException("insertOnEdge failed! No such edge found. The edge on which you want to insert an instrumentation is invalid.");
        }
    }

    public void insertOnEdge(List toInsert, Unit point_src, Unit point_tgt)
    {
        insertOnEdge(((Collection) (toInsert)), point_src, point_tgt);
    }

    public void insertOnEdge(Chain toInsert, Unit point_src, Unit point_tgt)
    {
        insertOnEdge(((Collection) (toInsert)), point_src, point_tgt);
    }

    public void insertOnEdge(Unit toInsert, Unit point_src, Unit point_tgt)
    {
        insertOnEdge(((Collection) (Collections.singleton(toInsert))), point_src, point_tgt);
    }

    static final boolean $assertionsDisabled = !soot/UnitPatchingChain.desiredAssertionStatus();

}
