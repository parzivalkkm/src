// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PublicAndProtectedAccessibility.java

package soot.jimple.spark.internal;

import soot.*;

// Referenced classes of package soot.jimple.spark.internal:
//            ClientAccessibilityOracle

public class PublicAndProtectedAccessibility
    implements ClientAccessibilityOracle
{

    public PublicAndProtectedAccessibility(soot.Singletons.Global g)
    {
    }

    public static PublicAndProtectedAccessibility v()
    {
        return G.v().soot_jimple_spark_internal_PublicAndProtectedAccessibility();
    }

    public boolean isAccessible(SootMethod method)
    {
        return method.isPublic() || method.isProtected();
    }

    public boolean isAccessible(SootField field)
    {
        return field.isPublic() || field.isProtected();
    }
}
