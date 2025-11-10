// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAnnotation.java

package org.jf.dexlib2.base;

import com.google.common.primitives.Ints;
import java.util.Comparator;
import java.util.Set;
import org.jf.dexlib2.iface.Annotation;
import org.jf.util.CollectionUtils;

public abstract class BaseAnnotation
    implements Annotation
{

    public BaseAnnotation()
    {
    }

    public int hashCode()
    {
        int hashCode = getVisibility();
        hashCode = hashCode * 31 + getType().hashCode();
        return hashCode * 31 + getElements().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof Annotation)
        {
            Annotation other = (Annotation)o;
            return getVisibility() == other.getVisibility() && getType().equals(other.getType()) && getElements().equals(other.getElements());
        } else
        {
            return false;
        }
    }

    public int compareTo(Annotation o)
    {
        int res = Ints.compare(getVisibility(), o.getVisibility());
        if(res != 0)
            return res;
        res = getType().compareTo(o.getType());
        if(res != 0)
            return res;
        else
            return CollectionUtils.compareAsSet(getElements(), o.getElements());
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((Annotation)obj);
    }

    public static final Comparator BY_TYPE = new Comparator() {

        public int compare(Annotation annotation1, Annotation annotation2)
        {
            return annotation1.getType().compareTo(annotation2.getType());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Annotation)obj, (Annotation)obj1);
        }

    }
;

}
