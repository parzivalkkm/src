// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLWriterSupport.java

package org.jfree.xml.writer;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

// Referenced classes of package org.jfree.xml.writer:
//            SafeTagList, AttributeList

public class XMLWriterSupport
{

    public XMLWriterSupport()
    {
        this(new SafeTagList(), 0);
    }

    public XMLWriterSupport(SafeTagList safeTags, int indentLevel)
    {
        this(safeTags, indentLevel, "    ");
    }

    public XMLWriterSupport(SafeTagList safeTags, int indentLevel, String indentString)
    {
        if(indentString == null)
        {
            throw new NullPointerException("IndentString must not be null");
        } else
        {
            this.safeTags = safeTags;
            this.indentLevel = indentLevel;
            this.indentString = indentString;
            return;
        }
    }

    public void startBlock()
        throws IOException
    {
        indentLevel++;
        allowLineBreak();
    }

    public void endBlock()
        throws IOException
    {
        indentLevel--;
        allowLineBreak();
    }

    public void allowLineBreak()
        throws IOException
    {
        newLineOk = true;
    }

    public static String getLineSeparator()
    {
        if(lineSeparator == null)
            try
            {
                lineSeparator = System.getProperty("line.separator", "\n");
            }
            catch(SecurityException se)
            {
                lineSeparator = "\n";
            }
        return lineSeparator;
    }

    public void writeTag(Writer w, String name)
        throws IOException
    {
        if(newLineOk)
            w.write(getLineSeparator());
        indent(w, 1);
        w.write("<");
        w.write(name);
        w.write(">");
        if(getSafeTags().isSafeForOpen(name))
            w.write(getLineSeparator());
    }

    public void writeCloseTag(Writer w, String tag)
        throws IOException
    {
        if(newLineOk || getSafeTags().isSafeForOpen(tag))
        {
            if(newLineOk)
                w.write(getLineSeparator());
            indent(w, 2);
        } else
        {
            decreaseIndent();
        }
        w.write("</");
        w.write(tag);
        w.write(">");
        if(getSafeTags().isSafeForClose(tag))
            w.write(getLineSeparator());
        newLineOk = false;
    }

    public void writeTag(Writer w, String name, String attributeName, String attributeValue, boolean close)
        throws IOException
    {
        AttributeList attr = new AttributeList();
        if(attributeName != null)
            attr.setAttribute(attributeName, attributeValue);
        writeTag(w, name, attr, close);
    }

    /**
     * @deprecated Method writeTag is deprecated
     */

    public void writeTag(Writer w, String name, Properties attributes, boolean close)
        throws IOException
    {
        AttributeList attList = new AttributeList();
        String key;
        for(Enumeration keys = attributes.keys(); keys.hasMoreElements(); attList.setAttribute(key, attributes.getProperty(key)))
            key = (String)keys.nextElement();

        writeTag(w, name, attList, close);
    }

    public void writeTag(Writer w, String name, AttributeList attributes, boolean close)
        throws IOException
    {
        if(newLineOk)
        {
            w.write(getLineSeparator());
            newLineOk = false;
        }
        indent(w, 1);
        w.write("<");
        w.write(name);
        for(Iterator keys = attributes.keys(); keys.hasNext(); w.write("\""))
        {
            String key = (String)keys.next();
            String value = attributes.getAttribute(key);
            w.write(" ");
            w.write(key);
            w.write("=\"");
            w.write(normalize(value));
        }

        if(close)
        {
            w.write("/>");
            if(getSafeTags().isSafeForClose(name))
                w.write(getLineSeparator());
            decreaseIndent();
        } else
        {
            w.write(">");
            if(getSafeTags().isSafeForOpen(name))
                w.write(getLineSeparator());
        }
    }

    public static String normalize(String s)
    {
        if(s == null)
            return "";
        StringBuffer str = new StringBuffer();
        int len = s.length();
        for(int i = 0; i < len; i++)
        {
            char ch = s.charAt(i);
            switch(ch)
            {
            case 60: // '<'
                str.append("&lt;");
                break;

            case 62: // '>'
                str.append("&gt;");
                break;

            case 38: // '&'
                str.append("&amp;");
                break;

            case 34: // '"'
                str.append("&quot;");
                break;

            case 10: // '\n'
                if(i > 0)
                {
                    char lastChar = str.charAt(str.length() - 1);
                    if(lastChar != '\r')
                        str.append(getLineSeparator());
                    else
                        str.append('\n');
                } else
                {
                    str.append(getLineSeparator());
                }
                break;

            default:
                str.append(ch);
                break;
            }
        }

        return str.toString();
    }

    public void indent(Writer writer, int increase)
        throws IOException
    {
        if(increase == 2)
            decreaseIndent();
        for(int i = 0; i < indentLevel; i++)
            writer.write(indentString);

        if(increase == 1)
            increaseIndent();
    }

    public int getIndentLevel()
    {
        return indentLevel;
    }

    protected void increaseIndent()
    {
        indentLevel++;
    }

    protected void decreaseIndent()
    {
        indentLevel--;
    }

    public SafeTagList getSafeTags()
    {
        return safeTags;
    }

    public static final int OPEN_TAG_INCREASE = 1;
    public static final int CLOSE_TAG_DECREASE = 2;
    public static final int INDENT_ONLY = 3;
    public static final boolean CLOSE = true;
    public static final boolean OPEN = false;
    private static String lineSeparator;
    private SafeTagList safeTags;
    private int indentLevel;
    private String indentString;
    private boolean newLineOk;
}
