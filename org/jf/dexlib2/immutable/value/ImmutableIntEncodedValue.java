// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableIntEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseIntEncodedValue;
import org.jf.dexlib2.iface.value.IntEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableIntEncodedValue extends BaseIntEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableIntEncodedValue(int value)
    {
        this.value = value;
    }

    public static ImmutableIntEncodedValue of(IntEncodedValue intEncodedValue)
    {
        if(intEncodedValue instanceof ImmutableIntEncodedValue)
            return (ImmutableIntEncodedValue)intEncodedValue;
        else
            return new ImmutableIntEncodedValue(intEncodedValue.getValue());
    }

    public int getValue()
    {
        return value;
    }

    protected final int value;
}
