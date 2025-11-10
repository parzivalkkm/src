// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotifyStmt.java

package soot.jimple.toolkits.thread.mhp.stmt;

import soot.SootMethod;
import soot.Unit;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.stmt:
//            JPegStmt

public class NotifyStmt extends JPegStmt
{

    public NotifyStmt(String obj, String ca, Unit un, UnitGraph ug, SootMethod sm)
    {
        object = obj;
        name = "notify";
        caller = ca;
        unit = un;
        unitGraph = ug;
        sootMethod = sm;
    }
}
