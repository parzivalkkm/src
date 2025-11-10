// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationFloatElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationFloatElem extends AnnotationElem
{

    public AnnotationFloatElem(float v, String name)
    {
        this(v, 'F', name);
    }

    public AnnotationFloatElem(float v, char kind, String name)
    {
        super(kind, name);
        value = v;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" value: ").append(value).toString();
    }

    public float getValue()
    {
        return value;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationFloatElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Float.floatToIntBits(value);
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
            AnnotationFloatElem other = (AnnotationFloatElem)obj;
            return Float.floatToIntBits(value) == Float.floatToIntBits(other.value);
        }
    }

    private final float value;
}
