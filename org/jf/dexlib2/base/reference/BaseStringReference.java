// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseStringReference.java

package org.jf.dexlib2.base.reference;

import org.jf.dexlib2.iface.reference.StringReference;

// Referenced classes of package org.jf.dexlib2.base.reference:
//            BaseReference

public abstract class BaseStringReference extends BaseReference
    implements StringReference
{

    public BaseStringReference()
    {
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o != null && (o instanceof StringReference))
            return getString().equals(((StringReference)o).getString());
        else
            return false;
    }

    public int compareTo(CharSequence o)
    {
        return getString().compareTo(o.toString());
    }

    public int length()
    {
        return getString().length();
    }

    public char charAt(int index)
    {
        return getString().charAt(index);
    }

    public CharSequence subSequence(int start, int end)
    {
        return getString().subSequence(start, end);
    }

    public String toString()
    {
        return getString();
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((CharSequence)obj);
    }
}
