// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamedModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            Model, INamedModel

public class NamedModel extends Model
    implements INamedModel
{

    public NamedModel()
    {
    }

    protected NamedModel makeNewInstance()
    {
        return new NamedModel();
    }

    protected void mirror(Model that)
    {
        NamedModel actual = (NamedModel)that;
        super.mirror(actual);
        name = actual.name;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            name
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
            NamedModel other = (NamedModel)obj;
            return Objects.equals(name, other.name);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x3143b68ad98ab187L;
    String name;
}
