// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsertFromJNDIModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class InsertFromJNDIModel extends Model
{

    public InsertFromJNDIModel()
    {
    }

    protected InsertFromJNDIModel makeNewInstance()
    {
        return new InsertFromJNDIModel();
    }

    protected void mirror(Model that)
    {
        InsertFromJNDIModel actual = (InsertFromJNDIModel)that;
        super.mirror(actual);
        as = actual.as;
        envEntryName = actual.envEntryName;
        scopeStr = actual.scopeStr;
    }

    public String getScopeStr()
    {
        return scopeStr;
    }

    public void setScopeStr(String scopeStr)
    {
        this.scopeStr = scopeStr;
    }

    public String getAs()
    {
        return as;
    }

    public void setAs(String as)
    {
        this.as = as;
    }

    public String getEnvEntryName()
    {
        return envEntryName;
    }

    public void setEnvEntryName(String envEntryName)
    {
        this.envEntryName = envEntryName;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            as, envEntryName, scopeStr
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
            InsertFromJNDIModel other = (InsertFromJNDIModel)obj;
            return Objects.equals(as, other.as) && Objects.equals(envEntryName, other.envEntryName) && Objects.equals(scopeStr, other.scopeStr);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x93b4d5160c815aabL;
    public static final String ENV_ENTRY_NAME_ATTR = "env-entry-name";
    public static final String AS_ATTR = "as";
    String as;
    String envEntryName;
    String scopeStr;
}
