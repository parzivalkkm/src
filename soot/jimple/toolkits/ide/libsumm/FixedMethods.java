// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedMethods.java

package soot.jimple.toolkits.ide.libsumm;

import java.util.*;
import soot.*;
import soot.jimple.*;

public class FixedMethods
{

    public FixedMethods()
    {
    }

    public static boolean isFixed(InvokeExpr ie)
    {
        return (ie instanceof StaticInvokeExpr) || (ie instanceof SpecialInvokeExpr) || !clientOverwriteableOverwrites(ie.getMethod());
    }

    private static boolean clientOverwriteableOverwrites(SootMethod m)
    {
        if(clientOverwriteable(m))
            return true;
        SootClass c = m.getDeclaringClass();
        for(Iterator iterator = Scene.v().getFastHierarchy().getSubclassesOf(c).iterator(); iterator.hasNext();)
        {
            SootClass cPrime = (SootClass)iterator.next();
            SootMethod mPrime = cPrime.getMethodUnsafe(m.getSubSignature());
            if(mPrime != null && clientOverwriteable(mPrime))
                return true;
        }

        return false;
    }

    private static boolean clientOverwriteable(SootMethod m)
    {
        SootClass c = m.getDeclaringClass();
        return !c.isFinal() && !m.isFinal() && visible(m) && clientCanInstantiate(c);
    }

    private static boolean clientCanInstantiate(SootClass cPrime)
    {
        if(cPrime.isInterface())
            return true;
        for(Iterator iterator = cPrime.getMethods().iterator(); iterator.hasNext();)
        {
            SootMethod m = (SootMethod)iterator.next();
            if(m.getName().equals("<init>") && visible(m))
                return true;
        }

        return false;
    }

    private static boolean visible(SootMethod mPrime)
    {
        SootClass cPrime = mPrime.getDeclaringClass();
        return (cPrime.isPublic() || cPrime.isProtected() || !cPrime.isPrivate()) && (mPrime.isPublic() || mPrime.isProtected() || !mPrime.isPrivate());
    }

    public static final boolean ASSUME_PACKAGES_SEALED = false;
}
