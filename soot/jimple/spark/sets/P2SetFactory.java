// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P2SetFactory.java

package soot.jimple.spark.sets;

import soot.Type;
import soot.jimple.spark.pag.PAG;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal

public abstract class P2SetFactory
{

    public P2SetFactory()
    {
    }

    public abstract PointsToSetInternal newSet(Type type, PAG pag);
}
