// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JSpecialInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractSpecialInvokeExpr, ImmediateBox

public class JSpecialInvokeExpr extends AbstractSpecialInvokeExpr
{

    public JSpecialInvokeExpr(Local base, SootMethodRef methodRef, List args)
    {
        super(Jimple.v().newLocalBox(base), methodRef, new ImmediateBox[args.size()]);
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

        return new JSpecialInvokeExpr((Local)getBase(), methodRef, clonedArgs);
    }
}
