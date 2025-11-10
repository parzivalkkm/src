// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLWriter.java

package org.jfree.xml.writer;

import java.io.IOException;
import java.io.Writer;
import java.util.Properties;

// Referenced classes of package org.jfree.xml.writer:
//            XMLWriterSupport, SafeTagList, AttributeList

public class XMLWriter extends XMLWriterSupport
{

    public XMLWriter(Writer writer)
    {
        this(writer, "    ");
    }

    public XMLWriter(Writer writer, String indentString)
    {
        super(new SafeTagList(), 0, indentString);
        if(writer == null)
        {
            throw new NullPointerException("Writer must not be null.");
        } else
        {
            this.writer = writer;
            return;
        }
    }

    public void writeXmlDeclaration()
        throws IOException
    {
        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        writer.write(getLineSeparator());
    }

    public void writeTag(String name, boolean close)
        throws IOException
    {
        if(close)
            writeTag(writer, name, new AttributeList(), close);
        else
            writeTag(writer, name);
    }

    public void writeCloseTag(String tag)
        throws IOException
    {
        writeCloseTag(writer, tag);
    }

    public void writeTag(String name, String attributeName, String attributeValue, boolean close)
        throws IOException
    {
        writeTag(writer, name, attributeName, attributeValue, close);
    }

    public void writeTag(String name, AttributeList attributes, boolean close)
        throws IOException
    {
        writeTag(writer, name, attributes, close);
    }

    /**
     * @deprecated Method writeTag is deprecated
     */

    public void writeTag(String name, Properties attributes, boolean close)
        throws IOException
    {
        writeTag(writer, name, attributes, close);
    }

    public void writeText(String text)
        throws IOException
    {
        writer.write(text);
    }

    public void close()
        throws IOException
    {
        writer.close();
    }

    private Writer writer;
}
