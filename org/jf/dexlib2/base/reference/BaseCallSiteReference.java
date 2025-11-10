// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseCallSiteReference.java

package org.jf.dexlib2.base.reference;

import java.util.List;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.*;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseCallSiteReference extends BaseReference
    implements CallSiteReference
{

    public BaseCallSiteReference()
    {
    }

    public int hashCode()
    {
        int hashCode = getName().hashCode();
        hashCode = hashCode * 31 + getMethodHandle().hashCode();
        hashCode = hashCode * 31 + getMethodName().hashCode();
        hashCode = hashCode * 31 + getMethodProto().hashCode();
        hashCode = hashCode * 31 + getExtraArguments().hashCode();
        return hashCode;
    }

    public boolean equals(Object o)
    {
        if(o != null && (o instanceof CallSiteReference))
        {
            CallSiteReference other = (CallSiteReference)o;
            return getMethodHandle().equals(other.getMethodHandle()) && getMethodName().equals(other.getMethodName()) && getMethodProto().equals(other.getMethodProto()) && getExtraArguments().equals(other.getExtraArguments());
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getCallSite(this);
    }
}
