// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandleReference.java

package org.jf.dexlib2.iface.reference;


// Referenced classes of package org.jf.dexlib2.iface.reference:
//            Reference

public interface MethodHandleReference
    extends Reference, Comparable
{

    public abstract int getMethodHandleType();

    public abstract Reference getMemberReference();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(MethodHandleReference methodhandlereference);

    public volatile int compareTo(Object obj)
    {
        return compareTo((MethodHandleReference)obj);
    }
}
