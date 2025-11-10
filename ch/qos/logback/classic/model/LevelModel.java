// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevelModel.java

package ch.qos.logback.classic.model;

import ch.qos.logback.core.model.Model;
import java.util.Objects;

public class LevelModel extends Model
{

    public LevelModel()
    {
    }

    protected LevelModel makeNewInstance()
    {
        return new LevelModel();
    }

    protected void mirror(Model that)
    {
        LevelModel actual = (LevelModel)that;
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
            LevelModel other = (LevelModel)obj;
            return Objects.equals(value, other.value);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x9add6c05ed0a9e3cL;
    String value;
}
