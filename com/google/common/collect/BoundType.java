// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundType.java

package com.google.common.collect;


public final class BoundType extends Enum
{

    public static BoundType[] values()
    {
        return (BoundType[])$VALUES.clone();
    }

    public static BoundType valueOf(String name)
    {
        return (BoundType)Enum.valueOf(com/google/common/collect/BoundType, name);
    }

    private BoundType(String s, int i, boolean inclusive)
    {
        super(s, i);
        this.inclusive = inclusive;
    }

    static BoundType forBoolean(boolean inclusive)
    {
        return inclusive ? CLOSED : OPEN;
    }

    BoundType flip()
    {
        return forBoolean(!inclusive);
    }

    public static final BoundType OPEN;
    public static final BoundType CLOSED;
    final boolean inclusive;
    private static final BoundType $VALUES[];

    static 
    {
        OPEN = new BoundType("OPEN", 0, false);
        CLOSED = new BoundType("CLOSED", 1, true);
        $VALUES = (new BoundType[] {
            OPEN, CLOSED
        });
    }
}
