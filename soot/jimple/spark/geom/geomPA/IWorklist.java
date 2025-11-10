// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IWorklist.java

package soot.jimple.spark.geom.geomPA;


// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IVarAbstraction

public interface IWorklist
{

    public abstract void initialize(int i);

    public abstract boolean has_job();

    public abstract IVarAbstraction next();

    public abstract void push(IVarAbstraction ivarabstraction);

    public abstract int size();

    public abstract void clear();
}
