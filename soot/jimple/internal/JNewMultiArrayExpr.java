// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNewMultiArrayExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractNewMultiArrayExpr

public class JNewMultiArrayExpr extends AbstractNewMultiArrayExpr
{

    public JNewMultiArrayExpr(ArrayType type, List sizes)
    {
        super(type, new ValueBox[sizes.size()]);
        Jimple jimp = Jimple.v();
        for(ListIterator it = sizes.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            sizeBoxes[it.previousIndex()] = jimp.newImmediateBox(v);
        }

    }

    public JNewMultiArrayExpr(ArrayType type, ValueBox sizes[])
    {
        super(type, sizes);
        for(int i = 0; i < sizes.length; i++)
        {
            ValueBox v = sizes[i];
            sizeBoxes[i] = v;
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
            clonedSizes.add(Jimple.cloneIfNecessary(vb.getValue()));
        }

        return new JNewMultiArrayExpr(baseType, clonedSizes);
    }
}
