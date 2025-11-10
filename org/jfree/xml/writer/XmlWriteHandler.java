// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlWriteHandler.java

package org.jfree.xml.writer;

import java.io.IOException;

// Referenced classes of package org.jfree.xml.writer:
//            XMLWriterException, RootXmlWriteHandler, XMLWriter

public interface XmlWriteHandler
{

    public abstract RootXmlWriteHandler getRootHandler();

    public abstract void setRootHandler(RootXmlWriteHandler rootxmlwritehandler);

    public abstract void write(String s, Object obj, XMLWriter xmlwriter, String s1, String s2)
        throws IOException, XMLWriterException;
}
