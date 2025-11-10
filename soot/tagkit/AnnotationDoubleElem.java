// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationDoubleElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationDoubleElem extends AnnotationElem
{

    public AnnotationDoubleElem(double v, String name)
    {
        this(v, 'D', name);
    }

    public AnnotationDoubleElem(double v, char kind, String name)
    {
        super(kind, name);
        value = v;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public double getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationDoubleElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        long temp = Double.doubleToLongBits(value);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            AnnotationDoubleElem other = (AnnotationDoubleElem)obj;
            return Double.doubleToLongBits(value) == Double.doubleToLongBits(other.value);
        }
    }

    private final double value;
}
