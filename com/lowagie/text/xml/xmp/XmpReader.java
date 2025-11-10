// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.xml.XmlDomWriter;
import java.io.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

public class XmpReader
{

    public XmpReader(byte abyte0[])
        throws SAXException, IOException
    {
        try
        {
            DocumentBuilderFactory documentbuilderfactory = DocumentBuilderFactory.newInstance();
            documentbuilderfactory.setNamespaceAware(true);
            DocumentBuilder documentbuilder = documentbuilderfactory.newDocumentBuilder();
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            domDocument = documentbuilder.parse(bytearrayinputstream);
        }
        catch(ParserConfigurationException parserconfigurationexception)
        {
            throw new ExceptionConverter(parserconfigurationexception);
        }
    }

    public void replace(String s, String s1, String s2)
    {
        NodeList nodelist = domDocument.getElementsByTagNameNS(s, s1);
        for(int i = 0; i < nodelist.getLength(); i++)
        {
            Node node = nodelist.item(i);
            setNodeText(domDocument, node, s2);
        }

    }

    public boolean setNodeText(Document document, Node node, String s)
    {
        if(node == null)
            return false;
        for(Node node1 = null; (node1 = node.getFirstChild()) != null;)
            node.removeChild(node1);

        node.appendChild(document.createTextNode(s));
        return true;
    }

    public byte[] serializeDoc()
        throws IOException
    {
        XmlDomWriter xmldomwriter = new XmlDomWriter();
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        xmldomwriter.setOutput(bytearrayoutputstream, null);
        Node node = domDocument.getFirstChild();
        xmldomwriter.write(node);
        bytearrayoutputstream.write(10);
        xmldomwriter.write(node.getNextSibling());
        bytearrayoutputstream.flush();
        for(int i = 0; i < 20; i++)
            bytearrayoutputstream.write("                                                                                                   \n".getBytes());

        xmldomwriter.write(domDocument.getLastChild());
        bytearrayoutputstream.close();
        return bytearrayoutputstream.toByteArray();
    }

    private Document domDocument;
}
