// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeDefinition.java

package org.jfree.xml.util;

import org.jfree.xml.attributehandlers.AttributeHandler;

public class AttributeDefinition
{

    public AttributeDefinition(String propertyName, String attributeName, AttributeHandler handler)
    {
        this.propertyName = propertyName;
        this.attributeName = attributeName;
        this.handler = handler;
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    public String getAttributeName()
    {
        return attributeName;
    }

    public AttributeHandler getHandler()
    {
        return handler;
    }

    private String attributeName;
    private AttributeHandler handler;
    private String propertyName;
}
