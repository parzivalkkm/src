// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.ext;

import java.io.IOException;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.xml.sax.ext:
//            LexicalHandler, DeclHandler, EntityResolver2

public class DefaultHandler2 extends DefaultHandler
    implements LexicalHandler, DeclHandler, EntityResolver2
{

    public DefaultHandler2()
    {
    }

    public void startCDATA()
        throws SAXException
    {
    }

    public void endCDATA()
        throws SAXException
    {
    }

    public void startDTD(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void endDTD()
        throws SAXException
    {
    }

    public void startEntity(String s)
        throws SAXException
    {
    }

    public void endEntity(String s)
        throws SAXException
    {
    }

    public void comment(char ac[], int i, int j)
        throws SAXException
    {
    }

    public void attributeDecl(String s, String s1, String s2, String s3, String s4)
        throws SAXException
    {
    }

    public void elementDecl(String s, String s1)
        throws SAXException
    {
    }

    public void externalEntityDecl(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void internalEntityDecl(String s, String s1)
        throws SAXException
    {
    }

    public InputSource getExternalSubset(String s, String s1)
        throws SAXException, IOException
    {
        return null;
    }

    public InputSource resolveEntity(String s, String s1, String s2, String s3)
        throws SAXException, IOException
    {
        return null;
    }

    public InputSource resolveEntity(String s, String s1)
        throws SAXException, IOException
    {
        return resolveEntity(null, s, null, s1);
    }
}
