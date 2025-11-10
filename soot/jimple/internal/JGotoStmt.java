// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JGotoStmt.java

package soot.jimple.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JGotoStmt extends AbstractStmt
    implements GotoStmt
{

    public JGotoStmt(Unit target)
    {
        this(Jimple.v().newStmtBox(target));
    }

    public JGotoStmt(UnitBox box)
    {
        targetBox = box;
        targetBoxes = Collections.singletonList(box);
    }

    public Object clone()
    {
        return new JGotoStmt(getTarget());
    }

    public String toString()
    {
        Unit t = getTarget();
        String target = t.branches() ? "(branch)" : t.toString();
        return (new StringBuilder()).append("goto [?= ").append(target).append("]").toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("goto ");
        targetBox.toString(up);
    }

    public Unit getTarget()
    {
        return targetBox.getUnit();
    }

    public void setTarget(Unit target)
    {
        targetBox.setUnit(target);
    }

    public UnitBox getTargetBox()
    {
        return targetBox;
    }

    public List getUnitBoxes()
    {
        return targetBoxes;
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseGotoStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Baf vaf = Baf.v();
        Unit u = vaf.newGotoInst(vaf.newPlaceholderInst(getTarget()));
        u.addAllTagsOf(this);
        out.add(u);
    }

    public boolean fallsThrough()
    {
        return false;
    }

    public boolean branches()
    {
        return true;
    }

    protected final UnitBox targetBox;
    protected final List targetBoxes;
}
