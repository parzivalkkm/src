// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapTransformer.java

package soot.toolkits.exceptions;

import java.util.*;
import soot.*;
import soot.jimple.EnterMonitorStmt;
import soot.jimple.ExitMonitorStmt;
import soot.toolkits.graph.UnitGraph;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

public abstract class TrapTransformer extends BodyTransformer
{

    public TrapTransformer()
    {
    }

    public Set getUnitsWithMonitor(UnitGraph ug)
    {
        MultiMap unitMonitors = new HashMultiMap();
        List workList = new ArrayList();
        Set doneSet = new HashSet();
        Unit head;
        for(Iterator iterator = ug.getHeads().iterator(); iterator.hasNext(); workList.add(head))
            head = (Unit)iterator.next();

        do
        {
            if(workList.isEmpty())
                break;
            Unit curUnit = (Unit)workList.remove(0);
            boolean hasChanged = false;
            Value exitValue = null;
            if(curUnit instanceof EnterMonitorStmt)
            {
                EnterMonitorStmt ems = (EnterMonitorStmt)curUnit;
                hasChanged = unitMonitors.put(curUnit, ems.getOp());
            } else
            if(curUnit instanceof ExitMonitorStmt)
            {
                ExitMonitorStmt ems = (ExitMonitorStmt)curUnit;
                exitValue = ems.getOp();
            }
            for(Iterator iterator1 = ug.getPredsOf(curUnit).iterator(); iterator1.hasNext();)
            {
                Unit pred = (Unit)iterator1.next();
                Iterator iterator2 = unitMonitors.get(pred).iterator();
                while(iterator2.hasNext()) 
                {
                    Value v = (Value)iterator2.next();
                    if(v != exitValue && unitMonitors.put(curUnit, v))
                        hasChanged = true;
                }
            }

            if(doneSet.add(curUnit) || hasChanged)
                workList.addAll(ug.getSuccsOf(curUnit));
        } while(true);
        return unitMonitors.keySet();
    }
}
