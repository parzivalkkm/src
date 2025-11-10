// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableShortEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseShortEncodedValue;
import org.jf.dexlib2.iface.value.ShortEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableShortEncodedValue extends BaseShortEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableShortEncodedValue(short value)
    {
        this.value = value;
    }

    public static ImmutableShortEncodedValue of(ShortEncodedValue shortEncodedValue)
    {
        if(shortEncodedValue instanceof ImmutableShortEncodedValue)
            return (ImmutableShortEncodedValue)shortEncodedValue;
        else
            return new ImmutableShortEncodedValue(shortEncodedValue.getValue());
    }

    public short getValue()
    {
        return value;
    }

    protected final short value;
}
