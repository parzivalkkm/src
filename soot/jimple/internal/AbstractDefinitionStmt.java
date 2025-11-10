// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDefinitionStmt.java

package soot.jimple.internal;

import java.util.*;
import soot.Value;
import soot.ValueBox;
import soot.jimple.DefinitionStmt;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public abstract class AbstractDefinitionStmt extends AbstractStmt
    implements DefinitionStmt
{

    protected AbstractDefinitionStmt(ValueBox leftBox, ValueBox rightBox)
    {
        this.leftBox = leftBox;
        this.rightBox = rightBox;
    }

    public final Value getLeftOp()
    {
        return leftBox.getValue();
    }

    public final Value getRightOp()
    {
        return rightBox.getValue();
    }

    public final ValueBox getLeftOpBox()
    {
        return leftBox;
    }

    public final ValueBox getRightOpBox()
    {
        return rightBox;
    }

    public final List getDefBoxes()
    {
        return Collections.singletonList(leftBox);
    }

    public List getUseBoxes()
    {
        List list = new ArrayList();
        list.addAll(getLeftOp().getUseBoxes());
        list.add(rightBox);
        list.addAll(getRightOp().getUseBoxes());
        return list;
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }

    protected final ValueBox leftBox;
    protected final ValueBox rightBox;
}
