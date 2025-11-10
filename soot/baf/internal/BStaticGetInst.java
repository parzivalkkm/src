// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BStaticGetInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.InstSwitch;
import soot.baf.StaticGetInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BStaticGetInst extends AbstractInst
    implements StaticGetInst
{

    public BStaticGetInst(SootFieldRef fieldRef)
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
        return new BStaticGetInst(fieldRef);
    }

    public int getInCount()
    {
        return 0;
    }

    public int getInMachineCount()
    {
        return 0;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return AbstractJasminClass.sizeOfType(fieldRef.type());
    }

    public final String getName()
    {
        return "staticget";
    }

    final String getParameters()
    {
        return (new StringBuilder()).append(" ").append(fieldRef.getSignature()).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        up.fieldRef(fieldRef);
    }

    public SootFieldRef getFieldRef()
    {
        return fieldRef;
    }

    public SootField getField()
    {
        return fieldRef.resolve();
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseStaticGetInst(this);
    }

    public boolean containsFieldRef()
    {
        return true;
    }

    SootFieldRef fieldRef;
}
