// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableStringEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseStringEncodedValue;
import org.jf.dexlib2.iface.value.StringEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableStringEncodedValue extends BaseStringEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableStringEncodedValue(String value)
    {
        this.value = value;
    }

    public static ImmutableStringEncodedValue of(StringEncodedValue stringEncodedValue)
    {
        if(stringEncodedValue instanceof ImmutableStringEncodedValue)
            return (ImmutableStringEncodedValue)stringEncodedValue;
        else
            return new ImmutableStringEncodedValue(stringEncodedValue.getValue());
    }

    public String getValue()
    {
        return value;
    }

    protected final String value;
}
