// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationIntElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationIntElem extends AnnotationElem
{

    public AnnotationIntElem(int v, char kind, String name)
    {
        super(kind, name);
        value = v;
    }

    public AnnotationIntElem(int v, String name)
    {
        this(v, 'I', name);
    }

    public AnnotationIntElem(Byte v, String name)
    {
        this(v.byteValue(), 'B', name);
    }

    public AnnotationIntElem(Character v, String name)
    {
        this(v.charValue(), 'C', name);
    }

    public AnnotationIntElem(Short v, String name)
    {
        this(v.shortValue(), 'S', name);
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public int getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationIntElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + value;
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
            AnnotationIntElem other = (AnnotationIntElem)obj;
            return value == other.value;
        }
    }

    private final int value;
}
