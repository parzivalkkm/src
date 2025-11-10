// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TxwException;
import javax.xml.parsers.*;
import javax.xml.transform.dom.DOMResult;
import org.w3c.dom.Node;

// Referenced classes of package com.sun.xml.txw2.output:
//            Dom2SaxAdapter, SaxSerializer, XmlSerializer

public class DomSerializer
    implements XmlSerializer
{

    public DomSerializer(Node node)
    {
        Dom2SaxAdapter adapter = new Dom2SaxAdapter(node);
        serializer = new SaxSerializer(adapter, adapter, false);
    }

    public DomSerializer(DOMResult domResult)
    {
        Node node = domResult.getNode();
        if(node == null)
            try
            {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                dbf.setNamespaceAware(true);
                DocumentBuilder db = dbf.newDocumentBuilder();
                org.w3c.dom.Document doc = db.newDocument();
                domResult.setNode(doc);
                serializer = new SaxSerializer(new Dom2SaxAdapter(doc), null, false);
            }
            catch(ParserConfigurationException pce)
            {
                throw new TxwException(pce);
            }
        else
            serializer = new SaxSerializer(new Dom2SaxAdapter(node), null, false);
    }

    public void startDocument()
    {
        serializer.startDocument();
    }

    public void beginStartTag(String uri, String localName, String prefix)
    {
        serializer.beginStartTag(uri, localName, prefix);
    }

    public void writeAttribute(String uri, String localName, String prefix, StringBuilder value)
    {
        serializer.writeAttribute(uri, localName, prefix, value);
    }

    public void writeXmlns(String prefix, String uri)
    {
        serializer.writeXmlns(prefix, uri);
    }

    public void endStartTag(String uri, String localName, String prefix)
    {
        serializer.endStartTag(uri, localName, prefix);
    }

    public void endTag()
    {
        serializer.endTag();
    }

    public void text(StringBuilder text)
    {
        serializer.text(text);
    }

    public void cdata(StringBuilder text)
    {
        serializer.cdata(text);
    }

    public void comment(StringBuilder comment)
    {
        serializer.comment(comment);
    }

    public void endDocument()
    {
        serializer.endDocument();
    }

    public void flush()
    {
    }

    private final SaxSerializer serializer;
}
