// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISolverTerminationReason.java

package soot.jimple.infoflow.memory;


public interface ISolverTerminationReason
{

    public abstract ISolverTerminationReason combine(ISolverTerminationReason isolverterminationreason);
}
