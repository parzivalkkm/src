// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAnnotationEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Ints;
import java.util.Set;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.value.AnnotationEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.util.CollectionUtils;

public abstract class BaseAnnotationEncodedValue
    implements AnnotationEncodedValue
{

    public BaseAnnotationEncodedValue()
    {
    }

    public int hashCode()
    {
        int hashCode = getType().hashCode();
        return hashCode * 31 + getElements().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof AnnotationEncodedValue)
        {
            AnnotationEncodedValue other = (AnnotationEncodedValue)o;
            return getType().equals(other.getType()) && getElements().equals(other.getElements());
        } else
        {
            return false;
        }
    }

    public int compareTo(EncodedValue o)
    {
        int res = Ints.compare(getValueType(), o.getValueType());
        if(res != 0)
            return res;
        AnnotationEncodedValue other = (AnnotationEncodedValue)o;
        res = getType().compareTo(other.getType());
        if(res != 0)
            return res;
        else
            return CollectionUtils.compareAsSet(getElements(), other.getElements());
    }

    public int getValueType()
    {
        return 29;
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getEncodedValue(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((EncodedValue)obj);
    }
}
