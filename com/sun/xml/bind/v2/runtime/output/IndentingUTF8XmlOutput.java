// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndentingUTF8XmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.CharacterEscapeHandler;
import com.sun.xml.bind.v2.runtime.Name;
import java.io.IOException;
import java.io.OutputStream;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            UTF8XmlOutput, Encoded, Pcdata

public final class IndentingUTF8XmlOutput extends UTF8XmlOutput
{

    public IndentingUTF8XmlOutput(OutputStream out, String indentStr, Encoded localNames[], CharacterEscapeHandler escapeHandler)
    {
        super(out, localNames, escapeHandler);
        depth = 0;
        seenText = false;
        if(indentStr != null)
        {
            Encoded e = new Encoded(indentStr);
            indent8 = new Encoded();
            indent8.ensureSize(e.len * 8);
            unitLen = e.len;
            for(int i = 0; i < 8; i++)
                System.arraycopy(e.buf, 0, indent8.buf, unitLen * i, unitLen);

        } else
        {
            indent8 = null;
            unitLen = 0;
        }
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException
    {
        indentStartTag();
        super.beginStartTag(prefix, localName);
    }

    public void beginStartTag(Name name)
        throws IOException
    {
        indentStartTag();
        super.beginStartTag(name);
    }

    private void indentStartTag()
        throws IOException
    {
        closeStartTag();
        if(!seenText)
            printIndent();
        depth++;
        seenText = false;
    }

    public void endTag(Name name)
        throws IOException
    {
        indentEndTag();
        super.endTag(name);
    }

    public void endTag(int prefix, String localName)
        throws IOException
    {
        indentEndTag();
        super.endTag(prefix, localName);
    }

    private void indentEndTag()
        throws IOException
    {
        depth--;
        if(!closeStartTagPending && !seenText)
            printIndent();
        seenText = false;
    }

    private void printIndent()
        throws IOException
    {
        write(10);
        int i = depth % 8;
        write(indent8.buf, 0, i * unitLen);
        for(i >>= 3; i > 0; i--)
            indent8.write(this);

    }

    public void text(String value, boolean needSP)
        throws IOException
    {
        seenText = true;
        super.text(value, needSP);
    }

    public void text(Pcdata value, boolean needSP)
        throws IOException
    {
        seenText = true;
        super.text(value, needSP);
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        write(10);
        super.endDocument(fragment);
    }

    private final Encoded indent8;
    private final int unitLen;
    private int depth;
    private boolean seenText;
}
