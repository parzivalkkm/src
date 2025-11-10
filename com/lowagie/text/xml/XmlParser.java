// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import com.lowagie.text.DocListener;
import com.lowagie.text.ExceptionConverter;
import java.io.*;
import java.util.HashMap;
import javax.xml.parsers.*;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

// Referenced classes of package com.lowagie.text.xml:
//            SAXiTextHandler, SAXmyHandler, TagMap

public class XmlParser
{

    public XmlParser()
    {
        try
        {
            parser = SAXParserFactory.newInstance().newSAXParser();
        }
        catch(ParserConfigurationException parserconfigurationexception)
        {
            throw new ExceptionConverter(parserconfigurationexception);
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
    }

    public void go(DocListener doclistener, InputSource inputsource)
    {
        try
        {
            parser.parse(inputsource, new SAXiTextHandler(doclistener));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, InputSource inputsource, String s)
    {
        try
        {
            parser.parse(inputsource, new SAXmyHandler(doclistener, new TagMap(s)));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, InputSource inputsource, InputStream inputstream)
    {
        try
        {
            parser.parse(inputsource, new SAXmyHandler(doclistener, new TagMap(inputstream)));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, InputSource inputsource, HashMap hashmap)
    {
        try
        {
            parser.parse(inputsource, new SAXmyHandler(doclistener, hashmap));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, String s)
    {
        try
        {
            parser.parse(s, new SAXiTextHandler(doclistener));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, String s, String s1)
    {
        try
        {
            parser.parse(s, new SAXmyHandler(doclistener, new TagMap(s1)));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void go(DocListener doclistener, String s, HashMap hashmap)
    {
        try
        {
            parser.parse(s, new SAXmyHandler(doclistener, hashmap));
        }
        catch(SAXException saxexception)
        {
            throw new ExceptionConverter(saxexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static void parse(DocListener doclistener, InputSource inputsource)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, inputsource);
    }

    public static void parse(DocListener doclistener, InputSource inputsource, String s)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, inputsource, s);
    }

    public static void parse(DocListener doclistener, InputSource inputsource, HashMap hashmap)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, inputsource, hashmap);
    }

    public static void parse(DocListener doclistener, String s)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, s);
    }

    public static void parse(DocListener doclistener, String s, String s1)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, s, s1);
    }

    public static void parse(DocListener doclistener, String s, HashMap hashmap)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, s, hashmap);
    }

    public static void parse(DocListener doclistener, InputStream inputstream)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(inputstream));
    }

    public static void parse(DocListener doclistener, InputStream inputstream, String s)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(inputstream), s);
    }

    public static void parse(DocListener doclistener, InputStream inputstream, HashMap hashmap)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(inputstream), hashmap);
    }

    public static void parse(DocListener doclistener, Reader reader)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(reader));
    }

    public static void parse(DocListener doclistener, Reader reader, String s)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(reader), s);
    }

    public static void parse(DocListener doclistener, Reader reader, HashMap hashmap)
    {
        XmlParser xmlparser = new XmlParser();
        xmlparser.go(doclistener, new InputSource(reader), hashmap);
    }

    protected SAXParser parser;
}
