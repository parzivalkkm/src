// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XIncluder.scala

package scala.xml.include.sax;

import java.io.*;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;
import scala.collection.mutable.Stack;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.xml.Utility$;

// Referenced classes of package scala.xml.include.sax:
//            XIncludeFilter

public class XIncluder
    implements ContentHandler, LexicalHandler
{

    public OutputStreamWriter out()
    {
        return out;
    }

    public void out_$eq(OutputStreamWriter x$1)
    {
        out = x$1;
    }

    public void setDocumentLocator(Locator locator1)
    {
    }

    public void startDocument()
    {
        try
        {
            out().write((new StringBuilder()).append("<?xml version='1.0' encoding='").append(encoding).append("'?>\r\n").toString());
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    public void endDocument()
    {
        try
        {
            out().flush();
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Flush failed", ioexception);
        }
    }

    public void startPrefixMapping(String s, String s1)
    {
    }

    public void endPrefixMapping(String s)
    {
    }

    public void startElement(String namespaceURI, String localName, String qualifiedName, Attributes atts)
    {
        try
        {
            out().write((new StringBuilder()).append("<").append(qualifiedName).toString());
            for(int i = 0; i < atts.getLength(); i++)
            {
                out().write(" ");
                out().write(atts.getQName(i));
                out().write("='");
                String value = atts.getValue(i);
                out().write(Utility$.MODULE$.escape(value));
                out().write("'");
            }

            out().write(">");
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    public void endElement(String namespaceURI, String localName, String qualifiedName)
    {
        try
        {
            out().write((new StringBuilder()).append("</").append(qualifiedName).append(">").toString());
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    public void characters(char ch[], int start, int length)
    {
        try
        {
            for(int i = 0; i < length; i++)
            {
                char c = ch[start + i];
                if(c == '&')
                {
                    out().write("&amp;");
                    continue;
                }
                if(c == '<')
                {
                    out().write("&lt;");
                    continue;
                }
                if(c == '>')
                    out().write("&gt;");
                else
                    out().write(c);
            }

            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    public void ignorableWhitespace(char ch[], int start, int length)
    {
        characters(ch, start, length);
    }

    public void processingInstruction(String target, String data)
    {
        try
        {
            out().write((new StringBuilder()).append("<?").append(target).append(" ").append(data).append("?>").toString());
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    public void skippedEntity(String name)
    {
        try
        {
            out().write((new StringBuilder()).append("&").append(name).append(";").toString());
            return;
        }
        catch(IOException ioexception)
        {
            throw new SAXException("Write failed", ioexception);
        }
    }

    private boolean inDTD()
    {
        return inDTD;
    }

    private void inDTD_$eq(boolean x$1)
    {
        inDTD = x$1;
    }

    private Stack entities()
    {
        return entities;
    }

    public void startDTD(String name, String publicID, String systemID)
    {
        String id;
        inDTD_$eq(true);
        if(!entities().isEmpty())
            break MISSING_BLOCK_LABEL_133;
        id = "";
        if(publicID == null)
        {
            if(systemID != null)
                id = (new StringBuilder()).append(" SYSTEM \"").append(systemID).append(BoxesRunTime.boxToCharacter('"')).toString();
        } else
        {
            id = (new StringBuilder()).append(" PUBLIC \"").append(publicID).append("\" \"").append(systemID).append(BoxesRunTime.boxToCharacter('"')).toString();
        }
        out().write((new StringBuilder()).append("<!DOCTYPE ").append(name).append(id).append(">\r\n").toString());
        return;
        IOException ioexception;
        ioexception;
        throw new SAXException("Error while writing DOCTYPE", ioexception);
    }

    public void endDTD()
    {
    }

    public void startEntity(String name)
    {
        entities().push(name);
    }

    public void endEntity(String name)
    {
        entities().pop();
    }

    public void startCDATA()
    {
    }

    public void endCDATA()
    {
    }

    private XIncludeFilter filter()
    {
        return filter;
    }

    private void filter_$eq(XIncludeFilter x$1)
    {
        filter = x$1;
    }

    public void setFilter(XIncludeFilter filter)
    {
        filter_$eq(filter);
    }

    public void comment(char ch[], int start, int length)
    {
        if(inDTD() || filter().insideIncludeElement())
            break MISSING_BLOCK_LABEL_45;
        out().write("<!--");
        out().write(ch, start, length);
        out().write("-->");
        return;
        IOException ioexception;
        ioexception;
        throw new SAXException("Write failed", ioexception);
    }

    public XIncluder(OutputStream outs, String encoding)
    {
        this.encoding = encoding;
        super();
        out = new OutputStreamWriter(outs, encoding);
        inDTD = false;
        filter = null;
    }

    private final String encoding;
    private OutputStreamWriter out;
    private boolean inDTD;
    private final Stack entities = new Stack();
    private XIncludeFilter filter;
}
