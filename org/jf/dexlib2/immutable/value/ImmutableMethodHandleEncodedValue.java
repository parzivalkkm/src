// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodHandleEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseMethodHandleEncodedValue;
import org.jf.dexlib2.iface.reference.MethodHandleReference;
import org.jf.dexlib2.iface.value.MethodHandleEncodedValue;
import org.jf.dexlib2.immutable.reference.ImmutableMethodHandleReference;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableMethodHandleEncodedValue extends BaseMethodHandleEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableMethodHandleEncodedValue(ImmutableMethodHandleReference methodHandleReference)
    {
        this.methodHandleReference = methodHandleReference;
    }

    public static ImmutableMethodHandleEncodedValue of(MethodHandleEncodedValue methodHandleEncodedValue)
    {
        if(methodHandleEncodedValue instanceof ImmutableMethodHandleEncodedValue)
            return (ImmutableMethodHandleEncodedValue)methodHandleEncodedValue;
        else
            return new ImmutableMethodHandleEncodedValue(ImmutableMethodHandleReference.of(methodHandleEncodedValue.getValue()));
    }

    public ImmutableMethodHandleReference getValue()
    {
        return methodHandleReference;
    }

    public volatile MethodHandleReference getValue()
    {
        return getValue();
    }

    protected final ImmutableMethodHandleReference methodHandleReference;
}
