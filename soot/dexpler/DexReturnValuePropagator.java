// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexReturnValuePropagator.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalCreation;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.dexpler:
//            DalvikThrowAnalysis

public class DexReturnValuePropagator extends BodyTransformer
{

    public DexReturnValuePropagator()
    {
    }

    public static DexReturnValuePropagator v()
    {
        return new DexReturnValuePropagator();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, DalvikThrowAnalysis.v(), true);
        LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(graph);
        LocalUses localUses = null;
        LocalCreation localCreation = null;
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof ReturnStmt)
            {
                ReturnStmt retStmt = (ReturnStmt)u;
                if(retStmt.getOp() instanceof Local)
                {
                    List defs = localDefs.getDefsOfAt((Local)retStmt.getOp(), retStmt);
                    if(defs.size() == 1 && (defs.get(0) instanceof AssignStmt))
                    {
                        AssignStmt assign = (AssignStmt)defs.get(0);
                        Value rightOp = assign.getRightOp();
                        Value leftOp = assign.getLeftOp();
                        if(rightOp instanceof Local)
                        {
                            if(!isRedefined((Local)rightOp, u, assign, graph))
                                retStmt.setOp(rightOp);
                        } else
                        if(rightOp instanceof Constant)
                            retStmt.setOp(rightOp);
                        else
                        if(rightOp instanceof FieldRef)
                        {
                            if(localUses == null)
                                localUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(body, localDefs);
                            if(localUses.getUsesOf(assign).size() == 1)
                            {
                                if(localCreation == null)
                                    localCreation = Scene.v().createLocalCreation(body.getLocals(), "ret");
                                Local newLocal = localCreation.newLocal(leftOp.getType());
                                assign.setLeftOp(newLocal);
                                retStmt.setOp(newLocal);
                            }
                        }
                    }
                }
            }
        } while(true);
    }

    private boolean isRedefined(Local l, Unit unitUse, AssignStmt unitDef, UnitGraph graph)
    {
        List workList = new ArrayList();
        workList.add(unitUse);
        Set doneSet = new HashSet();
        while(!workList.isEmpty()) 
        {
            Unit curStmt = (Unit)workList.remove(0);
            if(doneSet.add(curStmt))
            {
                Iterator iterator = graph.getPredsOf(curStmt).iterator();
                while(iterator.hasNext()) 
                {
                    Unit u = (Unit)iterator.next();
                    if(u != unitDef)
                    {
                        if(u instanceof DefinitionStmt)
                        {
                            DefinitionStmt defStmt = (DefinitionStmt)u;
                            if(defStmt.getLeftOp() == l)
                                return true;
                        }
                        workList.add(u);
                    }
                }
            }
        }
        return false;
    }
}
