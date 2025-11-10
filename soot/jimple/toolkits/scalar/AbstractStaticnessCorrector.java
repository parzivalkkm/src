// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStaticnessCorrector.java

package soot.jimple.toolkits.scalar;

import soot.*;

public abstract class AbstractStaticnessCorrector extends BodyTransformer
{

    public AbstractStaticnessCorrector()
    {
    }

    protected static boolean isClassLoaded(SootClass sc)
    {
        return sc.resolvingLevel() >= 2;
    }

    protected static boolean isTypeLoaded(Type tp)
    {
        if(tp instanceof RefType)
        {
            RefType rt = (RefType)tp;
            if(rt.hasSootClass())
                return isClassLoaded(rt.getSootClass());
        }
        return false;
    }
}
