// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorExitStmt.java

package soot.jimple.toolkits.thread.mhp.stmt;

import soot.SootMethod;
import soot.Unit;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.stmt:
//            JPegStmt

public class MonitorExitStmt extends JPegStmt
{

    public MonitorExitStmt(String obj, String ca, Unit un, UnitGraph ug, SootMethod sm)
    {
        object = obj;
        name = "exit";
        caller = ca;
        unit = un;
        unitGraph = ug;
    }

    public MonitorExitStmt(String obj, String ca, UnitGraph ug, SootMethod sm)
    {
        object = obj;
        name = "exit";
        caller = ca;
        unitGraph = ug;
        sootMethod = sm;
    }
}
