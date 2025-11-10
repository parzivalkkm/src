// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.*;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

// Referenced classes of package org.xml.sax.helpers:
//            ParserAdapter, SecuritySupport, NewInstance, ParserFactory

public final class XMLReaderFactory
{

    private XMLReaderFactory()
    {
    }

    public static XMLReader createXMLReader()
        throws SAXException
    {
        String s = null;
        SecuritySupport securitysupport = SecuritySupport.getInstance();
        ClassLoader classloader = NewInstance.getClassLoader();
        try
        {
            s = securitysupport.getSystemProperty("org.xml.sax.driver");
        }
        catch(Exception exception) { }
        if(s == null)
        {
            String s1 = "META-INF/services/org.xml.sax.driver";
            java.io.InputStream inputstream = null;
            ClassLoader classloader1 = securitysupport.getContextClassLoader();
            if(classloader1 != null)
            {
                inputstream = securitysupport.getResourceAsStream(classloader1, s1);
                if(inputstream == null)
                {
                    ClassLoader classloader2 = (org.xml.sax.helpers.XMLReaderFactory.class).getClassLoader();
                    inputstream = securitysupport.getResourceAsStream(classloader2, s1);
                }
            } else
            {
                ClassLoader classloader3 = (org.xml.sax.helpers.XMLReaderFactory.class).getClassLoader();
                inputstream = securitysupport.getResourceAsStream(classloader3, s1);
            }
            if(inputstream != null)
            {
                BufferedReader bufferedreader;
                try
                {
                    bufferedreader = new BufferedReader(new InputStreamReader(inputstream, "UTF-8"), 80);
                }
                catch(UnsupportedEncodingException unsupportedencodingexception)
                {
                    bufferedreader = new BufferedReader(new InputStreamReader(inputstream), 80);
                }
                try
                {
                    s = bufferedreader.readLine();
                }
                catch(Exception exception2) { }
                finally
                {
                    try
                    {
                        bufferedreader.close();
                    }
                    catch(IOException ioexception) { }
                }
            }
        }
        if(s == null)
            s = "org.apache.xerces.parsers.SAXParser";
        if(s != null)
            return loadClass(classloader, s);
        try
        {
            return new ParserAdapter(ParserFactory.makeParser());
        }
        catch(Exception exception1)
        {
            throw new SAXException("Can't create default XMLReader; is system property org.xml.sax.driver set?");
        }
    }

    public static XMLReader createXMLReader(String s)
        throws SAXException
    {
        return loadClass(NewInstance.getClassLoader(), s);
    }

    private static XMLReader loadClass(ClassLoader classloader, String s)
        throws SAXException
    {
        try
        {
            return (XMLReader)NewInstance.newInstance(classloader, s);
        }
        catch(ClassNotFoundException classnotfoundexception)
        {
            throw new SAXException("SAX2 driver class " + s + " not found", classnotfoundexception);
        }
        catch(IllegalAccessException illegalaccessexception)
        {
            throw new SAXException("SAX2 driver class " + s + " found but cannot be loaded", illegalaccessexception);
        }
        catch(InstantiationException instantiationexception)
        {
            throw new SAXException("SAX2 driver class " + s + " loaded but cannot be instantiated (no empty public constructor?)", instantiationexception);
        }
        catch(ClassCastException classcastexception)
        {
            throw new SAXException("SAX2 driver class " + s + " does not implement XMLReader", classcastexception);
        }
    }

    private static final String property = "org.xml.sax.driver";
    private static final int DEFAULT_LINE_LENGTH = 80;
}
