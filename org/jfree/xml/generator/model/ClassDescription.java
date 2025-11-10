// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDescription.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            PropertyInfo, TypeInfo, Comments

public class ClassDescription
{

    public ClassDescription(Class objectClass)
    {
        if(objectClass == null)
        {
            throw new NullPointerException();
        } else
        {
            this.objectClass = objectClass;
            return;
        }
    }

    public PropertyInfo[] getProperties()
    {
        return properties;
    }

    public void setProperties(PropertyInfo properties[])
    {
        this.properties = properties;
    }

    public Class getObjectClass()
    {
        return objectClass;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getName()
    {
        if(getObjectClass() == null)
            return null;
        else
            return getObjectClass().getName();
    }

    public Class getSuperClass()
    {
        return superClass;
    }

    public void setSuperClass(Class superClass)
    {
        this.superClass = superClass;
    }

    public boolean isPreserve()
    {
        return preserve;
    }

    public void setPreserve(boolean preserve)
    {
        this.preserve = preserve;
    }

    public String getRegisterKey()
    {
        return registerKey;
    }

    public void setRegisterKey(String registerKey)
    {
        this.registerKey = registerKey;
    }

    public TypeInfo[] getConstructorDescription()
    {
        return constructorDescription;
    }

    public void setConstructorDescription(TypeInfo constructorDescription[])
    {
        this.constructorDescription = constructorDescription;
    }

    public PropertyInfo getProperty(String name)
    {
        if(properties == null)
            return null;
        for(int i = 0; i < properties.length; i++)
            if(properties[i].getName().equals(name))
                return properties[i];

        return null;
    }

    public boolean isUndefined()
    {
        if(properties != null && properties.length > 0)
            return false;
        if(isPreserve())
            return false;
        if(getRegisterKey() != null)
            return false;
        return getConstructorDescription() == null || getConstructorDescription().length <= 0;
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

    private PropertyInfo properties[];
    private TypeInfo constructorDescription[];
    private Class objectClass;
    private String description;
    private String registerKey;
    private Class superClass;
    private boolean preserve;
    private Comments comments;
    private String source;
}
