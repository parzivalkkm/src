// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyInfo.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            TypeInfo, PropertyType

public class PropertyInfo extends TypeInfo
{

    public PropertyInfo(String name, Class type)
    {
        super(name, type);
        propertyType = PropertyType.ELEMENT;
    }

    public boolean isPreserve()
    {
        return preserve;
    }

    public void setPreserve(boolean preserve)
    {
        this.preserve = preserve;
    }

    public PropertyType getPropertyType()
    {
        return propertyType;
    }

    public void setPropertyType(PropertyType propertyType)
    {
        if(propertyType == null)
        {
            throw new NullPointerException();
        } else
        {
            this.propertyType = propertyType;
            return;
        }
    }

    public String getXmlHandler()
    {
        return xmlHandler;
    }

    public void setXmlHandler(String xmlHandler)
    {
        this.xmlHandler = xmlHandler;
    }

    public String getXmlName()
    {
        return xmlName;
    }

    public void setXmlName(String xmlName)
    {
        this.xmlName = xmlName;
    }

    public boolean isReadMethodAvailable()
    {
        return readMethodAvailable;
    }

    public void setReadMethodAvailable(boolean readMethodAvailable)
    {
        this.readMethodAvailable = readMethodAvailable;
    }

    public boolean isWriteMethodAvailable()
    {
        return writeMethodAvailable;
    }

    public void setWriteMethodAvailable(boolean writeMethodAvailable)
    {
        this.writeMethodAvailable = writeMethodAvailable;
    }

    private boolean preserve;
    private boolean readMethodAvailable;
    private boolean writeMethodAvailable;
    private PropertyType propertyType;
    private String xmlName;
    private String xmlHandler;
}
