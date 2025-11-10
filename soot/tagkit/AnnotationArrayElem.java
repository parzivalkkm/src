// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationArrayElem.java

package soot.tagkit;

import java.util.ArrayList;
import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, IAnnotationElemTypeSwitch

public class AnnotationArrayElem extends AnnotationElem
{

    public AnnotationArrayElem(ArrayList types, String elemName)
    {
        this(types, '[', elemName);
    }

    public AnnotationArrayElem(ArrayList t, char kind, String name)
    {
        super(kind, name);
        values = t;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" values: ").append(values.toString()).toString();
    }

    public ArrayList getValues()
    {
        return values;
    }

    public int getNumValues()
    {
        if(values == null)
            return 0;
        else
            return values.size();
    }

    public AnnotationElem getValueAt(int i)
    {
        return (AnnotationElem)values.get(i);
    }

    public void apply(Switch sw)
    {
        ((IAnnotationElemTypeSwitch)sw).caseAnnotationArrayElem(this);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (values != null ? values.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
            return false;
        AnnotationArrayElem other = (AnnotationArrayElem)obj;
        if(values == null)
        {
            if(other.values != null)
                return false;
        } else
        if(!values.equals(other.values))
            return false;
        return true;
    }

    private final ArrayList values;
}
