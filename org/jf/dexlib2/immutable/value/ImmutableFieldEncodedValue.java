// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableFieldEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseFieldEncodedValue;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.FieldEncodedValue;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableFieldEncodedValue extends BaseFieldEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableFieldEncodedValue(ImmutableFieldReference value)
    {
        this.value = value;
    }

    public static ImmutableFieldEncodedValue of(FieldEncodedValue fieldEncodedValue)
    {
        if(fieldEncodedValue instanceof ImmutableFieldEncodedValue)
            return (ImmutableFieldEncodedValue)fieldEncodedValue;
        else
            return new ImmutableFieldEncodedValue(ImmutableFieldReference.of(fieldEncodedValue.getValue()));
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
