// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyKind.java

package com.sun.xml.bind.v2.model.core;


public final class PropertyKind extends Enum
{

    public static PropertyKind[] values()
    {
        return (PropertyKind[])$VALUES.clone();
    }

    public static PropertyKind valueOf(String name)
    {
        return (PropertyKind)Enum.valueOf(com/sun/xml/bind/v2/model/core/PropertyKind, name);
    }

    private PropertyKind(String s, int i, boolean canHaveExpectedContentType, boolean isOrdered, int propertyIndex)
    {
        super(s, i);
        canHaveXmlMimeType = canHaveExpectedContentType;
        this.isOrdered = isOrdered;
        this.propertyIndex = propertyIndex;
    }

    public static final PropertyKind VALUE;
    public static final PropertyKind ATTRIBUTE;
    public static final PropertyKind ELEMENT;
    public static final PropertyKind REFERENCE;
    public static final PropertyKind MAP;
    public final boolean canHaveXmlMimeType;
    public final boolean isOrdered;
    public final int propertyIndex;
    private static final PropertyKind $VALUES[];

    static 
    {
        VALUE = new PropertyKind("VALUE", 0, true, false, 0x7fffffff);
        ATTRIBUTE = new PropertyKind("ATTRIBUTE", 1, false, false, 0x7fffffff);
        ELEMENT = new PropertyKind("ELEMENT", 2, true, true, 0);
        REFERENCE = new PropertyKind("REFERENCE", 3, false, true, 1);
        MAP = new PropertyKind("MAP", 4, false, true, 2);
        $VALUES = (new PropertyKind[] {
            VALUE, ATTRIBUTE, ELEMENT, REFERENCE, MAP
        });
    }
}
