// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            NamedModel, Model

public class ParamModel extends NamedModel
{

    public ParamModel()
    {
    }

    protected ParamModel makeNewInstance()
    {
        return new ParamModel();
    }

    protected void mirror(Model that)
    {
        ParamModel actual = (ParamModel)that;
        super.mirror(actual);
        value = actual.value;
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            value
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
            ParamModel other = (ParamModel)obj;
            return Objects.equals(value, other.value);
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

    private static final long serialVersionUID = 0xccaf632d8ce33745L;
    String value;
}
