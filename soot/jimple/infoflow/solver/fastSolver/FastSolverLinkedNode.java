// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastSolverLinkedNode.java

package soot.jimple.infoflow.solver.fastSolver;


public interface FastSolverLinkedNode
    extends Cloneable
{

    public abstract boolean addNeighbor(Object obj);

    public abstract int getNeighborCount();

    public abstract void setPredecessor(Object obj);

    public abstract Object getPredecessor();

    public abstract Object clone();

    public abstract Object getActiveCopy();

    public abstract int getPathLength();
}
