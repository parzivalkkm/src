// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationEnumElem.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationEnumElem extends AnnotationElem
{

    public AnnotationEnumElem(String typeName, String constantName, String elementName)
    {
        this(typeName, constantName, 'e', elementName);
    }

    public AnnotationEnumElem(String t, String c, char kind, String name)
    {
        super(kind, name);
        typeName = t;
        constantName = c;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" type name: ").append(typeName).append(" constant name: ").append(constantName).toString();
    }

    public String getTypeName()
    {
        return typeName;
    }

    public void setTypeName(String newValue)
    {
        typeName = newValue;
    }

    public String getConstantName()
    {
        return constantName;
    }

    public void setConstantName(String newValue)
    {
        constantName = newValue;
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationEnumElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (constantName != null ? constantName.hashCode() : 0);
        result = 31 * result + (typeName != null ? typeName.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
            return false;
        AnnotationEnumElem other = (AnnotationEnumElem)obj;
        if(constantName == null)
        {
            if(other.constantName != null)
                return false;
        } else
        if(!constantName.equals(other.constantName))
            return false;
        if(typeName == null)
        {
            if(other.typeName != null)
                return false;
        } else
        if(!typeName.equals(other.typeName))
            return false;
        return true;
    }

    private String typeName;
    private String constantName;
}
