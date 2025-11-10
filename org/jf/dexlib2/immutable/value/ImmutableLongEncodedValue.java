// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableLongEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseLongEncodedValue;
import org.jf.dexlib2.iface.value.LongEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableLongEncodedValue extends BaseLongEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableLongEncodedValue(long value)
    {
        this.value = value;
    }

    public static ImmutableLongEncodedValue of(LongEncodedValue longEncodedValue)
    {
        if(longEncodedValue instanceof ImmutableLongEncodedValue)
            return (ImmutableLongEncodedValue)longEncodedValue;
        else
            return new ImmutableLongEncodedValue(longEncodedValue.getValue());
    }

    public long getValue()
    {
        return value;
    }

    protected final long value;
}
