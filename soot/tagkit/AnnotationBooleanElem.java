// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationBooleanElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationBooleanElem extends AnnotationElem
{

    public AnnotationBooleanElem(boolean v, String name)
    {
        this(v, 'Z', name);
    }

    public AnnotationBooleanElem(boolean v, char kind, String name)
    {
        super(kind, name);
        value = v;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public boolean getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationBooleanElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (value ? 1231 : '\u04D5');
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
            AnnotationBooleanElem other = (AnnotationBooleanElem)obj;
            return value == other.value;
        }
    }

    private final boolean value;
}
