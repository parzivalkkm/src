// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticFieldRef.java

package soot.jimple;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            RefSwitch, FieldRef, ConvertToBaf, JimpleToBafContext

public class StaticFieldRef
    implements FieldRef, ConvertToBaf
{

    protected StaticFieldRef(SootFieldRef fieldRef)
    {
        if(!fieldRef.isStatic())
        {
            throw new RuntimeException("wrong static-ness");
        } else
        {
            this.fieldRef = fieldRef;
            return;
        }
    }

    public Object clone()
    {
        return new StaticFieldRef(fieldRef);
    }

    public String toString()
    {
        return fieldRef.getSignature();
    }

    public void toString(UnitPrinter up)
    {
        up.fieldRef(fieldRef);
    }

    public SootFieldRef getFieldRef()
    {
        return fieldRef;
    }

    public void setFieldRef(SootFieldRef fieldRef)
    {
        this.fieldRef = fieldRef;
    }

    public SootField getField()
    {
        return fieldRef.resolve();
    }

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Type getType()
    {
        return fieldRef.type();
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseStaticFieldRef(this);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof StaticFieldRef)
            return ((StaticFieldRef)o).getField().equals(getField());
        else
            return false;
    }

    public int equivHashCode()
    {
        return getField().equivHashCode();
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newStaticGetInst(fieldRef);
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    protected SootFieldRef fieldRef;
}
