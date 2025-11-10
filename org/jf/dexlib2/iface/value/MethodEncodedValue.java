// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodEncodedValue.java

package org.jf.dexlib2.iface.value;

import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.iface.value:
//            EncodedValue

public interface MethodEncodedValue
    extends EncodedValue
{

    public abstract MethodReference getValue();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(EncodedValue encodedvalue);

    public volatile int compareTo(Object obj)
    {
        return compareTo((EncodedValue)obj);
    }
}
