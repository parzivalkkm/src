// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GNewMultiArrayExpr.java

package soot.grimp.internal;

import java.util.*;
import soot.*;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractNewMultiArrayExpr;

public class GNewMultiArrayExpr extends AbstractNewMultiArrayExpr
{

    public GNewMultiArrayExpr(ArrayType type, List sizes)
    {
        super(type, new ValueBox[sizes.size()]);
        Grimp grmp = Grimp.v();
        for(ListIterator it = sizes.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            sizeBoxes[it.previousIndex()] = grmp.newExprBox(v);
        }

    }

    public Object clone()
    {
        ValueBox boxes[] = sizeBoxes;
        List clonedSizes = new ArrayList(boxes.length);
        ValueBox avaluebox[] = boxes;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox vb = avaluebox[j];
            clonedSizes.add(Grimp.cloneIfNecessary(vb.getValue()));
        }

        return new GNewMultiArrayExpr(getBaseType(), clonedSizes);
    }
}
