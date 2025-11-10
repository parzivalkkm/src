// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockEntryPointsManager.java

package soot.dotnet.members.method;

import java.util.*;
import soot.*;
import soot.jimple.*;

public class BlockEntryPointsManager
{

    public BlockEntryPointsManager()
    {
    }

    public void putBlockEntryPoint(String blockName, Unit entryUnit)
    {
        methodBlockEntryPoints.put(blockName, entryUnit);
    }

    public Unit getBlockEntryPoint(String blockName)
    {
        return (Unit)methodBlockEntryPoints.get(blockName);
    }

    public void swapGotoEntriesInJBody(Body jb)
    {
        methodBlockEntryPoints.put("RETURNLEAVE", jb.getUnits().getLast());
        Iterator iterator = jb.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            if(unit instanceof GotoStmt)
            {
                String entryPointString = (String)gotoTargetsInBody.get(((GotoStmt)unit).getTarget());
                if(entryPointString == null)
                    continue;
                Unit unitToSwap = (Unit)methodBlockEntryPoints.get(entryPointString);
                if(unitToSwap == null)
                    continue;
                ((GotoStmt)unit).setTarget(unitToSwap);
            }
            if(unit instanceof IfStmt)
            {
                String entryPointString = (String)gotoTargetsInBody.get(((IfStmt)unit).getTarget());
                if(entryPointString == null)
                    continue;
                Unit unitToSwap = (Unit)methodBlockEntryPoints.get(entryPointString);
                if(unitToSwap == null)
                    continue;
                ((IfStmt)unit).setTarget(unitToSwap);
            }
            if(unit instanceof TableSwitchStmt)
            {
                TableSwitchStmt tableSwitchStmt = (TableSwitchStmt)unit;
                List targets = tableSwitchStmt.getTargets();
                for(int i = 0; i < targets.size(); i++)
                {
                    Unit target = (Unit)targets.get(i);
                    String entryPointString = (String)gotoTargetsInBody.get(target);
                    if(entryPointString == null)
                        continue;
                    Unit unitToSwap = (Unit)methodBlockEntryPoints.get(entryPointString);
                    if(unitToSwap != null)
                        tableSwitchStmt.setTarget(i, unitToSwap);
                }

                String entryPointStringDefault = (String)gotoTargetsInBody.get(tableSwitchStmt.getDefaultTarget());
                if(entryPointStringDefault != null)
                {
                    Unit unitToSwap = (Unit)methodBlockEntryPoints.get(entryPointStringDefault);
                    if(unitToSwap != null)
                        tableSwitchStmt.setDefaultTarget(unitToSwap);
                }
            }
        } while(true);
    }

    public void swapGotoEntryUnit(Unit in, Unit out)
    {
        Iterator iterator = methodBlockEntryPoints.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry set = (java.util.Map.Entry)iterator.next();
            if(set.getValue() == out)
                set.setValue(in);
        } while(true);
    }

    private final HashMap methodBlockEntryPoints = new HashMap();
    public final HashMap gotoTargetsInBody = new HashMap();
}
