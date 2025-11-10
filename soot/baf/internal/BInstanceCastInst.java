// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BInstanceCastInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.InstSwitch;
import soot.baf.InstanceCastInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BInstanceCastInst extends AbstractInst
    implements InstanceCastInst
{

    public BInstanceCastInst(Type opType)
    {
        if(!(opType instanceof RefType) && !(opType instanceof ArrayType))
        {
            throw new RuntimeException((new StringBuilder()).append("invalid InstanceCastInst: ").append(opType).toString());
        } else
        {
            castType = opType;
            return;
        }
    }

    public Object clone()
    {
        return new BInstanceCastInst(castType);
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
        return "checkcast";
    }

    public Type getCastType()
    {
        return castType;
    }

    public void setCastType(Type t)
    {
        castType = t;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseInstanceCastInst(this);
    }

    protected Type castType;
}
