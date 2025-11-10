// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemovalNotification.java

package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.AbstractMap;

// Referenced classes of package com.google.common.cache:
//            RemovalCause

public final class RemovalNotification extends java.util.AbstractMap.SimpleImmutableEntry
{

    public static RemovalNotification create(Object key, Object value, RemovalCause cause)
    {
        return new RemovalNotification(key, value, cause);
    }

    private RemovalNotification(Object key, Object value, RemovalCause cause)
    {
        super(key, value);
        this.cause = (RemovalCause)Preconditions.checkNotNull(cause);
    }

    public RemovalCause getCause()
    {
        return cause;
    }

    public boolean wasEvicted()
    {
        return cause.wasEvicted();
    }

    private final RemovalCause cause;
    private static final long serialVersionUID = 0L;
}
