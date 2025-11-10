// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DVirtualInvokeExpr.java

package soot.dava.internal.javaRep;

import java.util.*;
import soot.*;
import soot.grimp.*;
import soot.grimp.internal.GVirtualInvokeExpr;

public class DVirtualInvokeExpr extends GVirtualInvokeExpr
{

    public DVirtualInvokeExpr(Value base, SootMethodRef methodRef, List args, HashSet thisLocals)
    {
        super(base, methodRef, args);
        this.thisLocals = thisLocals;
    }

    public void toString(UnitPrinter up)
    {
        if(getBase().getType() instanceof NullType)
        {
            up.literal("((");
            up.type(methodRef.declaringClass().getType());
            up.literal(") ");
            if(PrecedenceTest.needsBrackets(baseBox, this))
                up.literal("(");
            baseBox.toString(up);
            if(PrecedenceTest.needsBrackets(baseBox, this))
                up.literal(")");
            up.literal(")");
            up.literal(".");
            up.methodRef(methodRef);
            up.literal("(");
            if(argBoxes != null)
            {
                for(int i = 0; i < argBoxes.length; i++)
                {
                    if(i != 0)
                        up.literal(", ");
                    argBoxes[i].toString(up);
                }

            }
            up.literal(")");
        } else
        {
            super.toString(up);
        }
    }

    public String toString()
    {
        if(getBase().getType() instanceof NullType)
        {
            StringBuffer b = new StringBuffer();
            b.append("((");
            b.append(methodRef.declaringClass().getJavaStyleName());
            b.append(") ");
            String baseStr = getBase().toString();
            if((getBase() instanceof Precedence) && ((Precedence)getBase()).getPrecedence() < getPrecedence())
                baseStr = (new StringBuilder()).append("(").append(baseStr).append(")").toString();
            b.append(baseStr);
            b.append(").");
            b.append(methodRef.name());
            b.append("(");
            if(argBoxes != null)
            {
                for(int i = 0; i < argBoxes.length; i++)
                {
                    if(i != 0)
                        b.append(", ");
                    b.append(argBoxes[i].getValue().toString());
                }

            }
            b.append(")");
            return b.toString();
        } else
        {
            return super.toString();
        }
    }

    public Object clone()
    {
        ArrayList clonedArgs = new ArrayList(getArgCount());
        for(int i = 0; i < getArgCount(); i++)
            clonedArgs.add(i, Grimp.cloneIfNecessary(getArg(i)));

        return new DVirtualInvokeExpr(Grimp.cloneIfNecessary(getBase()), methodRef, clonedArgs, thisLocals);
    }

    private HashSet thisLocals;
}
