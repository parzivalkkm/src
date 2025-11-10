// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupDefinition.java

package org.jfree.xml.util;


public class LookupDefinition
{

    public LookupDefinition(String propertyName, String registryKey)
    {
        this.propertyName = propertyName;
        this.registryKey = registryKey;
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    public String getRegistryKey()
    {
        return registryKey;
    }

    private String propertyName;
    private String registryKey;
}
