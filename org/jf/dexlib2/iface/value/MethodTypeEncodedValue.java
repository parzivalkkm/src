// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodTypeEncodedValue.java

package org.jf.dexlib2.iface.value;

import org.jf.dexlib2.iface.reference.MethodProtoReference;

// Referenced classes of package org.jf.dexlib2.iface.value:
//            EncodedValue

public interface MethodTypeEncodedValue
    extends EncodedValue
{

    public abstract MethodProtoReference getValue();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(EncodedValue encodedvalue);

    public volatile int compareTo(Object obj)
    {
        return compareTo((EncodedValue)obj);
    }
}
