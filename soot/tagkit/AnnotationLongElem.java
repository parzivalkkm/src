// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationLongElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationLongElem extends AnnotationElem
{

    public AnnotationLongElem(long v, String name)
    {
        this(v, 'J', name);
    }

    public AnnotationLongElem(long v, char kind, String name)
    {
        super(kind, name);
        value = v;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public long getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationLongElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (int)(value ^ value >>> 32);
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
            AnnotationLongElem other = (AnnotationLongElem)obj;
            return value == other.value;
        }
    }

    private final long value;
}
