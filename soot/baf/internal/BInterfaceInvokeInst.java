// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BInterfaceInvokeInst.java

package soot.baf.internal;

import java.util.List;
import soot.SootMethodRef;
import soot.UnitPrinter;
import soot.baf.InstSwitch;
import soot.baf.InterfaceInvokeInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInvokeInst

public class BInterfaceInvokeInst extends AbstractInvokeInst
    implements InterfaceInvokeInst
{

    public BInterfaceInvokeInst(SootMethodRef methodRef, int argCount)
    {
        if(methodRef.isStatic())
        {
            throw new RuntimeException("wrong static-ness");
        } else
        {
            super.methodRef = methodRef;
            this.argCount = argCount;
            return;
        }
    }

    public Object clone()
    {
        return new BInterfaceInvokeInst(methodRef, getArgCount());
    }

    public int getInCount()
    {
        return methodRef.getParameterTypes().size() + 1;
    }

    public int getInMachineCount()
    {
        return super.getInMachineCount() + 1;
    }

    public final String getName()
    {
        return "interfaceinvoke";
    }

    final String getParameters()
    {
        return (new StringBuilder()).append(super.getParameters()).append(" ").append(argCount).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        super.getParameters(up);
        up.literal(" ");
        up.literal(Integer.toString(argCount));
    }

    public int getArgCount()
    {
        return argCount;
    }

    public void setArgCount(int x)
    {
        argCount = x;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseInterfaceInvokeInst(this);
    }

    int argCount;
}
