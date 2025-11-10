// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableNullEncodedValue.java

package org.jf.dexlib2.immutable.value;

import org.jf.dexlib2.base.value.BaseNullEncodedValue;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableNullEncodedValue extends BaseNullEncodedValue
    implements ImmutableEncodedValue
{

    private ImmutableNullEncodedValue()
    {
    }

    public static final ImmutableNullEncodedValue INSTANCE = new ImmutableNullEncodedValue();

}
