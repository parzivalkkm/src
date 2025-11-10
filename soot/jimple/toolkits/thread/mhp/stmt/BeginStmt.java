// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeginStmt.java

package soot.jimple.toolkits.thread.mhp.stmt;

import soot.SootMethod;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.stmt:
//            JPegStmt

public class BeginStmt extends JPegStmt
{

    public BeginStmt(String obj, String ca, UnitGraph ug, SootMethod sm)
    {
        object = obj;
        name = "begin";
        caller = ca;
        unitGraph = ug;
        sootMethod = sm;
    }
}
