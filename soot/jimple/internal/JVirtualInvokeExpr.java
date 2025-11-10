// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JVirtualInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.Jimple;
import soot.options.Options;
import soot.tagkit.SourceFileTag;

// Referenced classes of package soot.jimple.internal:
//            AbstractVirtualInvokeExpr

public class JVirtualInvokeExpr extends AbstractVirtualInvokeExpr
{

    public JVirtualInvokeExpr(Value base, SootMethodRef methodRef, List args)
    {
        super(Jimple.v().newLocalBox(base), methodRef, new ValueBox[args.size()]);
        if(!Options.v().ignore_resolution_errors())
        {
            SootClass sc = methodRef.declaringClass();
            sc.checkLevelIgnoreResolving(1);
            if(sc.isInterface())
            {
                SourceFileTag tag = (SourceFileTag)sc.getTag("SourceFileTag");
                throw new RuntimeException((new StringBuilder()).append("Trying to create virtual invoke expression for interface type (").append(sc.getName()).append(" in file ").append(tag == null ? "unknown" : tag.getAbsolutePath()).append("). Use JInterfaceInvokeExpr instead!").toString());
            }
        }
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

        return new JVirtualInvokeExpr(getBase(), methodRef, clonedArgs);
    }
}
