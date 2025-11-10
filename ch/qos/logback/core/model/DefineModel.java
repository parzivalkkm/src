// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefineModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            NamedComponentModel, Model, ComponentModel

public class DefineModel extends NamedComponentModel
{

    public DefineModel()
    {
    }

    protected DefineModel makeNewInstance()
    {
        return new DefineModel();
    }

    protected void mirror(Model that)
    {
        DefineModel actual = (DefineModel)that;
        super.mirror(actual);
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

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            scopeStr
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
            DefineModel other = (DefineModel)obj;
            return Objects.equals(scopeStr, other.scopeStr);
        }
    }

    protected volatile NamedComponentModel makeNewInstance()
    {
        return makeNewInstance();
    }

    protected volatile ComponentModel makeNewInstance()
    {
        return makeNewInstance();
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x562d14ff86cabad9L;
    String scopeStr;
}
