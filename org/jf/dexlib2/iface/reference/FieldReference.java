// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldReference.java

package org.jf.dexlib2.iface.reference;


// Referenced classes of package org.jf.dexlib2.iface.reference:
//            Reference

public interface FieldReference
    extends Reference, Comparable
{

    public abstract String getDefiningClass();

    public abstract String getName();

    public abstract String getType();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(FieldReference fieldreference);

    public volatile int compareTo(Object obj)
    {
        return compareTo((FieldReference)obj);
    }
}
