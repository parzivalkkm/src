// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableByteEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseByteEncodedValue;
import org.jf.dexlib2.iface.value.ByteEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableByteEncodedValue extends BaseByteEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableByteEncodedValue(byte value)
    {
        this.value = value;
    }

    public static ImmutableByteEncodedValue of(ByteEncodedValue byteEncodedValue)
    {
        if(byteEncodedValue instanceof ImmutableByteEncodedValue)
            return (ImmutableByteEncodedValue)byteEncodedValue;
        else
            return new ImmutableByteEncodedValue(byteEncodedValue.getValue());
    }

    public byte getValue()
    {
        return value;
    }

    protected final byte value;
}
