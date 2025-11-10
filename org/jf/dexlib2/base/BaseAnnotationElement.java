// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAnnotationElement.java

package org.jf.dexlib2.base;

import java.util.Comparator;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.value.EncodedValue;

public abstract class BaseAnnotationElement
    implements AnnotationElement
{

    public BaseAnnotationElement()
    {
    }

    public int hashCode()
    {
        int hashCode = getName().hashCode();
        return hashCode * 31 + getValue().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o != null && (o instanceof AnnotationElement))
        {
            AnnotationElement other = (AnnotationElement)o;
            return getName().equals(other.getName()) && getValue().equals(other.getValue());
        } else
        {
            return false;
        }
    }

    public int compareTo(AnnotationElement o)
    {
        int res = getName().compareTo(o.getName());
        if(res != 0)
            return res;
        else
            return getValue().compareTo(o.getValue());
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((AnnotationElement)obj);
    }

    public static final Comparator BY_NAME = new Comparator() {

        public int compare(AnnotationElement element1, AnnotationElement element2)
        {
            return element1.getName().compareTo(element2.getName());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((AnnotationElement)obj, (AnnotationElement)obj1);
        }

    }
;

}
