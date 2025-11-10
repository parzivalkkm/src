// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompleteAccessibility.java

package soot.jimple.spark.internal;

import soot.*;

// Referenced classes of package soot.jimple.spark.internal:
//            ClientAccessibilityOracle

public class CompleteAccessibility
    implements ClientAccessibilityOracle
{

    public CompleteAccessibility(soot.Singletons.Global g)
    {
    }

    public static CompleteAccessibility v()
    {
        return G.v().soot_jimple_spark_internal_CompleteAccessibility();
    }

    public boolean isAccessible(SootMethod method)
    {
        return true;
    }

    public boolean isAccessible(SootField field)
    {
        return true;
    }
}
