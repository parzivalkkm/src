// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableCharEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseCharEncodedValue;
import org.jf.dexlib2.iface.value.CharEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableCharEncodedValue extends BaseCharEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableCharEncodedValue(char value)
    {
        this.value = value;
    }

    public static ImmutableCharEncodedValue of(CharEncodedValue charEncodedValue)
    {
        if(charEncodedValue instanceof ImmutableCharEncodedValue)
            return (ImmutableCharEncodedValue)charEncodedValue;
        else
            return new ImmutableCharEncodedValue(charEncodedValue.getValue());
    }

    public char getValue()
    {
        return value;
    }

    protected final char value;
}
