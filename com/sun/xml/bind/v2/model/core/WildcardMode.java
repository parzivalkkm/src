// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardMode.java

package com.sun.xml.bind.v2.model.core;


public final class WildcardMode extends Enum
{

    public static WildcardMode[] values()
    {
        return (WildcardMode[])$VALUES.clone();
    }

    public static WildcardMode valueOf(String name)
    {
        return (WildcardMode)Enum.valueOf(com/sun/xml/bind/v2/model/core/WildcardMode, name);
    }

    private WildcardMode(String s, int i, boolean allowDom, boolean allowTypedObject)
    {
        super(s, i);
        this.allowDom = allowDom;
        this.allowTypedObject = allowTypedObject;
    }

    public static final WildcardMode STRICT;
    public static final WildcardMode SKIP;
    public static final WildcardMode LAX;
    public final boolean allowDom;
    public final boolean allowTypedObject;
    private static final WildcardMode $VALUES[];

    static 
    {
        STRICT = new WildcardMode("STRICT", 0, false, true);
        SKIP = new WildcardMode("SKIP", 1, true, false);
        LAX = new WildcardMode("LAX", 2, true, true);
        $VALUES = (new WildcardMode[] {
            STRICT, SKIP, LAX
        });
    }
}
