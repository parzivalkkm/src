// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyDefinition.java

package org.jfree.xml.util;


public class PropertyDefinition
{

    public PropertyDefinition(String propertyName, String elementName)
    {
        this.elementName = elementName;
        this.propertyName = propertyName;
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    public String getElementName()
    {
        return elementName;
    }

    private String propertyName;
    private String elementName;
}
