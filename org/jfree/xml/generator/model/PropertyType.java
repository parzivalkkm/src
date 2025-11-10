// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyType.java

package org.jfree.xml.generator.model;


public final class PropertyType
{

    private PropertyType(String name)
    {
        myName = name;
    }

    public String toString()
    {
        return myName;
    }

    public static final PropertyType ATTRIBUTE = new PropertyType("ATTRIBUTE");
    public static final PropertyType ELEMENT = new PropertyType("ELEMENT");
    public static final PropertyType LOOKUP = new PropertyType("LOOKUP");
    private final String myName;

}
