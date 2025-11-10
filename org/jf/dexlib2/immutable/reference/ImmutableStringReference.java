// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableStringReference.java

package org.jf.dexlib2.immutable.reference;

import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.iface.reference.StringReference;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference

public class ImmutableStringReference extends BaseStringReference
    implements ImmutableReference
{

    public ImmutableStringReference(String str)
    {
        this.str = str;
    }

    public static ImmutableStringReference of(StringReference stringReference)
    {
        if(stringReference instanceof ImmutableStringReference)
            return (ImmutableStringReference)stringReference;
        else
            return new ImmutableStringReference(stringReference.getString());
    }

    public String getString()
    {
        return str;
    }

    protected final String str;
}
