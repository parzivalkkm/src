// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BInstanceOfInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.InstSwitch;
import soot.baf.InstanceOfInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BInstanceOfInst extends AbstractInst
    implements InstanceOfInst
{

    public BInstanceOfInst(Type opType)
    {
        if(!(opType instanceof RefType) && !(opType instanceof ArrayType))
        {
            throw new RuntimeException((new StringBuilder()).append("invalid InstanceOfInst: ").append(opType).toString());
        } else
        {
            checkType = opType;
            return;
        }
    }

    public Object clone()
    {
        return new BInstanceOfInst(checkType);
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return 1;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "instanceof";
    }

    public Type getCheckType()
    {
        return checkType;
    }

    public void setCheckType(Type t)
    {
        checkType = t;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseInstanceOfInst(this);
    }

    protected Type checkType;
}
