// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManualMappingDefinition.java

package org.jfree.xml.util;


public class ManualMappingDefinition
{

    public ManualMappingDefinition(Class baseClass, String readHandler, String writeHandler)
    {
        if(baseClass == null)
            throw new NullPointerException("BaseClass must not be null");
        if(readHandler == null && writeHandler == null)
        {
            throw new NullPointerException("At least one of readHandler or writeHandler must be defined.");
        } else
        {
            this.baseClass = baseClass;
            this.readHandler = readHandler;
            this.writeHandler = writeHandler;
            return;
        }
    }

    public Class getBaseClass()
    {
        return baseClass;
    }

    public String getReadHandler()
    {
        return readHandler;
    }

    public String getWriteHandler()
    {
        return writeHandler;
    }

    private Class baseClass;
    private String readHandler;
    private String writeHandler;
}
