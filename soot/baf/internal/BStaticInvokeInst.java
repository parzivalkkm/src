// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BStaticInvokeInst.java

package soot.baf.internal;

import java.util.List;
import soot.SootMethodRef;
import soot.VoidType;
import soot.baf.InstSwitch;
import soot.baf.StaticInvokeInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInvokeInst

public class BStaticInvokeInst extends AbstractInvokeInst
    implements StaticInvokeInst
{

    public BStaticInvokeInst(SootMethodRef methodRef)
    {
        if(!methodRef.isStatic())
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
        return new BStaticInvokeInst(methodRef);
    }

    public int getInCount()
    {
        return methodRef.getParameterTypes().size();
    }

    public int getOutCount()
    {
        return (methodRef.getReturnType() instanceof VoidType) ? 0 : 1;
    }

    public String getName()
    {
        return "staticinvoke";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseStaticInvokeInst(this);
    }
}
