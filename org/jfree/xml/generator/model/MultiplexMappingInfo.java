// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiplexMappingInfo.java

package org.jfree.xml.generator.model;

import java.util.Arrays;

// Referenced classes of package org.jfree.xml.generator.model:
//            TypeInfo, Comments

public class MultiplexMappingInfo
{

    public MultiplexMappingInfo(Class baseClass)
    {
        this(baseClass, "type");
    }

    public MultiplexMappingInfo(Class baseClass, String typeAttribute)
    {
        if(baseClass == null)
            throw new NullPointerException("BaseClass");
        if(typeAttribute == null)
        {
            throw new NullPointerException("TypeAttribute");
        } else
        {
            this.baseClass = baseClass;
            this.typeAttribute = typeAttribute;
            return;
        }
    }

    public Class getBaseClass()
    {
        return baseClass;
    }

    public String getTypeAttribute()
    {
        return typeAttribute;
    }

    public TypeInfo[] getChildClasses()
    {
        return childClasses;
    }

    public void setChildClasses(TypeInfo childClasses[])
    {
        this.childClasses = childClasses;
    }

    public Comments getComments()
    {
        return comments;
    }

    public void setComments(Comments comments)
    {
        this.comments = comments;
    }

    public String getSource()
    {
        return source;
    }

    public void setSource(String source)
    {
        this.source = source;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof MultiplexMappingInfo))
            return false;
        MultiplexMappingInfo multiplexMappingInfo = (MultiplexMappingInfo)o;
        if(!baseClass.equals(multiplexMappingInfo.baseClass))
            return false;
        if(!Arrays.equals(childClasses, multiplexMappingInfo.childClasses))
            return false;
        return typeAttribute.equals(multiplexMappingInfo.typeAttribute);
    }

    public int hashCode()
    {
        int result = baseClass.hashCode();
        result = 29 * result + typeAttribute.hashCode();
        return result;
    }

    private Class baseClass;
    private String typeAttribute;
    private TypeInfo childClasses[];
    private Comments comments;
    private String source;
}
