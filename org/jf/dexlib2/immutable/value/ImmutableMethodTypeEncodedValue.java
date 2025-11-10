// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodTypeEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseMethodTypeEncodedValue;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.value.MethodTypeEncodedValue;
import org.jf.dexlib2.immutable.reference.ImmutableMethodProtoReference;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableMethodTypeEncodedValue extends BaseMethodTypeEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableMethodTypeEncodedValue(ImmutableMethodProtoReference methodProtoReference)
    {
        this.methodProtoReference = methodProtoReference;
    }

    public static ImmutableMethodTypeEncodedValue of(MethodTypeEncodedValue methodTypeEncodedValue)
    {
        if(methodTypeEncodedValue instanceof ImmutableMethodTypeEncodedValue)
            return (ImmutableMethodTypeEncodedValue)methodTypeEncodedValue;
        else
            return new ImmutableMethodTypeEncodedValue(ImmutableMethodProtoReference.of(methodTypeEncodedValue.getValue()));
    }

    public ImmutableMethodProtoReference getValue()
    {
        return methodProtoReference;
    }

    public volatile MethodProtoReference getValue()
    {
        return getValue();
    }

    protected final ImmutableMethodProtoReference methodProtoReference;
}
