// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableArrayEncodedValue.java

package org.jf.dexlib2.immutable.value;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import org.jf.dexlib2.base.value.BaseArrayEncodedValue;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue, ImmutableEncodedValueFactory

public class ImmutableArrayEncodedValue extends BaseArrayEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableArrayEncodedValue(Collection value)
    {
        this.value = ImmutableEncodedValueFactory.immutableListOf(value);
    }

    public ImmutableArrayEncodedValue(ImmutableList value)
    {
        this.value = value;
    }

    public static ImmutableArrayEncodedValue of(ArrayEncodedValue arrayEncodedValue)
    {
        if(arrayEncodedValue instanceof ImmutableArrayEncodedValue)
            return (ImmutableArrayEncodedValue)arrayEncodedValue;
        else
            return new ImmutableArrayEncodedValue(arrayEncodedValue.getValue());
    }

    public ImmutableList getValue()
    {
        return value;
    }

    public volatile List getValue()
    {
        return getValue();
    }

    protected final ImmutableList value;
}
