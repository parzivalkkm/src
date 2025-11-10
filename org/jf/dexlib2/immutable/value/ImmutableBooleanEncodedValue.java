// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableBooleanEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseBooleanEncodedValue;
import org.jf.dexlib2.iface.value.BooleanEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableBooleanEncodedValue extends BaseBooleanEncodedValue
    implements ImmutableEncodedValue
{

    private ImmutableBooleanEncodedValue(boolean value)
    {
        this.value = value;
    }

    public static ImmutableBooleanEncodedValue forBoolean(boolean value)
    {
        return value ? TRUE_VALUE : FALSE_VALUE;
    }

    public static ImmutableBooleanEncodedValue of(BooleanEncodedValue booleanEncodedValue)
    {
        return forBoolean(booleanEncodedValue.getValue());
    }

    public boolean getValue()
    {
        return value;
    }

    public static final ImmutableBooleanEncodedValue TRUE_VALUE = new ImmutableBooleanEncodedValue(true);
    public static final ImmutableBooleanEncodedValue FALSE_VALUE = new ImmutableBooleanEncodedValue(false);
    protected final boolean value;

}
