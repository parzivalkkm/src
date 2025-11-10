// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UTF8XmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.marshaller.CharacterEscapeHandler;
import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.*;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutputAbstractImpl, Encoded, NamespaceContextImpl, Pcdata

public class UTF8XmlOutput extends XmlOutputAbstractImpl
{

    public UTF8XmlOutput(OutputStream out, Encoded localNames[], CharacterEscapeHandler escapeHandler)
    {
        prefixes = new Encoded[8];
        closeStartTagPending = false;
        this.escapeHandler = null;
        XMLNS_EQUALS = (byte[])_XMLNS_EQUALS.clone();
        XMLNS_COLON = (byte[])_XMLNS_COLON.clone();
        EQUALS = (byte[])_EQUALS.clone();
        CLOSE_TAG = (byte[])_CLOSE_TAG.clone();
        EMPTY_TAG = (byte[])_EMPTY_TAG.clone();
        XML_DECL = (byte[])_XML_DECL.clone();
        this.out = out;
        this.localNames = localNames;
        for(int i = 0; i < prefixes.length; i++)
            prefixes[i] = new Encoded();

        this.escapeHandler = escapeHandler;
    }

    public void setHeader(String header)
    {
        this.header = header;
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        super.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        octetBufferIndex = 0;
        if(!fragment)
            write(XML_DECL);
        if(header != null)
        {
            textBuffer.set(header);
            textBuffer.write(this);
        }
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        flushBuffer();
        super.endDocument(fragment);
    }

    protected final void closeStartTag()
        throws IOException
    {
        if(closeStartTagPending)
        {
            write(62);
            closeStartTagPending = false;
        }
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException
    {
        closeStartTag();
        int base = pushNsDecls();
        write(60);
        writeName(prefix, localName);
        writeNsDecls(base);
    }

    public void beginStartTag(Name name)
        throws IOException
    {
        closeStartTag();
        int base = pushNsDecls();
        write(60);
        writeName(name);
        writeNsDecls(base);
    }

    private int pushNsDecls()
    {
        int total = nsContext.count();
        NamespaceContextImpl.Element ns = nsContext.getCurrent();
        if(total > prefixes.length)
        {
            int m = Math.max(total, prefixes.length * 2);
            Encoded buf[] = new Encoded[m];
            System.arraycopy(prefixes, 0, buf, 0, prefixes.length);
            for(int i = prefixes.length; i < buf.length; i++)
                buf[i] = new Encoded();

            prefixes = buf;
        }
        int base = Math.min(prefixCount, ns.getBase());
        int size = nsContext.count();
        for(int i = base; i < size; i++)
        {
            String p = nsContext.getPrefix(i);
            Encoded e = prefixes[i];
            if(p.length() == 0)
            {
                e.buf = EMPTY_BYTE_ARRAY;
                e.len = 0;
            } else
            {
                e.set(p);
                e.append(':');
            }
        }

        prefixCount = size;
        return base;
    }

    protected void writeNsDecls(int base)
        throws IOException
    {
        NamespaceContextImpl.Element ns = nsContext.getCurrent();
        int size = nsContext.count();
        for(int i = ns.getBase(); i < size; i++)
            writeNsDecl(i);

    }

    protected final void writeNsDecl(int prefixIndex)
        throws IOException
    {
        String p = nsContext.getPrefix(prefixIndex);
        if(p.length() == 0)
        {
            if(nsContext.getCurrent().isRootElement() && nsContext.getNamespaceURI(prefixIndex).length() == 0)
                return;
            write(XMLNS_EQUALS);
        } else
        {
            Encoded e = prefixes[prefixIndex];
            write(XMLNS_COLON);
            write(e.buf, 0, e.len - 1);
            write(EQUALS);
        }
        doText(nsContext.getNamespaceURI(prefixIndex), true);
        write(34);
    }

    private void writePrefix(int prefix)
        throws IOException
    {
        prefixes[prefix].write(this);
    }

    private void writeName(Name name)
        throws IOException
    {
        writePrefix(nsUriIndex2prefixIndex[name.nsUriIndex]);
        localNames[name.localNameIndex].write(this);
    }

    private void writeName(int prefix, String localName)
        throws IOException
    {
        writePrefix(prefix);
        textBuffer.set(localName);
        textBuffer.write(this);
    }

    public void attribute(Name name, String value)
        throws IOException
    {
        write(32);
        if(name.nsUriIndex == -1)
            localNames[name.localNameIndex].write(this);
        else
            writeName(name);
        write(EQUALS);
        doText(value, true);
        write(34);
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException
    {
        write(32);
        if(prefix == -1)
        {
            textBuffer.set(localName);
            textBuffer.write(this);
        } else
        {
            writeName(prefix, localName);
        }
        write(EQUALS);
        doText(value, true);
        write(34);
    }

    public void endStartTag()
        throws IOException
    {
        closeStartTagPending = true;
    }

    public void endTag(Name name)
        throws IOException
    {
        if(closeStartTagPending)
        {
            write(EMPTY_TAG);
            closeStartTagPending = false;
        } else
        {
            write(CLOSE_TAG);
            writeName(name);
            write(62);
        }
    }

    public void endTag(int prefix, String localName)
        throws IOException
    {
        if(closeStartTagPending)
        {
            write(EMPTY_TAG);
            closeStartTagPending = false;
        } else
        {
            write(CLOSE_TAG);
            writeName(prefix, localName);
            write(62);
        }
    }

    public void text(String value, boolean needSP)
        throws IOException
    {
        closeStartTag();
        if(needSP)
            write(32);
        doText(value, false);
    }

    public void text(Pcdata value, boolean needSP)
        throws IOException
    {
        closeStartTag();
        if(needSP)
            write(32);
        value.writeTo(this);
    }

    private void doText(String value, boolean isAttribute)
        throws IOException
    {
        if(escapeHandler != null)
        {
            StringWriter sw = new StringWriter();
            escapeHandler.escape(value.toCharArray(), 0, value.length(), isAttribute, sw);
            textBuffer.set(sw.toString());
        } else
        {
            textBuffer.setEscape(value, isAttribute);
        }
        textBuffer.write(this);
    }

    public final void text(int value)
        throws IOException
    {
        closeStartTag();
        boolean minus = value < 0;
        textBuffer.ensureSize(11);
        byte buf[] = textBuffer.buf;
        int idx = 11;
        do
        {
            int r = value % 10;
            if(r < 0)
                r = -r;
            buf[--idx] = (byte)(0x30 | r);
            value /= 10;
        } while(value != 0);
        if(minus)
            buf[--idx] = 45;
        write(buf, idx, 11 - idx);
    }

    public void text(byte data[], int dataLen)
        throws IOException
    {
        closeStartTag();
        int start = 0;
        int batchSize;
        for(; dataLen > 0; dataLen -= batchSize)
        {
            batchSize = Math.min(((octetBuffer.length - octetBufferIndex) / 4) * 3, dataLen);
            octetBufferIndex = DatatypeConverterImpl._printBase64Binary(data, start, batchSize, octetBuffer, octetBufferIndex);
            if(batchSize < dataLen)
                flushBuffer();
            start += batchSize;
        }

    }

    public final void write(int i)
        throws IOException
    {
        if(octetBufferIndex < octetBuffer.length)
        {
            octetBuffer[octetBufferIndex++] = (byte)i;
        } else
        {
            out.write(octetBuffer);
            octetBufferIndex = 1;
            octetBuffer[0] = (byte)i;
        }
    }

    protected final void write(byte b[])
        throws IOException
    {
        write(b, 0, b.length);
    }

    protected final void write(byte b[], int start, int length)
        throws IOException
    {
        if(octetBufferIndex + length < octetBuffer.length)
        {
            System.arraycopy(b, start, octetBuffer, octetBufferIndex, length);
            octetBufferIndex += length;
        } else
        {
            out.write(octetBuffer, 0, octetBufferIndex);
            out.write(b, start, length);
            octetBufferIndex = 0;
        }
    }

    protected final void flushBuffer()
        throws IOException
    {
        out.write(octetBuffer, 0, octetBufferIndex);
        octetBufferIndex = 0;
    }

    static byte[] toBytes(String s)
    {
        byte buf[] = new byte[s.length()];
        for(int i = s.length() - 1; i >= 0; i--)
            buf[i] = (byte)s.charAt(i);

        return buf;
    }

    protected final OutputStream out;
    private Encoded prefixes[];
    private int prefixCount;
    private final Encoded localNames[];
    private final Encoded textBuffer = new Encoded();
    protected final byte octetBuffer[] = new byte[1024];
    protected int octetBufferIndex;
    protected boolean closeStartTagPending;
    private String header;
    private CharacterEscapeHandler escapeHandler;
    private final byte XMLNS_EQUALS[];
    private final byte XMLNS_COLON[];
    private final byte EQUALS[];
    private final byte CLOSE_TAG[];
    private final byte EMPTY_TAG[];
    private final byte XML_DECL[];
    private static final byte _XMLNS_EQUALS[] = toBytes(" xmlns=\"");
    private static final byte _XMLNS_COLON[] = toBytes(" xmlns:");
    private static final byte _EQUALS[] = toBytes("=\"");
    private static final byte _CLOSE_TAG[] = toBytes("</");
    private static final byte _EMPTY_TAG[] = toBytes("/>");
    private static final byte _XML_DECL[] = toBytes("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>");
    private static final byte EMPTY_BYTE_ARRAY[] = new byte[0];

}
