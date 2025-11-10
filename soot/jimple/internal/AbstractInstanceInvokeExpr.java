// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInstanceInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.InstanceInvokeExpr;

// Referenced classes of package soot.jimple.internal:
//            AbstractInvokeExpr

public abstract class AbstractInstanceInvokeExpr extends AbstractInvokeExpr
    implements InstanceInvokeExpr
{

    protected AbstractInstanceInvokeExpr(SootMethodRef methodRef, ValueBox baseBox, ValueBox argBoxes[])
    {
        super(methodRef, argBoxes);
        this.baseBox = baseBox;
    }

    public Value getBase()
    {
        return baseBox.getValue();
    }

    public ValueBox getBaseBox()
    {
        return baseBox;
    }

    public void setBase(Value base)
    {
        baseBox.setValue(base);
    }

    public List getUseBoxes()
    {
        List list = new ArrayList(baseBox.getValue().getUseBoxes());
        list.add(baseBox);
        if(argBoxes != null)
        {
            Collections.addAll(list, argBoxes);
            ValueBox avaluebox[] = argBoxes;
            int i = avaluebox.length;
            for(int j = 0; j < i; j++)
            {
                ValueBox element = avaluebox[j];
                list.addAll(element.getValue().getUseBoxes());
            }

        }
        return list;
    }

    protected final ValueBox baseBox;
}
