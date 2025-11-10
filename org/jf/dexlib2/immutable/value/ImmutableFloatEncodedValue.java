// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableFloatEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseFloatEncodedValue;
import org.jf.dexlib2.iface.value.FloatEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableFloatEncodedValue extends BaseFloatEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableFloatEncodedValue(float value)
    {
        this.value = value;
    }

    public static ImmutableFloatEncodedValue of(FloatEncodedValue floatEncodedValue)
    {
        if(floatEncodedValue instanceof ImmutableFloatEncodedValue)
            return (ImmutableFloatEncodedValue)floatEncodedValue;
        else
            return new ImmutableFloatEncodedValue(floatEncodedValue.getValue());
    }

    public float getValue()
    {
        return value;
    }

    protected final float value;
}
