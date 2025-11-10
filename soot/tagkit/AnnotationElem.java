// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationElem.java

package soot.tagkit;

import soot.util.Switchable;

public abstract class AnnotationElem
    implements Switchable
{

    public AnnotationElem(char k, String name)
    {
        kind = k;
        this.name = name;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Annotation Element: kind: ").append(kind).append(" name: ").append(name).toString();
    }

    public char getKind()
    {
        return kind;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + kind;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        AnnotationElem other = (AnnotationElem)obj;
        if(kind != other.kind)
            return false;
        if(name == null)
        {
            if(other.name != null)
                return false;
        } else
        if(!name.equals(other.name))
            return false;
        return true;
    }

    private final char kind;
    private String name;
}
