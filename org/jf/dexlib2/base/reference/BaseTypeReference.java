// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseTypeReference.java

package org.jf.dexlib2.base.reference;

import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseTypeReference extends BaseReference
    implements TypeReference
{

    public BaseTypeReference()
    {
    }

    public int hashCode()
    {
        return getType().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o != null)
        {
            if(o instanceof TypeReference)
                return getType().equals(((TypeReference)o).getType());
            if(o instanceof CharSequence)
                return getType().equals(o.toString());
        }
        return false;
    }

    public int compareTo(CharSequence o)
    {
        return getType().compareTo(o.toString());
    }

    public int length()
    {
        return getType().length();
    }

    public char charAt(int index)
    {
        return getType().charAt(index);
    }

    public CharSequence subSequence(int start, int end)
    {
        return getType().subSequence(start, end);
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getType(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((CharSequence)obj);
    }
}
