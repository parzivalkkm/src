// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CPTuple.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import soot.dava.DavaFlowAnalysisException;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            CPVariable

public class CPTuple
{

    public CPTuple clone()
    {
        if(isTop())
            return new CPTuple(sootClass, variable, true);
        if(isValueADouble())
            return new CPTuple(sootClass, variable, new Double(((Double)constant).doubleValue()));
        if(isValueAFloat())
            return new CPTuple(sootClass, variable, new Float(((Float)constant).floatValue()));
        if(isValueALong())
            return new CPTuple(sootClass, variable, new Long(((Long)constant).longValue()));
        if(isValueABoolean())
            return new CPTuple(sootClass, variable, new Boolean(((Boolean)constant).booleanValue()));
        if(isValueAInteger())
            return new CPTuple(sootClass, variable, new Integer(((Integer)constant).intValue()));
        else
            throw new RuntimeException((new StringBuilder()).append("illegal Constant Type...report to developer").append(constant).toString());
    }

    public CPTuple(String sootClass, CPVariable variable, Object constant)
    {
        TOP = new Boolean(false);
        if(!(constant instanceof Float) && !(constant instanceof Double) && !(constant instanceof Long) && !(constant instanceof Boolean) && !(constant instanceof Integer))
        {
            throw new DavaFlowAnalysisException("Third argument of VariableValuePair not an acceptable constant value...report to developer");
        } else
        {
            this.sootClass = sootClass;
            this.variable = variable;
            this.constant = constant;
            TOP = new Boolean(false);
            return;
        }
    }

    public CPTuple(String sootClass, CPVariable variable, boolean top)
    {
        TOP = new Boolean(false);
        this.sootClass = sootClass;
        this.variable = variable;
        setTop();
    }

    public boolean containsLocal()
    {
        return variable.containsLocal();
    }

    public boolean containsField()
    {
        return variable.containsSootField();
    }

    public boolean isTop()
    {
        return TOP.booleanValue();
    }

    public void setTop()
    {
        constant = null;
        TOP = new Boolean(true);
    }

    public boolean isValueADouble()
    {
        return constant instanceof Double;
    }

    public boolean isValueAFloat()
    {
        return constant instanceof Float;
    }

    public boolean isValueALong()
    {
        return constant instanceof Long;
    }

    public boolean isValueABoolean()
    {
        return constant instanceof Boolean;
    }

    public boolean isValueAInteger()
    {
        return constant instanceof Integer;
    }

    public Object getValue()
    {
        return constant;
    }

    public void setValue(Object constant)
    {
        if(!(constant instanceof Float) && !(constant instanceof Double) && !(constant instanceof Long) && !(constant instanceof Boolean) && !(constant instanceof Integer))
        {
            throw new DavaFlowAnalysisException("argument to setValue not an acceptable constant value...report to developer");
        } else
        {
            this.constant = constant;
            TOP = new Boolean(false);
            return;
        }
    }

    public String getSootClassName()
    {
        return sootClass;
    }

    public CPVariable getVariable()
    {
        return variable;
    }

    public boolean equals(Object other)
    {
        if(other instanceof CPTuple)
        {
            CPTuple var = (CPTuple)other;
            if(sootClass.equals(var.getSootClassName()) && variable.equals(var.getVariable()) && isTop() & var.isTop())
                return true;
            if(isTop() || var.isTop())
                return false;
            if(sootClass.equals(var.getSootClassName()) && variable.equals(var.getVariable()) && constant.equals(var.getValue()))
                return true;
        }
        return false;
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        if(isTop())
            b.append((new StringBuilder()).append("<").append(sootClass).append(", ").append(variable.toString()).append(", TOP>").toString());
        else
            b.append((new StringBuilder()).append("<").append(sootClass).append(", ").append(variable.toString()).append(",").append(constant.toString()).append(">").toString());
        return b.toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private String sootClass;
    private CPVariable variable;
    private Object constant;
    private Boolean TOP;
}
