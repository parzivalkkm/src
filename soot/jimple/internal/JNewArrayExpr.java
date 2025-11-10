// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNewArrayExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractNewArrayExpr

public class JNewArrayExpr extends AbstractNewArrayExpr
{

    public JNewArrayExpr(Type type, Value size)
    {
        super(type, Jimple.v().newImmediateBox(size));
    }

    public JNewArrayExpr(Type type, ValueBox box)
    {
        super(type, box);
    }

    public Object clone()
    {
        return new JNewArrayExpr(getBaseType(), Jimple.cloneIfNecessary(getSize()));
    }
}
