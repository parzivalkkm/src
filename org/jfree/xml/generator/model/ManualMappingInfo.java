// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManualMappingInfo.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            Comments

public class ManualMappingInfo
{

    public ManualMappingInfo(Class baseClass, Class readHandler, Class writeHandler)
    {
        this.baseClass = baseClass;
        this.readHandler = readHandler;
        this.writeHandler = writeHandler;
    }

    public Class getBaseClass()
    {
        return baseClass;
    }

    public Class getReadHandler()
    {
        return readHandler;
    }

    public Class getWriteHandler()
    {
        return writeHandler;
    }

    public Comments getComments()
    {
        return comments;
    }

    public void setComments(Comments comments)
    {
        this.comments = comments;
    }

    public String getSource()
    {
        return source;
    }

    public void setSource(String source)
    {
        this.source = source;
    }

    private Class baseClass;
    private Class readHandler;
    private Class writeHandler;
    private Comments comments;
    private String source;
}
