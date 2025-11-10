// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMethodReference.java

package org.jf.dexlib2.base.reference;

import com.google.common.collect.Ordering;
import java.util.List;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.util.CharSequenceUtils;
import org.jf.util.CollectionUtils;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseMethodReference extends BaseReference
    implements MethodReference
{

    public BaseMethodReference()
    {
    }

    public int hashCode()
    {
        int hashCode = getDefiningClass().hashCode();
        hashCode = hashCode * 31 + getName().hashCode();
        hashCode = hashCode * 31 + getReturnType().hashCode();
        return hashCode * 31 + getParameterTypes().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o != null && (o instanceof MethodReference))
        {
            MethodReference other = (MethodReference)o;
            return getDefiningClass().equals(other.getDefiningClass()) && getName().equals(other.getName()) && getReturnType().equals(other.getReturnType()) && CharSequenceUtils.listEquals(getParameterTypes(), other.getParameterTypes());
        } else
        {
            return false;
        }
    }

    public int compareTo(MethodReference o)
    {
        int res = getDefiningClass().compareTo(o.getDefiningClass());
        if(res != 0)
            return res;
        res = getName().compareTo(o.getName());
        if(res != 0)
            return res;
        res = getReturnType().compareTo(o.getReturnType());
        if(res != 0)
            return res;
        else
            return CollectionUtils.compareAsIterable(Ordering.usingToString(), getParameterTypes(), o.getParameterTypes());
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getMethodDescriptor(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((MethodReference)obj);
    }
}
