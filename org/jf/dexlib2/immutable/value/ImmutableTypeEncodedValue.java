// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableTypeEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseTypeEncodedValue;
import org.jf.dexlib2.iface.value.TypeEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableTypeEncodedValue extends BaseTypeEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableTypeEncodedValue(String value)
    {
        this.value = value;
    }

    public static ImmutableTypeEncodedValue of(TypeEncodedValue typeEncodedValue)
    {
        if(typeEncodedValue instanceof ImmutableTypeEncodedValue)
            return (ImmutableTypeEncodedValue)typeEncodedValue;
        else
            return new ImmutableTypeEncodedValue(typeEncodedValue.getValue());
    }

    public String getValue()
    {
        return value;
    }

    protected final String value;
}
