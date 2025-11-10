// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constant.java

package soot.jimple;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.Baf;

// Referenced classes of package soot.jimple:
//            ConvertToBaf, JimpleToBafContext

public abstract class Constant
    implements Value, ConvertToBaf, Immediate
{

    public Constant()
    {
    }

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newPushInst(this);
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public Object clone()
    {
        throw new RuntimeException();
    }

    public boolean equivTo(Object c)
    {
        return equals(c);
    }

    public int equivHashCode()
    {
        return hashCode();
    }

    public void toString(UnitPrinter up)
    {
        up.constant(this);
    }
}
