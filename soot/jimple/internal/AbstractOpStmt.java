// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractOpStmt.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public abstract class AbstractOpStmt extends AbstractStmt
{

    protected AbstractOpStmt(ValueBox opBox)
    {
        this.opBox = opBox;
    }

    public final Value getOp()
    {
        return opBox.getValue();
    }

    public final void setOp(Value op)
    {
        opBox.setValue(op);
    }

    public final ValueBox getOpBox()
    {
        return opBox;
    }

    public final List getUseBoxes()
    {
        List list = new ArrayList(opBox.getValue().getUseBoxes());
        list.add(opBox);
        return list;
    }

    protected final ValueBox opBox;
}
