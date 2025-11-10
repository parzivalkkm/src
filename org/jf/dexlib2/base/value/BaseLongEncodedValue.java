// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseLongEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.LongEncodedValue;

public abstract class BaseLongEncodedValue
    implements LongEncodedValue
{

    public BaseLongEncodedValue()
    {
    }

    public int hashCode()
    {
        long value = getValue();
        int hashCode = (int)value;
        return hashCode * 31 + (int)(value >>> 32);
    }

    public boolean equals(Object o)
    {
        if(o instanceof LongEncodedValue)
            return getValue() == ((LongEncodedValue)o).getValue();
        else
            return false;
    }

    public int compareTo(EncodedValue o)
    {
        int res = Ints.compare(getValueType(), o.getValueType());
        if(res != 0)
            return res;
        else
            return Longs.compare(getValue(), ((LongEncodedValue)o).getValue());
    }

    public int getValueType()
    {
        return 6;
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
