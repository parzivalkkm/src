// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiplexMappingEntry.java

package org.jfree.xml.util;


public class MultiplexMappingEntry
{

    public MultiplexMappingEntry(String attributeValue, String targetClass)
    {
        this.attributeValue = attributeValue;
        this.targetClass = targetClass;
    }

    public String getAttributeValue()
    {
        return attributeValue;
    }

    public String getTargetClass()
    {
        return targetClass;
    }

    private String attributeValue;
    private String targetClass;
}
