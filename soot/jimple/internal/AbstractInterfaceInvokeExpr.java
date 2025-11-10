// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInterfaceInvokeExpr.java

package soot.jimple.internal;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractInstanceInvokeExpr

public abstract class AbstractInterfaceInvokeExpr extends AbstractInstanceInvokeExpr
    implements InterfaceInvokeExpr, ConvertToBaf
{

    protected AbstractInterfaceInvokeExpr(ValueBox baseBox, SootMethodRef methodRef, ValueBox argBoxes[])
    {
        super(methodRef, baseBox, argBoxes);
        if(methodRef.isStatic())
            throw new RuntimeException("wrong static-ness");
        else
            return;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractInterfaceInvokeExpr)
        {
            AbstractInterfaceInvokeExpr ie = (AbstractInterfaceInvokeExpr)o;
            if((argBoxes != null ? argBoxes.length : 0) != (ie.argBoxes != null ? ie.argBoxes.length : 0) || (!getMethod().equals(ie.getMethod()) || !baseBox.getValue().equivTo(ie.baseBox.getValue())))
                return false;
            if(argBoxes != null)
            {
                int i = 0;
                for(int e = argBoxes.length; i < e; i++)
                    if(!argBoxes[i].getValue().equivTo(ie.argBoxes[i].getValue()))
                        return false;

            }
            return true;
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return baseBox.getValue().equivHashCode() * 101 + getMethod().equivHashCode() * 17;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("interfaceinvoke ");
        buf.append(baseBox.getValue().toString()).append('.').append(methodRef.getSignature()).append('(');
        if(argBoxes != null)
        {
            int i = 0;
            for(int e = argBoxes.length; i < e; i++)
            {
                if(i != 0)
                    buf.append(", ");
                buf.append(argBoxes[i].getValue().toString());
            }

        }
        buf.append(')');
        return buf.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("interfaceinvoke ");
        baseBox.toString(up);
        up.literal(".");
        up.methodRef(methodRef);
        up.literal("(");
        if(argBoxes != null)
        {
            int i = 0;
            for(int e = argBoxes.length; i < e; i++)
            {
                if(i != 0)
                    up.literal(", ");
                argBoxes[i].toString(up);
            }

        }
        up.literal(")");
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseInterfaceInvokeExpr(this);
    }

    private static int sizeOfType(Type t)
    {
        if((t instanceof DoubleType) || (t instanceof LongType))
            return 2;
        return !(t instanceof VoidType) ? 1 : 0;
    }

    private static int argCountOf(SootMethodRef m)
    {
        int argCount = 0;
        for(Iterator iterator = m.parameterTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            argCount += sizeOfType(t);
        }

        return argCount;
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getBase()).convertToBaf(context, out);
        if(argBoxes != null)
        {
            ValueBox avaluebox[] = argBoxes;
            int i = avaluebox.length;
            for(int j = 0; j < i; j++)
            {
                ValueBox element = avaluebox[j];
                ((ConvertToBaf)element.getValue()).convertToBaf(context, out);
            }

        }
        Unit u = Baf.v().newInterfaceInvokeInst(methodRef, argCountOf(methodRef));
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }
}
