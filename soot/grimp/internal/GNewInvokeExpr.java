// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GNewInvokeExpr.java

package soot.grimp.internal;

import java.util.*;
import soot.*;
import soot.grimp.*;
import soot.jimple.internal.AbstractInvokeExpr;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            ExprBox

public class GNewInvokeExpr extends AbstractInvokeExpr
    implements NewInvokeExpr, Precedence
{

    public GNewInvokeExpr(RefType type, SootMethodRef methodRef, List args)
    {
        super(methodRef, new ExprBox[args.size()]);
        if(methodRef != null && methodRef.isStatic())
            throw new RuntimeException("wrong static-ness");
        this.type = type;
        Grimp grmp = Grimp.v();
        for(ListIterator it = args.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = grmp.newExprBox(v);
        }

    }

    public RefType getBaseType()
    {
        return type;
    }

    public void setBaseType(RefType type)
    {
        this.type = type;
    }

    public Type getType()
    {
        return type;
    }

    public int getPrecedence()
    {
        return 850;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("new ");
        buf.append(type.toString()).append('(');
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
        up.literal("new ");
        up.type(type);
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
        ((GrimpValueSwitch)sw).caseNewInvokeExpr(this);
    }

    public Object clone()
    {
        int count = getArgCount();
        List clonedArgs = new ArrayList(count);
        for(int i = 0; i < count; i++)
            clonedArgs.add(Grimp.cloneIfNecessary(getArg(i)));

        return new GNewInvokeExpr(getBaseType(), methodRef, clonedArgs);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof GNewInvokeExpr)
        {
            GNewInvokeExpr ie = (GNewInvokeExpr)o;
            if((argBoxes != null ? argBoxes.length : 0) != (ie.argBoxes != null ? ie.argBoxes.length : 0) || (!getMethod().equals(ie.getMethod()) || !type.equals(ie.type)))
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

    protected RefType type;
}
