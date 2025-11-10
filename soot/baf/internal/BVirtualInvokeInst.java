// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BVirtualInvokeInst.java

package soot.baf.internal;

import soot.SootMethodRef;
import soot.baf.InstSwitch;
import soot.baf.VirtualInvokeInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInvokeInst

public class BVirtualInvokeInst extends AbstractInvokeInst
    implements VirtualInvokeInst
{

    public BVirtualInvokeInst(SootMethodRef methodRef)
    {
        if(methodRef.isStatic())
        {
            throw new RuntimeException("wrong static-ness");
        } else
        {
            super.methodRef = methodRef;
            return;
        }
    }

    public Object clone()
    {
        return new BVirtualInvokeInst(methodRef);
    }

    public int getInMachineCount()
    {
        return super.getInMachineCount() + 1;
    }

    public int getInCount()
    {
        return super.getInCount() + 1;
    }

    public final String getName()
    {
        return "virtualinvoke";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseVirtualInvokeInst(this);
    }
}
