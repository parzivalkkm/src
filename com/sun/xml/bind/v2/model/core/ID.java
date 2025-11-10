// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ID.java

package com.sun.xml.bind.v2.model.core;


public final class ID extends Enum
{

    public static ID[] values()
    {
        return (ID[])$VALUES.clone();
    }

    public static ID valueOf(String name)
    {
        return (ID)Enum.valueOf(com/sun/xml/bind/v2/model/core/ID, name);
    }

    private ID(String s, int i)
    {
        super(s, i);
    }

    public static final ID ID;
    public static final ID IDREF;
    public static final ID NONE;
    private static final ID $VALUES[];

    static 
    {
        ID = new ID("ID", 0);
        IDREF = new ID("IDREF", 1);
        NONE = new ID("NONE", 2);
        $VALUES = (new ID[] {
            ID, IDREF, NONE
        });
    }
}
