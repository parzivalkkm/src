// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotifiedEntryStmt.java

package soot.jimple.toolkits.thread.mhp.stmt;

import soot.SootMethod;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.stmt:
//            JPegStmt

public class NotifiedEntryStmt extends JPegStmt
{

    public NotifiedEntryStmt(String obj, String ca, SootMethod sm)
    {
        object = obj;
        name = "notified-entry";
        caller = ca;
        sootMethod = sm;
    }
}
