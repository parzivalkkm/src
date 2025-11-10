// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseTypeEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Ints;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.TypeEncodedValue;

public abstract class BaseTypeEncodedValue
    implements TypeEncodedValue
{

    public BaseTypeEncodedValue()
    {
    }

    public int hashCode()
    {
        return getValue().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof TypeEncodedValue)
            return getValue().equals(((TypeEncodedValue)o).getValue());
        else
            return false;
    }

    public int compareTo(EncodedValue o)
    {
        int res = Ints.compare(getValueType(), o.getValueType());
        if(res != 0)
            return res;
        else
            return getValue().compareTo(((TypeEncodedValue)o).getValue());
    }

    public int getValueType()
    {
        return 24;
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
