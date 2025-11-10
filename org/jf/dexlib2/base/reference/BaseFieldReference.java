// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseFieldReference.java

package org.jf.dexlib2.base.reference;

import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.FieldReference;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseFieldReference extends BaseReference
    implements FieldReference
{

    public BaseFieldReference()
    {
    }

    public int hashCode()
    {
        int hashCode = getDefiningClass().hashCode();
        hashCode = hashCode * 31 + getName().hashCode();
        return hashCode * 31 + getType().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof FieldReference)
        {
            FieldReference other = (FieldReference)o;
            return getDefiningClass().equals(other.getDefiningClass()) && getName().equals(other.getName()) && getType().equals(other.getType());
        } else
        {
            return false;
        }
    }

    public int compareTo(FieldReference o)
    {
        int res = getDefiningClass().compareTo(o.getDefiningClass());
        if(res != 0)
            return res;
        res = getName().compareTo(o.getName());
        if(res != 0)
            return res;
        else
            return getType().compareTo(o.getType());
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getFieldDescriptor(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((FieldReference)obj);
    }
}
