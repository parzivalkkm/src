// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DStaticInvokeExpr.java

package soot.dava.internal.javaRep;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.grimp.Grimp;
import soot.grimp.internal.GStaticInvokeExpr;

public class DStaticInvokeExpr extends GStaticInvokeExpr
{

    public DStaticInvokeExpr(SootMethodRef methodRef, List args)
    {
        super(methodRef, args);
    }

    public void toString(UnitPrinter up)
    {
        up.type(methodRef.declaringClass().getType());
        up.literal(".");
        super.toString(up);
    }

    public Object clone()
    {
        ArrayList clonedArgs = new ArrayList(getArgCount());
        for(int i = 0; i < getArgCount(); i++)
            clonedArgs.add(i, Grimp.cloneIfNecessary(getArg(i)));

        return new DStaticInvokeExpr(methodRef, clonedArgs);
    }
}
