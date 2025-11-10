// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JPegStmt.java

package soot.jimple.toolkits.thread.mhp.stmt;

import soot.SootMethod;
import soot.Unit;
import soot.tagkit.AbstractHost;
import soot.toolkits.graph.UnitGraph;

public abstract class JPegStmt extends AbstractHost
{

    protected JPegStmt()
    {
        unit = null;
        unitGraph = null;
        sootMethod = null;
    }

    protected JPegStmt(String obj, String na, String ca)
    {
        unit = null;
        unitGraph = null;
        sootMethod = null;
        object = obj;
        name = na;
        caller = ca;
    }

    protected JPegStmt(String obj, String na, String ca, SootMethod sm)
    {
        unit = null;
        unitGraph = null;
        sootMethod = null;
        object = obj;
        name = na;
        caller = ca;
        sootMethod = sm;
    }

    protected JPegStmt(String obj, String na, String ca, UnitGraph ug, SootMethod sm)
    {
        unit = null;
        unitGraph = null;
        sootMethod = null;
        object = obj;
        name = na;
        caller = ca;
        unitGraph = ug;
        sootMethod = sm;
    }

    protected JPegStmt(String obj, String na, String ca, Unit un, UnitGraph ug, SootMethod sm)
    {
        unit = null;
        unitGraph = null;
        sootMethod = null;
        object = obj;
        name = na;
        caller = ca;
        unit = un;
        unitGraph = ug;
        sootMethod = sm;
    }

    protected void setUnit(Unit un)
    {
        unit = un;
    }

    protected void setUnitGraph(UnitGraph ug)
    {
        unitGraph = ug;
    }

    public UnitGraph getUnitGraph()
    {
        if(!containUnitGraph())
            throw new RuntimeException("This statement does not contain UnitGraph!");
        else
            return unitGraph;
    }

    public boolean containUnitGraph()
    {
        return unitGraph != null;
    }

    public Unit getUnit()
    {
        if(!containUnit())
            throw new RuntimeException("This statement does not contain Unit!");
        else
            return unit;
    }

    public boolean containUnit()
    {
        return unit != null;
    }

    public String getObject()
    {
        return object;
    }

    protected void setObject(String ob)
    {
        object = ob;
    }

    public String getName()
    {
        return name;
    }

    protected void setName(String na)
    {
        name = na;
    }

    public String getCaller()
    {
        return caller;
    }

    protected void setCaller(String ca)
    {
        caller = ca;
    }

    public SootMethod getMethod()
    {
        return sootMethod;
    }

    public String toString()
    {
        if(sootMethod != null)
            return (new StringBuilder()).append("(").append(getObject()).append(", ").append(getName()).append(", ").append(getCaller()).append(",").append(sootMethod).append(")").toString();
        else
            return (new StringBuilder()).append("(").append(getObject()).append(", ").append(getName()).append(", ").append(getCaller()).append(")").toString();
    }

    public String testToString()
    {
        if(containUnit())
        {
            if(sootMethod != null)
                return (new StringBuilder()).append("(").append(getObject()).append(", ").append(getName()).append(", ").append(getCaller()).append(", ").append(getUnit()).append(",").append(sootMethod).append(")").toString();
            else
                return (new StringBuilder()).append("(").append(getObject()).append(", ").append(getName()).append(", ").append(getCaller()).append(", ").append(getUnit()).append(")").toString();
        } else
        {
            return (new StringBuilder()).append("(").append(getObject()).append(", ").append(getName()).append(", ").append(getCaller()).append(")").toString();
        }
    }

    protected String object;
    protected String name;
    protected String caller;
    protected Unit unit;
    protected UnitGraph unitGraph;
    protected SootMethod sootMethod;
}
