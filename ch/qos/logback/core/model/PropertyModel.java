// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            NamedModel, Model

public class PropertyModel extends NamedModel
{

    public PropertyModel()
    {
    }

    protected PropertyModel makeNewInstance()
    {
        return new PropertyModel();
    }

    protected void mirror(Model that)
    {
        PropertyModel actual = (PropertyModel)that;
        super.mirror(actual);
        value = actual.value;
        scopeStr = actual.scopeStr;
        file = actual.file;
        resource = actual.resource;
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    public String getScopeStr()
    {
        return scopeStr;
    }

    public void setScopeStr(String scopeStr)
    {
        this.scopeStr = scopeStr;
    }

    public String getFile()
    {
        return file;
    }

    public void setFile(String file)
    {
        this.file = file;
    }

    public String getResource()
    {
        return resource;
    }

    public void setResource(String resource)
    {
        this.resource = resource;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            file, resource, scopeStr, value
        });
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            PropertyModel other = (PropertyModel)obj;
            return Objects.equals(file, other.file) && Objects.equals(resource, other.resource) && Objects.equals(scopeStr, other.scopeStr) && Objects.equals(value, other.value);
        }
    }

    protected volatile NamedModel makeNewInstance()
    {
        return makeNewInstance();
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x14bc620bcb4c2f54L;
    String value;
    String scopeStr;
    String file;
    String resource;
}
