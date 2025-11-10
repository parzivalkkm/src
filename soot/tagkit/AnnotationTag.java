// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationTag.java

package soot.tagkit;

import java.util.*;

// Referenced classes of package soot.tagkit:
//            AnnotationElem, Tag

public class AnnotationTag
    implements Tag
{

    public AnnotationTag(String type)
    {
        this.type = type;
        elems = null;
    }

    public AnnotationTag(String type, Collection elements)
    {
        this.type = type;
        if(elements == null || elements.isEmpty())
            elems = null;
        else
        if(elements instanceof List)
            elems = (List)elements;
        else
            elems = new ArrayList(elements);
    }

    /**
     * @deprecated Method AnnotationTag is deprecated
     */

    public AnnotationTag(String type, int numElem)
    {
        this.type = type;
        elems = new ArrayList(numElem);
    }

    public String toString()
    {
        if(elems != null)
        {
            StringBuilder sb = new StringBuilder("Annotation: type: ");
            sb.append(type).append(" num elems: ").append(elems.size()).append(" elems: ");
            AnnotationElem next;
            for(Iterator iterator = elems.iterator(); iterator.hasNext(); sb.append('\n').append(next))
                next = (AnnotationElem)iterator.next();

            sb.append('\n');
            return sb.toString();
        } else
        {
            return (new StringBuilder()).append("Annotation type: ").append(type).append(" without elements").toString();
        }
    }

    public String getName()
    {
        return "AnnotationTag";
    }

    public String getInfo()
    {
        return "Annotation";
    }

    public String getType()
    {
        return type;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("AnnotationTag has no value for bytecode");
    }

    public void addElem(AnnotationElem elem)
    {
        if(elems == null)
            elems = new ArrayList();
        elems.add(elem);
    }

    public void setElems(List list)
    {
        elems = list;
    }

    public Collection getElems()
    {
        return ((Collection) (elems != null ? Collections.unmodifiableCollection(elems) : Collections.emptyList()));
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (elems != null ? elems.hashCode() : 0);
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        AnnotationTag other = (AnnotationTag)obj;
        if(elems == null)
        {
            if(other.elems != null)
                return false;
        } else
        if(!elems.equals(other.elems))
            return false;
        if(type == null)
        {
            if(other.type != null)
                return false;
        } else
        if(!type.equals(other.type))
            return false;
        return true;
    }

    public static final String NAME = "AnnotationTag";
    private final String type;
    private List elems;
}
