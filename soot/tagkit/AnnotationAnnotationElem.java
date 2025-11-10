// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationAnnotationElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch, AnnotationTag

public class AnnotationAnnotationElem extends AnnotationElem
{

    public AnnotationAnnotationElem(AnnotationTag t, char kind, String name)
    {
        super(kind, name);
        value = t;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("value: ").append(value.toString()).toString();
    }

    public AnnotationTag getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationAnnotationElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
            return false;
        AnnotationAnnotationElem other = (AnnotationAnnotationElem)obj;
        if(value == null)
        {
            if(other.value != null)
                return false;
        } else
        if(!value.equals(other.value))
            return false;
        return true;
    }

    private final AnnotationTag value;
}
