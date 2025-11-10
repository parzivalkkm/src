// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FI_StAX_SAX_Or_XML_SAX_SAXEvent.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.Decoder;
import com.sun.xml.fastinfoset.sax.Properties;
import com.sun.xml.fastinfoset.stax.StAXDocumentParser;
import java.io.*;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            TransformInputOutput, SAXEventSerializer, StAX2SAXReader

public class FI_StAX_SAX_Or_XML_SAX_SAXEvent extends TransformInputOutput
{

    public FI_StAX_SAX_Or_XML_SAX_SAXEvent()
    {
    }

    public void parse(InputStream document, OutputStream events)
        throws Exception
    {
        if(!document.markSupported())
            document = new BufferedInputStream(document);
        document.mark(4);
        boolean isFastInfosetDocument = Decoder.isFastInfosetDocument(document);
        document.reset();
        if(isFastInfosetDocument)
        {
            StAXDocumentParser parser = new StAXDocumentParser();
            parser.setInputStream(document);
            SAXEventSerializer ses = new SAXEventSerializer(events);
            StAX2SAXReader reader = new StAX2SAXReader(parser, ses);
            reader.setLexicalHandler(ses);
            reader.adapt();
        } else
        {
            SAXParserFactory parserFactory = SAXParserFactory.newInstance();
            parserFactory.setNamespaceAware(true);
            SAXParser parser = parserFactory.newSAXParser();
            SAXEventSerializer ses = new SAXEventSerializer(events);
            parser.setProperty("http://xml.org/sax/properties/lexical-handler", ses);
            parser.parse(document, ses);
        }
    }

    public static void main(String args[])
        throws Exception
    {
        FI_StAX_SAX_Or_XML_SAX_SAXEvent p = new FI_StAX_SAX_Or_XML_SAX_SAXEvent();
        p.parse(args);
    }
}
