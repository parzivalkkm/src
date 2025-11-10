// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64ReadHandler.java

package org.jfree.xml.parser;

import java.io.*;
import org.jfree.xml.util.Base64;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml.parser:
//            AbstractXmlReadHandler, XmlReaderException

/**
 * @deprecated Class Base64ReadHandler is deprecated
 */

public class Base64ReadHandler extends AbstractXmlReadHandler
{

    public Base64ReadHandler()
    {
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        encodedObject = new String(ch, start, length);
    }

    public Object getObject()
        throws XmlReaderException
    {
        ObjectInputStream in;
        byte bytes[] = Base64.decode(encodedObject.toCharArray());
        in = new ObjectInputStream(new ByteArrayInputStream(bytes));
        return in.readObject();
        IOException e;
        e;
        throw new XmlReaderException("Can't read class for <" + getTagName() + ">", e);
        e;
        throw new XmlReaderException("Class not found for <" + getTagName() + ">", e);
    }

    private String encodedObject;
}
