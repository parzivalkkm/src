// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseFieldEncodedValue.java

package org.jf.dexlib2.base.value;

import com.google.common.primitives.Ints;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.FieldEncodedValue;

public abstract class BaseFieldEncodedValue
    implements FieldEncodedValue
{

    public BaseFieldEncodedValue()
    {
    }

    public int hashCode()
    {
        return getValue().hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof FieldEncodedValue)
            return getValue().equals(((FieldEncodedValue)o).getValue());
        else
            return false;
    }

    public int compareTo(EncodedValue o)
    {
        int res = Ints.compare(getValueType(), o.getValueType());
        if(res != 0)
            return res;
        else
            return getValue().compareTo(((FieldEncodedValue)o).getValue());
    }

    public int getValueType()
    {
        return 25;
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
