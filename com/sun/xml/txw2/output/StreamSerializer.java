// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TxwException;
import java.io.*;
import javax.xml.transform.stream.StreamResult;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

// Referenced classes of package com.sun.xml.txw2.output:
//            SaxSerializer, DataWriter, XmlSerializer, XMLWriter

public class StreamSerializer
    implements XmlSerializer
{

    public StreamSerializer(OutputStream out)
    {
        this(createWriter(out));
    }

    public StreamSerializer(OutputStream out, String encoding)
        throws UnsupportedEncodingException
    {
        this(createWriter(out, encoding));
    }

    public StreamSerializer(Writer out)
    {
        this(new StreamResult(out));
    }

    public StreamSerializer(StreamResult streamResult)
    {
        OutputStream autoClose[] = new OutputStream[1];
        if(streamResult.getWriter() != null)
            writer = createWriter(streamResult.getWriter());
        else
        if(streamResult.getOutputStream() != null)
            writer = createWriter(streamResult.getOutputStream());
        else
        if(streamResult.getSystemId() != null)
        {
            String fileURL = streamResult.getSystemId();
            fileURL = convertURL(fileURL);
            try
            {
                FileOutputStream fos = new FileOutputStream(fileURL);
                autoClose[0] = fos;
                writer = createWriter(fos);
            }
            catch(IOException e)
            {
                throw new TxwException(e);
            }
        } else
        {
            throw new IllegalArgumentException();
        }
        serializer = new SaxSerializer(writer, false, autoClose) {

            public void endDocument()
            {
                super.endDocument();
                if(autoClose[0] != null)
                {
                    try
                    {
                        autoClose[0].close();
                    }
                    catch(IOException e)
                    {
                        throw new TxwException(e);
                    }
                    autoClose[0] = null;
                }
            }

            final OutputStream val$autoClose[];
            final StreamSerializer this$0;

            
            {
                this.this$0 = StreamSerializer.this;
                autoClose = aoutputstream;
                super(handler, lex, indenting);
            }
        }
;
    }

    private StreamSerializer(XMLWriter writer)
    {
        this.writer = writer;
        serializer = new SaxSerializer(writer, writer, false);
    }

    private String convertURL(String url)
    {
        url = url.replace('\\', '/');
        url = url.replaceAll("//", "/");
        url = url.replaceAll("//", "/");
        if(url.startsWith("file:/"))
            if(url.substring(6).indexOf(":") > 0)
                url = url.substring(6);
            else
                url = url.substring(5);
        return url;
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
        serializer.flush();
        try
        {
            writer.flush();
        }
        catch(IOException e)
        {
            throw new TxwException(e);
        }
    }

    private static XMLWriter createWriter(Writer w)
    {
        DataWriter dw = new DataWriter(new BufferedWriter(w));
        dw.setIndentStep("  ");
        return dw;
    }

    private static XMLWriter createWriter(OutputStream os, String encoding)
        throws UnsupportedEncodingException
    {
        XMLWriter writer = createWriter(((Writer) (new OutputStreamWriter(os, encoding))));
        writer.setEncoding(encoding);
        return writer;
    }

    private static XMLWriter createWriter(OutputStream os)
    {
        try
        {
            return createWriter(os, "UTF-8");
        }
        catch(UnsupportedEncodingException e)
        {
            throw new Error(e);
        }
    }

    private final SaxSerializer serializer;
    private final XMLWriter writer;
}
