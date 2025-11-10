// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.InvokeExpr;

public abstract class AbstractInvokeExpr
    implements InvokeExpr
{

    protected AbstractInvokeExpr(SootMethodRef methodRef, ValueBox argBoxes[])
    {
        this.methodRef = methodRef;
        this.argBoxes = argBoxes.length != 0 ? argBoxes : null;
    }

    public void setMethodRef(SootMethodRef methodRef)
    {
        this.methodRef = methodRef;
    }

    public SootMethodRef getMethodRef()
    {
        return methodRef;
    }

    public SootMethod getMethod()
    {
        return methodRef.resolve();
    }

    public abstract Object clone();

    public Value getArg(int index)
    {
        if(argBoxes == null)
        {
            return null;
        } else
        {
            ValueBox vb = argBoxes[index];
            return vb != null ? vb.getValue() : null;
        }
    }

    public List getArgs()
    {
        ValueBox boxes[] = argBoxes;
        List r;
        if(boxes == null)
        {
            r = new ArrayList(0);
        } else
        {
            r = new ArrayList(boxes.length);
            ValueBox avaluebox[] = boxes;
            int i = avaluebox.length;
            for(int j = 0; j < i; j++)
            {
                ValueBox element = avaluebox[j];
                r.add(element != null ? ((Object) (element.getValue())) : null);
            }

        }
        return r;
    }

    public int getArgCount()
    {
        return argBoxes != null ? argBoxes.length : 0;
    }

    public void setArg(int index, Value arg)
    {
        argBoxes[index].setValue(arg);
    }

    public ValueBox getArgBox(int index)
    {
        return argBoxes[index];
    }

    public Type getType()
    {
        return methodRef.returnType();
    }

    public List getUseBoxes()
    {
        ValueBox boxes[] = argBoxes;
        if(boxes == null)
            return Collections.emptyList();
        List list = new ArrayList();
        Collections.addAll(list, boxes);
        ValueBox avaluebox[] = boxes;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            list.addAll(element.getValue().getUseBoxes());
        }

        return list;
    }

    protected SootMethodRef methodRef;
    protected final ValueBox argBoxes[];
}
