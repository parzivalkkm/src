// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSpecialInvokeExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractInstanceInvokeExpr

public abstract class AbstractSpecialInvokeExpr extends AbstractInstanceInvokeExpr
    implements SpecialInvokeExpr, ConvertToBaf
{

    protected AbstractSpecialInvokeExpr(ValueBox baseBox, SootMethodRef methodRef, ValueBox argBoxes[])
    {
        super(methodRef, baseBox, argBoxes);
        if(methodRef.isStatic())
            throw new RuntimeException("wrong static-ness");
        else
            return;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractSpecialInvokeExpr)
        {
            AbstractSpecialInvokeExpr ie = (AbstractSpecialInvokeExpr)o;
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
        StringBuilder buf = new StringBuilder("specialinvoke ");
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
        up.literal("specialinvoke ");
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
        ((ExprSwitch)sw).caseSpecialInvokeExpr(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)(ConvertToBaf)getBase()).convertToBaf(context, out);
        if(argBoxes != null)
        {
            ValueBox avaluebox[] = argBoxes;
            int i = avaluebox.length;
            for(int j = 0; j < i; j++)
            {
                ValueBox element = avaluebox[j];
                ((ConvertToBaf)(ConvertToBaf)element.getValue()).convertToBaf(context, out);
            }

        }
        Unit u = Baf.v().newSpecialInvokeInst(methodRef);
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }
}
