// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GSpecialInvokeExpr.java

package soot.grimp.internal;

import java.util.*;
import soot.*;
import soot.grimp.*;
import soot.jimple.internal.AbstractSpecialInvokeExpr;

// Referenced classes of package soot.grimp.internal:
//            ExprBox

public class GSpecialInvokeExpr extends AbstractSpecialInvokeExpr
    implements Precedence
{

    public GSpecialInvokeExpr(Value base, SootMethodRef methodRef, List args)
    {
        super(Grimp.v().newObjExprBox(base), methodRef, new ExprBox[args.size()]);
        Grimp grmp = Grimp.v();
        for(ListIterator it = args.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = grmp.newExprBox(v);
        }

    }

    public int getPrecedence()
    {
        return 950;
    }

    public String toString()
    {
        Value base = getBase();
        String baseString = base.toString();
        if((base instanceof Precedence) && ((Precedence)base).getPrecedence() < getPrecedence())
            baseString = (new StringBuilder()).append("(").append(baseString).append(")").toString();
        StringBuilder buf = new StringBuilder(baseString);
        buf.append('.').append(methodRef.getSignature()).append('(');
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
        boolean needsBrackets = PrecedenceTest.needsBrackets(baseBox, this);
        if(needsBrackets)
            up.literal("(");
        baseBox.toString(up);
        if(needsBrackets)
            up.literal(")");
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

    public Object clone()
    {
        int count = getArgCount();
        List clonedArgs = new ArrayList(count);
        for(int i = 0; i < count; i++)
            clonedArgs.add(Grimp.cloneIfNecessary(getArg(i)));

        return new GSpecialInvokeExpr(Grimp.cloneIfNecessary(getBase()), methodRef, clonedArgs);
    }
}
