// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorDefinition.java

package org.jfree.xml.util;


public class ConstructorDefinition
{

    public ConstructorDefinition(String propertyName, Class type)
    {
        isNull = propertyName == null;
        this.propertyName = propertyName;
        this.type = type;
    }

    public Class getType()
    {
        return type;
    }

    public boolean isNull()
    {
        return isNull;
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    private boolean isNull;
    private String propertyName;
    private Class type;
}
