// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringReference.java

package org.jf.dexlib2.iface.reference;


// Referenced classes of package org.jf.dexlib2.iface.reference:
//            Reference

public interface StringReference
    extends Reference, CharSequence, Comparable
{

    public abstract String getString();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(CharSequence charsequence);

    public volatile int compareTo(Object obj)
    {
        return compareTo((CharSequence)obj);
    }
}
