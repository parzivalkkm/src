// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;

public abstract class AbstractStmt extends AbstractUnit
    implements Stmt, ConvertToBaf
{

    public AbstractStmt()
    {
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newNopInst();
        out.add(u);
        u.addAllTagsOf(this);
    }

    public boolean containsInvokeExpr()
    {
        return false;
    }

    public InvokeExpr getInvokeExpr()
    {
        throw new RuntimeException("getInvokeExpr() called with no invokeExpr present!");
    }

    public ValueBox getInvokeExprBox()
    {
        throw new RuntimeException("getInvokeExprBox() called with no invokeExpr present!");
    }

    public boolean containsArrayRef()
    {
        return false;
    }

    public ArrayRef getArrayRef()
    {
        throw new RuntimeException("getArrayRef() called with no ArrayRef present!");
    }

    public ValueBox getArrayRefBox()
    {
        throw new RuntimeException("getArrayRefBox() called with no ArrayRef present!");
    }

    public boolean containsFieldRef()
    {
        return false;
    }

    public FieldRef getFieldRef()
    {
        throw new RuntimeException("getFieldRef() called with no FieldRef present!");
    }

    public ValueBox getFieldRefBox()
    {
        throw new RuntimeException("getFieldRefBox() called with no FieldRef present!");
    }
}
