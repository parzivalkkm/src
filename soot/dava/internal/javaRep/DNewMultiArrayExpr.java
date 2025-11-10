// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DNewMultiArrayExpr.java

package soot.dava.internal.javaRep;

import java.util.*;
import soot.*;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractNewMultiArrayExpr;

public class DNewMultiArrayExpr extends AbstractNewMultiArrayExpr
{

    public DNewMultiArrayExpr(ArrayType type, List sizes)
    {
        super(type, new ValueBox[sizes.size()]);
        for(int i = 0; i < sizes.size(); i++)
            sizeBoxes[i] = Grimp.v().newExprBox((Value)sizes.get(i));

    }

    public Object clone()
    {
        List clonedSizes = new ArrayList(getSizeCount());
        for(int i = 0; i < getSizeCount(); i++)
            clonedSizes.add(i, Grimp.cloneIfNecessary(getSize(i)));

        return new DNewMultiArrayExpr(getBaseType(), clonedSizes);
    }

    public void toString(UnitPrinter up)
    {
        up.literal("new");
        up.literal(" ");
        up.type(getBaseType().baseType);
        ValueBox avaluebox[] = sizeBoxes;
        int j = avaluebox.length;
        for(int k = 0; k < j; k++)
        {
            ValueBox element = avaluebox[k];
            up.literal("[");
            element.toString(up);
            up.literal("]");
        }

        for(int i = getSizeCount(); i < getBaseType().numDimensions; i++)
            up.literal("[]");

    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        buffer.append((new StringBuilder()).append("new ").append(getBaseType().baseType).toString());
        List sizes = getSizes();
        for(Iterator it = getSizes().iterator(); it.hasNext(); buffer.append((new StringBuilder()).append("[").append(it.next().toString()).append("]").toString()));
        for(int i = getSizeCount(); i < getBaseType().numDimensions; i++)
            buffer.append("[]");

        return buffer.toString();
    }
}
