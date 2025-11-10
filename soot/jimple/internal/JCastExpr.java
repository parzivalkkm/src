// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCastExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractCastExpr

public class JCastExpr extends AbstractCastExpr
{

    public JCastExpr(Value op, Type type)
    {
        super(Jimple.v().newImmediateBox(op), type);
    }

    public JCastExpr(ValueBox op, Type type)
    {
        super(op, type);
    }

    public Object clone()
    {
        return new JCastExpr(Jimple.cloneIfNecessary(getOp()), type);
    }
}
