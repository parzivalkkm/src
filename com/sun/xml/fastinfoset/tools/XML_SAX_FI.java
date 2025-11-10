// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML_SAX_FI.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.sax.SAXDocumentSerializer;
import java.io.*;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            TransformInputOutput

public class XML_SAX_FI extends TransformInputOutput
{

    public XML_SAX_FI()
    {
    }

    public void parse(InputStream xml, OutputStream finf, String workingDirectory)
        throws Exception
    {
        SAXParser saxParser = getParser();
        SAXDocumentSerializer documentSerializer = getSerializer(finf);
        XMLReader reader = saxParser.getXMLReader();
        reader.setProperty("http://xml.org/sax/properties/lexical-handler", documentSerializer);
        reader.setContentHandler(documentSerializer);
        if(workingDirectory != null)
            reader.setEntityResolver(createRelativePathResolver(workingDirectory));
        reader.parse(new InputSource(xml));
    }

    public void parse(InputStream xml, OutputStream finf)
        throws Exception
    {
        parse(xml, finf, null);
    }

    public void convert(Reader reader, OutputStream finf)
        throws Exception
    {
        InputSource is = new InputSource(reader);
        SAXParser saxParser = getParser();
        SAXDocumentSerializer documentSerializer = getSerializer(finf);
        saxParser.setProperty("http://xml.org/sax/properties/lexical-handler", documentSerializer);
        saxParser.parse(is, documentSerializer);
    }

    private SAXParser getParser()
    {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        saxParserFactory.setNamespaceAware(true);
        try
        {
            return saxParserFactory.newSAXParser();
        }
        catch(Exception e)
        {
            return null;
        }
    }

    private SAXDocumentSerializer getSerializer(OutputStream finf)
    {
        SAXDocumentSerializer documentSerializer = new SAXDocumentSerializer();
        documentSerializer.setOutputStream(finf);
        return documentSerializer;
    }

    public static void main(String args[])
        throws Exception
    {
        XML_SAX_FI s = new XML_SAX_FI();
        s.parse(args);
    }
}
