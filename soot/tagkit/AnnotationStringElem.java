// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationStringElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationStringElem extends AnnotationElem
{

    public AnnotationStringElem(String s, String name)
    {
        this(s, 's', name);
    }

    public AnnotationStringElem(String s, char kind, String name)
    {
        super(kind, name);
        value = s;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public String getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationStringElem(this);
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
        AnnotationStringElem other = (AnnotationStringElem)obj;
        if(value == null)
        {
            if(other.value != null)
                return false;
        } else
        if(!value.equals(other.value))
            return false;
        return true;
    }

    private final String value;
}
