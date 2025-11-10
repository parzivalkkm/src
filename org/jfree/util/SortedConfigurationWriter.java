// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedConfigurationWriter.java

package org.jfree.util;

import java.io.*;
import java.util.*;

// Referenced classes of package org.jfree.util:
//            LineBreakIterator, Configuration, StringUtils

public class SortedConfigurationWriter
{

    public SortedConfigurationWriter()
    {
    }

    protected String getDescription(String key)
    {
        return null;
    }

    public void save(String filename, Configuration config)
        throws IOException
    {
        save(new File(filename), config);
    }

    public void save(File file, Configuration config)
        throws IOException
    {
        BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
        save(((OutputStream) (out)), config);
        out.close();
    }

    public void save(OutputStream outStream, Configuration config)
        throws IOException
    {
        ArrayList names = new ArrayList();
        String key;
        for(Iterator defaults = config.findPropertyKeys(""); defaults.hasNext(); names.add(key))
            key = (String)defaults.next();

        Collections.sort(names);
        OutputStreamWriter out = new OutputStreamWriter(outStream, "iso-8859-1");
        for(int i = 0; i < names.size(); i++)
        {
            String key = (String)names.get(i);
            String value = config.getConfigProperty(key);
            String description = getDescription(key);
            if(description != null)
                writeDescription(description, out);
            saveConvert(key, 0, out);
            out.write("=");
            saveConvert(value, 1, out);
            out.write(END_OF_LINE);
        }

        out.flush();
    }

    private void writeDescription(String text, Writer writer)
        throws IOException
    {
        if(text.length() == 0)
            return;
        writer.write("# ");
        writer.write(END_OF_LINE);
        for(LineBreakIterator iterator = new LineBreakIterator(text); iterator.hasNext(); writer.write(END_OF_LINE))
        {
            writer.write("# ");
            saveConvert((String)iterator.next(), 2, writer);
        }

    }

    private void saveConvert(String text, int escapeMode, Writer writer)
        throws IOException
    {
        char string[] = text.toCharArray();
        for(int x = 0; x < string.length; x++)
        {
            char aChar = string[x];
            switch(aChar)
            {
            case 32: // ' '
                if(escapeMode != 2 && (x == 0 || escapeMode == 0))
                    writer.write(92);
                writer.write(32);
                break;

            case 92: // '\\'
                writer.write(92);
                writer.write(92);
                break;

            case 9: // '\t'
                if(escapeMode == 2)
                {
                    writer.write(aChar);
                } else
                {
                    writer.write(92);
                    writer.write(116);
                }
                break;

            case 10: // '\n'
                writer.write(92);
                writer.write(110);
                break;

            case 13: // '\r'
                writer.write(92);
                writer.write(114);
                break;

            case 12: // '\f'
                if(escapeMode == 2)
                {
                    writer.write(aChar);
                } else
                {
                    writer.write(92);
                    writer.write(102);
                }
                break;

            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 58: // ':'
            case 61: // '='
                if(escapeMode == 2)
                {
                    writer.write(aChar);
                } else
                {
                    writer.write(92);
                    writer.write(aChar);
                }
                break;

            default:
                if(aChar < ' ' || aChar > '~')
                {
                    writer.write(92);
                    writer.write(117);
                    writer.write(HEX_CHARS[aChar >> 12 & 0xf]);
                    writer.write(HEX_CHARS[aChar >> 8 & 0xf]);
                    writer.write(HEX_CHARS[aChar >> 4 & 0xf]);
                    writer.write(HEX_CHARS[aChar & 0xf]);
                } else
                {
                    writer.write(aChar);
                }
                break;
            }
        }

    }

    private static final int ESCAPE_KEY = 0;
    private static final int ESCAPE_VALUE = 1;
    private static final int ESCAPE_COMMENT = 2;
    private static final String END_OF_LINE = StringUtils.getLineSeparator();
    private static final char HEX_CHARS[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        'a', 'b', 'c', 'd', 'e', 'f'
    };

}
