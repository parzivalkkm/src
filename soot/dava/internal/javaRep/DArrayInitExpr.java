// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DArrayInitExpr.java

package soot.dava.internal.javaRep;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.util.Switch;

public class DArrayInitExpr
    implements Value
{

    public DArrayInitExpr(ValueBox elements[], Type type)
    {
        this.elements = elements;
        this.type = type;
    }

    public List getUseBoxes()
    {
        List list = new ArrayList();
        ValueBox avaluebox[] = elements;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            list.addAll(element.getValue().getUseBoxes());
            list.add(element);
        }

        return list;
    }

    public Object clone()
    {
        return this;
    }

    public Type getType()
    {
        return type;
    }

    public void toString(UnitPrinter up)
    {
        up.literal("{");
        for(int i = 0; i < elements.length; i++)
        {
            elements[i].toString(up);
            if(i + 1 < elements.length)
                up.literal(" , ");
        }

        up.literal("}");
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append("{");
        for(int i = 0; i < elements.length; i++)
        {
            b.append(elements[i].toString());
            if(i + 1 < elements.length)
                b.append(" , ");
        }

        b.append("}");
        return b.toString();
    }

    public void apply(Switch switch1)
    {
    }

    public boolean equivTo(Object o)
    {
        return false;
    }

    public int equivHashCode()
    {
        int toReturn = 0;
        ValueBox avaluebox[] = elements;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            toReturn += element.getValue().equivHashCode();
        }

        return toReturn;
    }

    public ValueBox[] getElements()
    {
        return elements;
    }

    ValueBox elements[];
    Type type;
}
