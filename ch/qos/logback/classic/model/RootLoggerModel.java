// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootLoggerModel.java

package ch.qos.logback.classic.model;

import ch.qos.logback.core.model.Model;
import java.util.Objects;

public class RootLoggerModel extends Model
{

    public RootLoggerModel()
    {
    }

    protected RootLoggerModel makeNewInstance()
    {
        return new RootLoggerModel();
    }

    protected void mirror(Model that)
    {
        RootLoggerModel actual = (RootLoggerModel)that;
        super.mirror(actual);
        level = actual.level;
    }

    public String getLevel()
    {
        return level;
    }

    public void setLevel(String level)
    {
        this.level = level;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            level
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
            RootLoggerModel other = (RootLoggerModel)obj;
            return Objects.equals(level, other.level);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0xd8fbb6463857bc91L;
    String level;
}
