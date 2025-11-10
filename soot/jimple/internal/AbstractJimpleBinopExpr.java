// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJimpleBinopExpr.java

package soot.jimple.internal;

import soot.Value;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractBinopExpr

public abstract class AbstractJimpleBinopExpr extends AbstractBinopExpr
{

    protected AbstractJimpleBinopExpr(Value op1, Value op2)
    {
        super(Jimple.v().newArgBox(op1), Jimple.v().newArgBox(op2));
    }
}
