// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncludeModel.java

package ch.qos.logback.core.model;

import ch.qos.logback.core.joran.spi.ElementPath;

// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class IncludeModel extends Model
{

    public IncludeModel()
    {
    }

    public String getOptional()
    {
        return optional;
    }

    public void setOptional(String optional)
    {
        this.optional = optional;
    }

    public String getFile()
    {
        return file;
    }

    public void setFile(String file)
    {
        this.file = file;
    }

    public String getUrl()
    {
        return url;
    }

    public void setUrl(String url)
    {
        this.url = url;
    }

    public String getResource()
    {
        return resource;
    }

    public void setResource(String resource)
    {
        this.resource = resource;
    }

    private static final long serialVersionUID = 0x9656454861d416e9L;
    String optional;
    String file;
    String url;
    String resource;
    ElementPath elementPath;
}
