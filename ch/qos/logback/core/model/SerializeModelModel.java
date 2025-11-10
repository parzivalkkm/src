// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializeModelModel.java

package ch.qos.logback.core.model;

import java.util.Objects;

// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class SerializeModelModel extends Model
{

    public SerializeModelModel()
    {
    }

    protected SerializeModelModel makeNewInstance()
    {
        return new SerializeModelModel();
    }

    public String getFile()
    {
        return file;
    }

    public void setFile(String file)
    {
        this.file = file;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        if(!super.equals(o))
        {
            return false;
        } else
        {
            SerializeModelModel that = (SerializeModelModel)o;
            return Objects.equals(file, that.file);
        }
    }

    public int hashCode()
    {
        return Objects.hash(new Object[] {
            Integer.valueOf(super.hashCode()), file
        });
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0xee714ebdb67L;
    String file;
}
