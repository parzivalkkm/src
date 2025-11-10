// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInvokeInst.java

package soot.baf.internal;

import java.util.Iterator;
import java.util.List;
import soot.*;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class AbstractInvokeInst extends AbstractInst
{

    public AbstractInvokeInst()
    {
    }

    public SootMethodRef getMethodRef()
    {
        return methodRef;
    }

    public SootMethod getMethod()
    {
        return methodRef.resolve();
    }

    public Type getType()
    {
        return methodRef.getReturnType();
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(getParameters()).toString();
    }

    public abstract String getName();

    String getParameters()
    {
        return (new StringBuilder()).append(" ").append(methodRef.getSignature()).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        up.methodRef(methodRef);
    }

    public int getInCount()
    {
        return getMethodRef().getParameterTypes().size();
    }

    public int getOutCount()
    {
        return (getMethodRef().getReturnType() instanceof VoidType) ? 0 : 1;
    }

    public int getInMachineCount()
    {
        int count = 0;
        for(Iterator iterator = getMethodRef().getParameterTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            count += AbstractJasminClass.sizeOfType(t);
        }

        return count;
    }

    public int getOutMachineCount()
    {
        Type returnType = getMethodRef().getReturnType();
        return (returnType instanceof VoidType) ? 0 : AbstractJasminClass.sizeOfType(returnType);
    }

    public boolean containsInvokeExpr()
    {
        return true;
    }

    SootMethodRef methodRef;
}
