// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MhpTester.java

package soot.jimple.toolkits.thread.mhp;

import java.util.List;
import soot.SootMethod;
import soot.Unit;

public interface MhpTester
{

    public abstract boolean mayHappenInParallel(SootMethod sootmethod, SootMethod sootmethod1);

    public abstract boolean mayHappenInParallel(SootMethod sootmethod, Unit unit, SootMethod sootmethod1, Unit unit1);

    public abstract void printMhpSummary();

    public abstract List getThreads();
}
