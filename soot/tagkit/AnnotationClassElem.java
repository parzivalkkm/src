// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationClassElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationClassElem extends AnnotationElem
{

    public AnnotationClassElem(String typeName, String elementName)
    {
        this(typeName, 'c', elementName);
    }

    public AnnotationClassElem(String s, char kind, String name)
    {
        super(kind, name);
        desc = s;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" decription: ").append(desc).toString();
    }

    public String getDesc()
    {
        return desc;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationClassElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (desc != null ? desc.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
            return false;
        AnnotationClassElem other = (AnnotationClassElem)obj;
        if(desc == null)
        {
            if(other.desc != null)
                return false;
        } else
        if(!desc.equals(other.desc))
            return false;
        return true;
    }

    private final String desc;
}
