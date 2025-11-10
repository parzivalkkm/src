// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GarbageCollectionTrigger.java

package soot.jimple.infoflow.solver.gcSolver;


public final class GarbageCollectionTrigger extends Enum
{

    public static GarbageCollectionTrigger[] values()
    {
        return (GarbageCollectionTrigger[])$VALUES.clone();
    }

    public static GarbageCollectionTrigger valueOf(String name)
    {
        return (GarbageCollectionTrigger)Enum.valueOf(soot/jimple/infoflow/solver/gcSolver/GarbageCollectionTrigger, name);
    }

    private GarbageCollectionTrigger(String s, int i)
    {
        super(s, i);
    }

    public static final GarbageCollectionTrigger Immediate;
    public static final GarbageCollectionTrigger MethodThreshold;
    public static final GarbageCollectionTrigger EdgeThreshold;
    public static final GarbageCollectionTrigger Never;
    private static final GarbageCollectionTrigger $VALUES[];

    static 
    {
        Immediate = new GarbageCollectionTrigger("Immediate", 0);
        MethodThreshold = new GarbageCollectionTrigger("MethodThreshold", 1);
        EdgeThreshold = new GarbageCollectionTrigger("EdgeThreshold", 2);
        Never = new GarbageCollectionTrigger("Never", 3);
        $VALUES = (new GarbageCollectionTrigger[] {
            Immediate, MethodThreshold, EdgeThreshold, Never
        });
    }
}
