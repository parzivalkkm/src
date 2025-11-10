// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEnumEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseEnumEncodedValue;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.EnumEncodedValue;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableEnumEncodedValue extends BaseEnumEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableEnumEncodedValue(ImmutableFieldReference value)
    {
        this.value = value;
    }

    public static ImmutableEnumEncodedValue of(EnumEncodedValue enumEncodedValue)
    {
        if(enumEncodedValue instanceof ImmutableEnumEncodedValue)
            return (ImmutableEnumEncodedValue)enumEncodedValue;
        else
            return new ImmutableEnumEncodedValue(ImmutableFieldReference.of(enumEncodedValue.getValue()));
    }

    public ImmutableFieldReference getValue()
    {
        return value;
    }

    public volatile FieldReference getValue()
    {
        return getValue();
    }

    protected final ImmutableFieldReference value;
}
