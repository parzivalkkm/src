// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppenderRefModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class AppenderRefModel extends Model
{

    public AppenderRefModel()
    {
    }

    protected AppenderRefModel makeNewInstance()
    {
        return new AppenderRefModel();
    }

    protected void mirror(Model that)
    {
        AppenderRefModel actual = (AppenderRefModel)that;
        super.mirror(actual);
        ref = actual.ref;
    }

    public String getRef()
    {
        return ref;
    }

    public void setRef(String ref)
    {
        this.ref = ref;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            ref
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
            AppenderRefModel other = (AppenderRefModel)obj;
            return Objects.equals(ref, other.ref);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x48b39ede1e9b64fbL;
    String ref;
}
