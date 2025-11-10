// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodReference.java

package org.jf.dexlib2.iface.reference;

import java.util.List;

// Referenced classes of package org.jf.dexlib2.iface.reference:
//            Reference

public interface MethodReference
    extends Reference, Comparable
{

    public abstract String getDefiningClass();

    public abstract String getName();

    public abstract List getParameterTypes();

    public abstract String getReturnType();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(MethodReference methodreference);

    public volatile int compareTo(Object obj)
    {
        return compareTo((MethodReference)obj);
    }
}
