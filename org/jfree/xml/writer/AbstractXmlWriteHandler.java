// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXmlWriteHandler.java

package org.jfree.xml.writer;


// Referenced classes of package org.jfree.xml.writer:
//            XmlWriteHandler, RootXmlWriteHandler

public abstract class AbstractXmlWriteHandler
    implements XmlWriteHandler
{

    public AbstractXmlWriteHandler()
    {
    }

    public RootXmlWriteHandler getRootHandler()
    {
        return rootHandler;
    }

    public void setRootHandler(RootXmlWriteHandler rootHandler)
    {
        this.rootHandler = rootHandler;
    }

    private RootXmlWriteHandler rootHandler;
}
