// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseCharEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Chars;
import com.google.common.primitives.Ints;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.value.CharEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;

public abstract class BaseCharEncodedValue
    implements CharEncodedValue
{

    public BaseCharEncodedValue()
    {
    }

    public int hashCode()
    {
        return getValue();
    }

    public boolean equals(Object o)
    {
        if(o instanceof CharEncodedValue)
            return getValue() == ((CharEncodedValue)o).getValue();
        else
            return false;
    }

    public int compareTo(EncodedValue o)
    {
        int res = Ints.compare(getValueType(), o.getValueType());
        if(res != 0)
            return res;
        else
            return Chars.compare(getValue(), ((CharEncodedValue)o).getValue());
    }

    public int getValueType()
    {
        return 3;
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
