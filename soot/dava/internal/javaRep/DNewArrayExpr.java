// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DNewArrayExpr.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.Grimp;
import soot.grimp.Precedence;
import soot.jimple.internal.AbstractNewArrayExpr;

public class DNewArrayExpr extends AbstractNewArrayExpr
    implements Precedence
{

    public DNewArrayExpr(Type type, Value size)
    {
        super(type, Grimp.v().newExprBox(size));
    }

    public int getPrecedence()
    {
        return 850;
    }

    public Object clone()
    {
        return new DNewArrayExpr(getBaseType(), Grimp.cloneIfNecessary(getSize()));
    }

    public void toString(UnitPrinter up)
    {
        up.literal("new");
        up.literal(" ");
        Type type = getBaseType();
        if(type instanceof ArrayType)
        {
            ArrayType arrayType = (ArrayType)type;
            up.type(arrayType.baseType);
            up.literal("[");
            getSizeBox().toString(up);
            up.literal("]");
            for(int i = 0; i < arrayType.numDimensions; i++)
                up.literal("[]");

        } else
        {
            up.type(getBaseType());
            up.literal("[");
            getSizeBox().toString(up);
            up.literal("]");
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("new ").append(getBaseType()).append("[").append(getSize()).append("]").toString();
    }
}
