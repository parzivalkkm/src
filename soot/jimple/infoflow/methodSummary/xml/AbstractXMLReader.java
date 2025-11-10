// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXMLReader.java

package soot.jimple.infoflow.methodSummary.xml;

import java.io.*;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import org.xml.sax.SAXException;
import soot.jimple.infoflow.util.ResourceUtils;

abstract class AbstractXMLReader
{

    AbstractXMLReader()
    {
    }

    protected static boolean verifyXML(FileReader reader, String xsdFilePath)
        throws IOException
    {
        SchemaFactory sf;
        StreamSource xsdFile;
        StreamSource xmlFile;
        boolean validXML;
        sf = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
        xsdFile = new StreamSource(ResourceUtils.getResourceStream(xsdFilePath));
        xmlFile = new StreamSource(reader);
        validXML = false;
        Schema schema = sf.newSchema(xsdFile);
        Validator validator = schema.newValidator();
        try
        {
            validator.validate(xmlFile);
            validXML = true;
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        if(!validXML)
            new IOException("File isn't  valid against the xsd");
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        break MISSING_BLOCK_LABEL_167;
        SAXException e;
        e;
        e.printStackTrace();
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        break MISSING_BLOCK_LABEL_167;
        Exception exception;
        exception;
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        throw exception;
        return validXML;
    }

    protected String getAttributeByName(XMLStreamReader reader, String id)
    {
        for(int i = 0; i < reader.getAttributeCount(); i++)
            if(reader.getAttributeLocalName(i).equals(id))
                return reader.getAttributeValue(i);

        return "";
    }

    private static final String W3C_XML_SCHEMA = "http://www.w3.org/2001/XMLSchema";
}
