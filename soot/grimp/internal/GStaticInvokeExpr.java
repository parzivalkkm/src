// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GStaticInvokeExpr.java

package soot.grimp.internal;

import java.util.*;
import soot.*;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractStaticInvokeExpr;

public class GStaticInvokeExpr extends AbstractStaticInvokeExpr
{

    public GStaticInvokeExpr(SootMethodRef methodRef, List args)
    {
        super(methodRef, new ValueBox[args.size()]);
        Grimp grmp = Grimp.v();
        for(ListIterator it = args.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = grmp.newExprBox(v);
        }

    }

    public Object clone()
    {
        int count = getArgCount();
        List clonedArgs = new ArrayList(count);
        for(int i = 0; i < count; i++)
            clonedArgs.add(Grimp.cloneIfNecessary(getArg(i)));

        return new GStaticInvokeExpr(methodRef, clonedArgs);
    }
}
