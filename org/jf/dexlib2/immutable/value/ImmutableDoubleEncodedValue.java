// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableDoubleEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseDoubleEncodedValue;
import org.jf.dexlib2.iface.value.DoubleEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableDoubleEncodedValue extends BaseDoubleEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableDoubleEncodedValue(double value)
    {
        this.value = value;
    }

    public static ImmutableDoubleEncodedValue of(DoubleEncodedValue doubleEncodedValue)
    {
        if(doubleEncodedValue instanceof ImmutableDoubleEncodedValue)
            return (ImmutableDoubleEncodedValue)doubleEncodedValue;
        else
            return new ImmutableDoubleEncodedValue(doubleEncodedValue.getValue());
    }

    public double getValue()
    {
        return value;
    }

    protected final double value;
}
