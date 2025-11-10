// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JInvokeStmt.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JInvokeStmt extends AbstractStmt
    implements InvokeStmt
{

    public JInvokeStmt(Value c)
    {
        this(Jimple.v().newInvokeExprBox(c));
    }

    protected JInvokeStmt(ValueBox invokeExprBox)
    {
        this.invokeExprBox = invokeExprBox;
    }

    public Object clone()
    {
        return new JInvokeStmt(Jimple.cloneIfNecessary(getInvokeExpr()));
    }

    public boolean containsInvokeExpr()
    {
        return true;
    }

    public String toString()
    {
        return invokeExprBox.getValue().toString();
    }

    public void toString(UnitPrinter up)
    {
        invokeExprBox.toString(up);
    }

    public void setInvokeExpr(Value invokeExpr)
    {
        invokeExprBox.setValue(invokeExpr);
    }

    public InvokeExpr getInvokeExpr()
    {
        return (InvokeExpr)invokeExprBox.getValue();
    }

    public ValueBox getInvokeExprBox()
    {
        return invokeExprBox;
    }

    public List getUseBoxes()
    {
        List list = new ArrayList(invokeExprBox.getValue().getUseBoxes());
        list.add(invokeExprBox);
        return list;
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseInvokeStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        InvokeExpr ie = getInvokeExpr();
        context.setCurrentUnit(this);
        ((ConvertToBaf)ie).convertToBaf(context, out);
        Type returnType = ie.getMethodRef().returnType();
        if(!VoidType.v().equals(returnType))
        {
            Unit u = Baf.v().newPopInst(returnType);
            u.addAllTagsOf(this);
            out.add(u);
        }
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }

    protected final ValueBox invokeExprBox;
}
