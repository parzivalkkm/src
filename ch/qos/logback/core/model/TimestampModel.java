// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimestampModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            NamedModel, Model

public class TimestampModel extends NamedModel
{

    public TimestampModel()
    {
    }

    protected TimestampModel makeNewInstance()
    {
        return new TimestampModel();
    }

    protected void mirror(Model that)
    {
        TimestampModel actual = (TimestampModel)that;
        super.mirror(actual);
        datePattern = actual.datePattern;
        timeReference = actual.timeReference;
        scopeStr = actual.scopeStr;
    }

    public String getKey()
    {
        return getName();
    }

    public void setKey(String key)
    {
        setName(key);
    }

    public String getDatePattern()
    {
        return datePattern;
    }

    public void setDatePattern(String datePattern)
    {
        this.datePattern = datePattern;
    }

    public String getTimeReference()
    {
        return timeReference;
    }

    public void setTimeReference(String timeReference)
    {
        this.timeReference = timeReference;
    }

    public String getScopeStr()
    {
        return scopeStr;
    }

    public void setScopeStr(String scopeStr)
    {
        this.scopeStr = scopeStr;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            datePattern, scopeStr, timeReference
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
            TimestampModel other = (TimestampModel)obj;
            return Objects.equals(datePattern, other.datePattern) && Objects.equals(scopeStr, other.scopeStr) && Objects.equals(timeReference, other.timeReference);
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

    private static final long serialVersionUID = 0x1d18d0dce3c7b08aL;
    public static final String CONTEXT_BIRTH = "contextBirth";
    String datePattern;
    String timeReference;
    String scopeStr;
}
