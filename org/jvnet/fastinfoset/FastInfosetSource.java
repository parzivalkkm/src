// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetSource.java

package org.jvnet.fastinfoset;

import com.sun.xml.fastinfoset.sax.SAXDocumentParser;
import java.io.InputStream;
import javax.xml.transform.sax.SAXSource;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

public class FastInfosetSource extends SAXSource
{

    public FastInfosetSource(InputStream inputStream)
    {
        super(new InputSource(inputStream));
    }

    public XMLReader getXMLReader()
    {
        XMLReader reader = super.getXMLReader();
        if(reader == null)
        {
            reader = new SAXDocumentParser();
            setXMLReader(reader);
        }
        ((SAXDocumentParser)reader).setInputStream(getInputStream());
        return reader;
    }

    public InputStream getInputStream()
    {
        return getInputSource().getByteStream();
    }

    public void setInputStream(InputStream inputStream)
    {
        setInputSource(new InputSource(inputStream));
    }
}
