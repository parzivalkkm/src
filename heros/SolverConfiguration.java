// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SolverConfiguration.java

package heros;


public interface SolverConfiguration
{

    public abstract boolean followReturnsPastSeeds();

    public abstract boolean autoAddZero();

    public abstract int numThreads();

    public abstract boolean computeValues();

    public abstract boolean recordEdges();
}
