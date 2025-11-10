// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseMethodEncodedValue;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.value.MethodEncodedValue;
import org.jf.dexlib2.immutable.reference.ImmutableMethodReference;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableMethodEncodedValue extends BaseMethodEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableMethodEncodedValue(ImmutableMethodReference value)
    {
        this.value = value;
    }

    public static ImmutableMethodEncodedValue of(MethodEncodedValue methodEncodedValue)
    {
        if(methodEncodedValue instanceof ImmutableMethodEncodedValue)
            return (ImmutableMethodEncodedValue)methodEncodedValue;
        else
            return new ImmutableMethodEncodedValue(ImmutableMethodReference.of(methodEncodedValue.getValue()));
    }

    public ImmutableMethodReference getValue()
    {
        return value;
    }

    public volatile MethodReference getValue()
    {
        return getValue();
    }

    protected final ImmutableMethodReference value;
}
