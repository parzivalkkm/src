// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DNewInvokeExpr.java

package soot.dava.internal.javaRep;

import java.util.ArrayList;
import java.util.List;
import soot.RefType;
import soot.SootMethodRef;
import soot.grimp.Grimp;
import soot.grimp.internal.GNewInvokeExpr;

public class DNewInvokeExpr extends GNewInvokeExpr
{

    public DNewInvokeExpr(RefType type, SootMethodRef methodRef, List args)
    {
        super(type, methodRef, args);
    }

    public Object clone()
    {
        ArrayList clonedArgs = new ArrayList(getArgCount());
        for(int i = 0; i < getArgCount(); i++)
            clonedArgs.add(i, Grimp.cloneIfNecessary(getArg(i)));

        return new DNewInvokeExpr((RefType)getType(), methodRef, clonedArgs);
    }
}
