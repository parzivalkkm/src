// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEntry.java

package com.google.common.collect;

import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            AbstractMapEntry

class ImmutableEntry extends AbstractMapEntry
    implements Serializable
{

    ImmutableEntry(Object key, Object value)
    {
        this.key = key;
        this.value = value;
    }

    public final Object getKey()
    {
        return key;
    }

    public final Object getValue()
    {
        return value;
    }

    public final Object setValue(Object value)
    {
        throw new UnsupportedOperationException();
    }

    final Object key;
    final Object value;
    private static final long serialVersionUID = 0L;
}
