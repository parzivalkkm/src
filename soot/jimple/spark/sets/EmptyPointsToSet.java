// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyPointsToSet.java

package soot.jimple.spark.sets;

import java.util.Collections;
import java.util.Set;
import soot.*;
import soot.jimple.spark.pag.Node;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor

public class EmptyPointsToSet extends PointsToSetInternal
{

    public EmptyPointsToSet(soot.Singletons.Global g)
    {
        super(null);
    }

    public static EmptyPointsToSet v()
    {
        return G.v().soot_jimple_spark_sets_EmptyPointsToSet();
    }

    public EmptyPointsToSet(soot.Singletons.Global g, Type type)
    {
        super(type);
    }

    public boolean isEmpty()
    {
        return true;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        return false;
    }

    public Set possibleTypes()
    {
        return Collections.emptySet();
    }

    public boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        throw new RuntimeException("can't add into empty immutable set");
    }

    public boolean forall(P2SetVisitor v)
    {
        return false;
    }

    public boolean add(Node n)
    {
        throw new RuntimeException("can't add into empty immutable set");
    }

    public boolean contains(Node n)
    {
        return false;
    }

    public Set possibleStringConstants()
    {
        return Collections.emptySet();
    }

    public Set possibleClassConstants()
    {
        return Collections.emptySet();
    }

    public String toString()
    {
        return "{}";
    }
}
