// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import java.io.*;
import org.w3c.dom.*;

public class XmlDomWriter
{

    public XmlDomWriter()
    {
    }

    public XmlDomWriter(boolean flag)
    {
        fCanonical = flag;
    }

    public void setCanonical(boolean flag)
    {
        fCanonical = flag;
    }

    public void setOutput(OutputStream outputstream, String s)
        throws UnsupportedEncodingException
    {
        if(s == null)
            s = "UTF8";
        OutputStreamWriter outputstreamwriter = new OutputStreamWriter(outputstream, s);
        fOut = new PrintWriter(outputstreamwriter);
    }

    public void setOutput(Writer writer)
    {
        fOut = (writer instanceof PrintWriter) ? (PrintWriter)writer : new PrintWriter(writer);
    }

    public void write(Node node)
    {
        if(node == null)
            return;
        short word0 = node.getNodeType();
        switch(word0)
        {
        case 9: // '\t'
            Document document = (Document)node;
            fXML11 = false;
            if(!fCanonical)
            {
                if(fXML11)
                    fOut.println("<?xml version=\"1.1\" encoding=\"UTF-8\"?>");
                else
                    fOut.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                fOut.flush();
                write(((Node) (document.getDoctype())));
            }
            write(((Node) (document.getDocumentElement())));
            break;

        case 10: // '\n'
            DocumentType documenttype = (DocumentType)node;
            fOut.print("<!DOCTYPE ");
            fOut.print(documenttype.getName());
            String s2 = documenttype.getPublicId();
            String s3 = documenttype.getSystemId();
            if(s2 != null)
            {
                fOut.print(" PUBLIC '");
                fOut.print(s2);
                fOut.print("' '");
                fOut.print(s3);
                fOut.print('\'');
            } else
            if(s3 != null)
            {
                fOut.print(" SYSTEM '");
                fOut.print(s3);
                fOut.print('\'');
            }
            String s4 = documenttype.getInternalSubset();
            if(s4 != null)
            {
                fOut.println(" [");
                fOut.print(s4);
                fOut.print(']');
            }
            fOut.println('>');
            break;

        case 1: // '\001'
            fOut.print('<');
            fOut.print(node.getNodeName());
            Attr aattr[] = sortAttributes(node.getAttributes());
            for(int i = 0; i < aattr.length; i++)
            {
                Attr attr = aattr[i];
                fOut.print(' ');
                fOut.print(attr.getNodeName());
                fOut.print("=\"");
                normalizeAndPrint(attr.getNodeValue(), true);
                fOut.print('"');
            }

            fOut.print('>');
            fOut.flush();
            for(Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling())
                write(node2);

            break;

        case 5: // '\005'
            if(fCanonical)
            {
                for(Node node1 = node.getFirstChild(); node1 != null; node1 = node1.getNextSibling())
                    write(node1);

            } else
            {
                fOut.print('&');
                fOut.print(node.getNodeName());
                fOut.print(';');
                fOut.flush();
            }
            break;

        case 4: // '\004'
            if(fCanonical)
            {
                normalizeAndPrint(node.getNodeValue(), false);
            } else
            {
                fOut.print("<![CDATA[");
                fOut.print(node.getNodeValue());
                fOut.print("]]>");
            }
            fOut.flush();
            break;

        case 3: // '\003'
            normalizeAndPrint(node.getNodeValue(), false);
            fOut.flush();
            break;

        case 7: // '\007'
            fOut.print("<?");
            fOut.print(node.getNodeName());
            String s = node.getNodeValue();
            if(s != null && s.length() > 0)
            {
                fOut.print(' ');
                fOut.print(s);
            }
            fOut.print("?>");
            fOut.flush();
            break;

        case 8: // '\b'
            if(!fCanonical)
            {
                fOut.print("<!--");
                String s1 = node.getNodeValue();
                if(s1 != null && s1.length() > 0)
                    fOut.print(s1);
                fOut.print("-->");
                fOut.flush();
            }
            break;
        }
        if(word0 == 1)
        {
            fOut.print("</");
            fOut.print(node.getNodeName());
            fOut.print('>');
            fOut.flush();
        }
    }

    protected Attr[] sortAttributes(NamedNodeMap namednodemap)
    {
        int i = namednodemap == null ? 0 : namednodemap.getLength();
        Attr aattr[] = new Attr[i];
        for(int j = 0; j < i; j++)
            aattr[j] = (Attr)namednodemap.item(j);

        for(int k = 0; k < i - 1; k++)
        {
            String s = aattr[k].getNodeName();
            int l = k;
            for(int i1 = k + 1; i1 < i; i1++)
            {
                String s1 = aattr[i1].getNodeName();
                if(s1.compareTo(s) < 0)
                {
                    s = s1;
                    l = i1;
                }
            }

            if(l != k)
            {
                Attr attr = aattr[k];
                aattr[k] = aattr[l];
                aattr[l] = attr;
            }
        }

        return aattr;
    }

    protected void normalizeAndPrint(String s, boolean flag)
    {
        int i = s == null ? 0 : s.length();
        for(int j = 0; j < i; j++)
        {
            char c = s.charAt(j);
            normalizeAndPrint(c, flag);
        }

    }

    protected void normalizeAndPrint(char c, boolean flag)
    {
        switch(c)
        {
        case 60: // '<'
            fOut.print("&lt;");
            break;

        case 62: // '>'
            fOut.print("&gt;");
            break;

        case 38: // '&'
            fOut.print("&amp;");
            break;

        case 34: // '"'
            if(flag)
                fOut.print("&quot;");
            else
                fOut.print("\"");
            break;

        case 13: // '\r'
            fOut.print("&#xD;");
            break;

        case 10: // '\n'
            if(fCanonical)
            {
                fOut.print("&#xA;");
                break;
            }
            // fall through

        default:
            if(fXML11 && (c >= '\001' && c <= '\037' && c != '\t' && c != '\n' || c >= '\177' && c <= '\237' || c == '\u2028') || flag && (c == '\t' || c == '\n'))
            {
                fOut.print("&#x");
                fOut.print(Integer.toHexString(c).toUpperCase());
                fOut.print(";");
            } else
            {
                fOut.print(c);
            }
            break;
        }
    }

    protected PrintWriter fOut;
    protected boolean fCanonical;
    protected boolean fXML11;
}
