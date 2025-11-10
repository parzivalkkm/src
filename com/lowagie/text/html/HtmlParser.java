// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import com.lowagie.text.DocListener;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.xml.XmlParser;
import java.io.*;
import javax.xml.parsers.SAXParser;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

// Referenced classes of package com.lowagie.text.html:
//            SAXmyHtmlHandler

public class HtmlParser extends XmlParser
{

    public HtmlParser()
    {
    }

    public void go(DocListener doclistener, InputSource inputsource)
    {
        try
        {
            parser.parse(inputsource, new SAXmyHtmlHandler(doclistener));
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
        HtmlParser htmlparser = new HtmlParser();
        htmlparser.go(doclistener, inputsource);
    }

    public void go(DocListener doclistener, String s)
    {
        try
        {
            parser.parse(s, new SAXmyHtmlHandler(doclistener));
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

    public static void parse(DocListener doclistener, String s)
    {
        HtmlParser htmlparser = new HtmlParser();
        htmlparser.go(doclistener, s);
    }

    public void go(DocListener doclistener, InputStream inputstream)
    {
        try
        {
            parser.parse(new InputSource(inputstream), new SAXmyHtmlHandler(doclistener));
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

    public static void parse(DocListener doclistener, InputStream inputstream)
    {
        HtmlParser htmlparser = new HtmlParser();
        htmlparser.go(doclistener, new InputSource(inputstream));
    }

    public void go(DocListener doclistener, Reader reader)
    {
        try
        {
            parser.parse(new InputSource(reader), new SAXmyHtmlHandler(doclistener));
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

    public static void parse(DocListener doclistener, Reader reader)
    {
        HtmlParser htmlparser = new HtmlParser();
        htmlparser.go(doclistener, new InputSource(reader));
    }
}
