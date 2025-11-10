// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JStaticInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractStaticInvokeExpr

public class JStaticInvokeExpr extends AbstractStaticInvokeExpr
{

    public JStaticInvokeExpr(SootMethodRef methodRef, List args)
    {
        super(methodRef, new ValueBox[args.size()]);
        Jimple jimp = Jimple.v();
        for(ListIterator it = args.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = jimp.newImmediateBox(v);
        }

    }

    public Object clone()
    {
        int count = getArgCount();
        List clonedArgs = new ArrayList(count);
        for(int i = 0; i < count; i++)
            clonedArgs.add(Jimple.cloneIfNecessary(getArg(i)));

        return new JStaticInvokeExpr(methodRef, clonedArgs);
    }
}
