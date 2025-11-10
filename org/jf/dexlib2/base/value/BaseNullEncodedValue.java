// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseNullEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Ints;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.NullEncodedValue;

public abstract class BaseNullEncodedValue
    implements NullEncodedValue
{

    public BaseNullEncodedValue()
    {
    }

    public int hashCode()
    {
        return 0;
    }

    public boolean equals(Object o)
    {
        return o instanceof NullEncodedValue;
    }

    public int compareTo(EncodedValue o)
    {
        return Ints.compare(getValueType(), o.getValueType());
    }

    public int getValueType()
    {
        return 30;
    }

    public String toString()
    {
        return DexFormatter.INSTANCE.getEncodedValue(this);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((EncodedValue)obj);
    }
}
