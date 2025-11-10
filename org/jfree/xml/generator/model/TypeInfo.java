// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInfo.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            Comments

public class TypeInfo
{

    public TypeInfo(String name, Class type)
    {
        if(name == null)
        {
            throw new NullPointerException("Name");
        } else
        {
            this.name = name;
            this.type = type;
            return;
        }
    }

    public Class getType()
    {
        return type;
    }

    public boolean isNullable()
    {
        return nullable;
    }

    public void setNullable(boolean nullable)
    {
        this.nullable = nullable;
    }

    public boolean isConstrained()
    {
        return constrained;
    }

    public void setConstrained(boolean constrained)
    {
        this.constrained = constrained;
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
        return name;
    }

    public Comments getComments()
    {
        return comments;
    }

    public void setComments(Comments comments)
    {
        this.comments = comments;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof TypeInfo))
            return false;
        TypeInfo typeInfo = (TypeInfo)o;
        if(!name.equals(typeInfo.name))
            return false;
        return type.equals(typeInfo.type);
    }

    public int hashCode()
    {
        int result = name.hashCode();
        result = 29 * result + type.hashCode();
        result = 29 * result + (nullable ? 1 : 0);
        result = 29 * result + (constrained ? 1 : 0);
        result = 29 * result + (description == null ? 0 : description.hashCode());
        return result;
    }

    private String name;
    private Class type;
    private boolean nullable;
    private boolean constrained;
    private String description;
    private Comments comments;
}
