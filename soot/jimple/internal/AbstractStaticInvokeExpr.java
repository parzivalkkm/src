// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStaticInvokeExpr.java

package soot.jimple.internal;

import java.util.List;
import java.util.ListIterator;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractInvokeExpr

public abstract class AbstractStaticInvokeExpr extends AbstractInvokeExpr
    implements StaticInvokeExpr, ConvertToBaf
{

    AbstractStaticInvokeExpr(SootMethodRef methodRef, List args)
    {
        this(methodRef, new ValueBox[args.size()]);
        Jimple jimp = Jimple.v();
        for(ListIterator it = args.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = jimp.newImmediateBox(v);
        }

    }

    protected AbstractStaticInvokeExpr(SootMethodRef methodRef, ValueBox argBoxes[])
    {
        super(methodRef, argBoxes);
        if(!methodRef.isStatic())
            throw new RuntimeException("wrong static-ness");
        else
            return;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractStaticInvokeExpr)
        {
            AbstractStaticInvokeExpr ie = (AbstractStaticInvokeExpr)o;
            if((argBoxes != null ? argBoxes.length : 0) != (ie.argBoxes != null ? ie.argBoxes.length : 0) || !getMethod().equals(ie.getMethod()))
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
        return getMethod().equivHashCode();
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("staticinvoke ");
        buf.append(methodRef.getSignature()).append('(');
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
        up.literal("staticinvoke");
        up.literal(" ");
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
        ((ExprSwitch)sw).caseStaticInvokeExpr(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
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
        Unit u = Baf.v().newStaticInvokeInst(methodRef);
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }
}
