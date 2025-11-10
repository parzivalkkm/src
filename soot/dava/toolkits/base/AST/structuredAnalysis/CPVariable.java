// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CPVariable.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import soot.*;
import soot.dava.DavaFlowAnalysisException;

public class CPVariable
{

    public CPVariable(SootField field)
    {
        this.field = field;
        local = null;
        if(!(field.getType() instanceof PrimType))
            throw new DavaFlowAnalysisException("Variables managed for CP should only be primitives");
        else
            return;
    }

    public CPVariable(Local local)
    {
        field = null;
        this.local = local;
        if(!(local.getType() instanceof PrimType))
            throw new DavaFlowAnalysisException("Variables managed for CP should only be primitives");
        else
            return;
    }

    public boolean containsLocal()
    {
        return local != null;
    }

    public boolean containsSootField()
    {
        return field != null;
    }

    public SootField getSootField()
    {
        if(containsSootField())
            return field;
        else
            throw new DavaFlowAnalysisException("getsootField invoked when variable is not a sootfield!!!");
    }

    public Local getLocal()
    {
        if(containsLocal())
            return local;
        else
            throw new DavaFlowAnalysisException("getLocal invoked when variable is not a local");
    }

    public boolean equals(CPVariable var)
    {
        if(containsLocal() && var.containsLocal() && getLocal().getName().equals(var.getLocal().getName()))
            return true;
        return containsSootField() && var.containsSootField() && getSootField().getName().equals(var.getSootField().getName());
    }

    public String toString()
    {
        if(containsLocal())
            return (new StringBuilder()).append("Local: ").append(getLocal().getName()).toString();
        if(containsSootField())
            return (new StringBuilder()).append("SootField: ").append(getSootField().getName()).toString();
        else
            return "UNKNOWN CONSTANT_PROPAGATION_VARIABLE";
    }

    private Local local;
    private SootField field;
}
