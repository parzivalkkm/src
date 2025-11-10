// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMethodHandleReference.java

package org.jf.dexlib2.base.reference;

import com.google.common.primitives.Ints;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.*;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseMethodHandleReference extends BaseReference
    implements MethodHandleReference
{

    public BaseMethodHandleReference()
    {
    }

    public int hashCode()
    {
        int hashCode = getMethodHandleType();
        hashCode = hashCode * 31 + getMemberReference().hashCode();
        return hashCode;
    }

    public boolean equals(Object o)
    {
        if(o != null && (o instanceof MethodHandleReference))
        {
            MethodHandleReference other = (MethodHandleReference)o;
            return getMethodHandleType() == other.getMethodHandleType() && getMemberReference().equals(other.getMemberReference());
        } else
        {
            return false;
        }
    }

    public int compareTo(MethodHandleReference o)
    {
        int res = Ints.compare(getMethodHandleType(), o.getMethodHandleType());
        if(res != 0)
            return res;
        Reference reference = getMemberReference();
        if(reference instanceof FieldReference)
            if(!(o.getMemberReference() instanceof FieldReference))
                return -1;
            else
                return ((FieldReference)reference).compareTo((FieldReference)o.getMemberReference());
        if(!(o.getMemberReference() instanceof MethodReference))
            return 1;
        else
            return ((MethodReference)reference).compareTo((MethodReference)o.getMemberReference());
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getMethodHandle(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((MethodHandleReference)obj);
    }
}
