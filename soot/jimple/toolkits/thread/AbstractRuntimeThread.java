// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRuntimeThread.java

package soot.jimple.toolkits.thread;

import java.util.ArrayList;
import java.util.List;
import soot.SootMethod;
import soot.jimple.Stmt;

public class AbstractRuntimeThread
{

    public AbstractRuntimeThread()
    {
        startStmt = null;
        startStmtMethod = null;
        methods = new ArrayList();
        runMethods = new ArrayList();
        runsMany = false;
        runsOnce = false;
        runsOneAtATime = false;
        startStmtHasMultipleReachingObjects = false;
        startStmtMayBeRunMultipleTimes = false;
        startMethodIsReentrant = false;
        startMethodMayHappenInParallel = false;
        isMainThread = false;
    }

    public void setStartStmt(Stmt startStmt)
    {
        this.startStmt = startStmt;
    }

    public void setJoinStmt(Stmt joinStmt)
    {
        this.joinStmt = joinStmt;
    }

    public void setStartStmtMethod(SootMethod startStmtMethod)
    {
        this.startStmtMethod = startStmtMethod;
    }

    public SootMethod getStartStmtMethod()
    {
        return startStmtMethod;
    }

    public boolean containsMethod(Object method)
    {
        return methods.contains(method);
    }

    public void addMethod(Object method)
    {
        methods.add(method);
    }

    public void addRunMethod(Object method)
    {
        runMethods.add(method);
    }

    public List getRunMethods()
    {
        return runMethods;
    }

    public int methodCount()
    {
        return methods.size();
    }

    public Object getMethod(int methodNum)
    {
        return methods.get(methodNum);
    }

    public void setStartStmtHasMultipleReachingObjects()
    {
        startStmtHasMultipleReachingObjects = true;
    }

    public void setStartStmtMayBeRunMultipleTimes()
    {
        startStmtMayBeRunMultipleTimes = true;
    }

    public void setStartMethodIsReentrant()
    {
        startMethodIsReentrant = true;
    }

    public void setStartMethodMayHappenInParallel()
    {
        startMethodMayHappenInParallel = true;
    }

    public void setRunsMany()
    {
        runsMany = true;
        runsOnce = false;
        runsOneAtATime = false;
    }

    public void setRunsOnce()
    {
        runsMany = false;
        runsOnce = true;
        runsOneAtATime = false;
    }

    public void setRunsOneAtATime()
    {
        runsMany = false;
        runsOnce = false;
        runsOneAtATime = true;
    }

    public void setIsMainThread()
    {
        isMainThread = true;
    }

    public String toString()
    {
        String ret = (new StringBuilder()).append(isMainThread ? "Main Thread" : "User Thread").append(" (").append(runsMany ? "Multi,  " : runsOnce ? "Single, " : runsOneAtATime ? "At-Once," : "ERROR").toString();
        if(startStmtHasMultipleReachingObjects)
        {
            ret = (new StringBuilder()).append(ret).append("MRO,").toString();
            if(startMethodIsReentrant)
                ret = (new StringBuilder()).append(ret).append("SMR").toString();
            else
            if(startMethodMayHappenInParallel)
                ret = (new StringBuilder()).append(ret).append("MSP").toString();
            else
            if(startStmtMayBeRunMultipleTimes)
                ret = (new StringBuilder()).append(ret).append("RMT").toString();
            else
                ret = (new StringBuilder()).append(ret).append("ROT").toString();
        } else
        if(isMainThread)
            ret = (new StringBuilder()).append(ret).append("---,---").toString();
        else
            ret = (new StringBuilder()).append(ret).append("SRO,---").toString();
        ret = (new StringBuilder()).append(ret).append("): ").toString();
        if(!isMainThread)
            ret = (new StringBuilder()).append(ret).append("Started in ").append(startStmtMethod).append(" by ").append(startStmt).append("\n").toString();
        else
            ret = (new StringBuilder()).append(ret).append("\n").toString();
        if(joinStmt != null)
            ret = (new StringBuilder()).append(ret).append("                               Joined  in ").append(startStmtMethod).append(" by ").append(joinStmt).append("\n").toString();
        ret = (new StringBuilder()).append(ret).append(methods.toString()).toString();
        return ret;
    }

    Stmt startStmt;
    SootMethod startStmtMethod;
    Stmt joinStmt;
    List methods;
    List runMethods;
    boolean runsMany;
    boolean runsOnce;
    boolean runsOneAtATime;
    boolean startStmtHasMultipleReachingObjects;
    boolean startStmtMayBeRunMultipleTimes;
    boolean startMethodIsReentrant;
    boolean startMethodMayHappenInParallel;
    boolean isMainThread;
}
