// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMethodProtoReference.java

package org.jf.dexlib2.base.reference;

import com.google.common.collect.Ordering;
import java.util.List;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.util.CharSequenceUtils;
import org.jf.util.CollectionUtils;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseMethodProtoReference extends BaseReference
    implements MethodProtoReference
{

    public BaseMethodProtoReference()
    {
    }

    public int hashCode()
    {
        int hashCode = getReturnType().hashCode();
        return hashCode * 31 + getParameterTypes().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof MethodProtoReference)
        {
            MethodProtoReference other = (MethodProtoReference)o;
            return getReturnType().equals(other.getReturnType()) && CharSequenceUtils.listEquals(getParameterTypes(), other.getParameterTypes());
        } else
        {
            return false;
        }
    }

    public int compareTo(MethodProtoReference o)
    {
        int res = getReturnType().compareTo(o.getReturnType());
        if(res != 0)
            return res;
        else
            return CollectionUtils.compareAsIterable(Ordering.usingToString(), getParameterTypes(), o.getParameterTypes());
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getMethodProtoDescriptor(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((MethodProtoReference)obj);
    }
}
