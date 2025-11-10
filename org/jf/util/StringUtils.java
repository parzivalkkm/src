// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringUtils.java

package org.jf.util;

import java.io.IOException;
import java.io.Writer;

public class StringUtils
{

    public StringUtils()
    {
    }

    /**
     * @deprecated Method writeEscapedChar is deprecated
     */

    public static void writeEscapedChar(Writer writer, char c)
        throws IOException
    {
        if(c >= ' ' && c < '\177')
        {
            if(c == '\'' || c == '"' || c == '\\')
                writer.write(92);
            writer.write(c);
            return;
        }
        if(c <= '\177')
            switch(c)
            {
            case 10: // '\n'
                writer.write("\\n");
                return;

            case 13: // '\r'
                writer.write("\\r");
                return;

            case 9: // '\t'
                writer.write("\\t");
                return;
            }
        writer.write("\\u");
        writer.write(Character.forDigit(c >> 12, 16));
        writer.write(Character.forDigit(c >> 8 & 0xf, 16));
        writer.write(Character.forDigit(c >> 4 & 0xf, 16));
        writer.write(Character.forDigit(c & 0xf, 16));
    }

    /**
     * @deprecated Method writeEscapedString is deprecated
     */

    public static void writeEscapedString(Writer writer, String value)
        throws IOException
    {
        int i = 0;
_L3:
        if(i >= value.length()) goto _L2; else goto _L1
_L1:
        char c = value.charAt(i);
        if(c >= ' ' && c < '\177')
        {
            if(c == '\'' || c == '"' || c == '\\')
                writer.write(92);
            writer.write(c);
            continue; /* Loop/switch isn't completed */
        }
        if(c <= '\177')
            switch(c)
            {
            case 10: // '\n'
                writer.write("\\n");
                continue; /* Loop/switch isn't completed */

            case 13: // '\r'
                writer.write("\\r");
                continue; /* Loop/switch isn't completed */

            case 9: // '\t'
                writer.write("\\t");
                continue; /* Loop/switch isn't completed */
            }
        writer.write("\\u");
        writer.write(Character.forDigit(c >> 12, 16));
        writer.write(Character.forDigit(c >> 8 & 0xf, 16));
        writer.write(Character.forDigit(c >> 4 & 0xf, 16));
        writer.write(Character.forDigit(c & 0xf, 16));
        i++;
        if(true) goto _L3; else goto _L2
_L2:
    }

    public static String escapeString(String value)
    {
        int len;
        StringBuilder sb;
        int i;
        len = value.length();
        sb = new StringBuilder((len * 3) / 2);
        i = 0;
_L3:
        if(i >= len) goto _L2; else goto _L1
_L1:
        char c = value.charAt(i);
        if(c >= ' ' && c < '\177')
        {
            if(c == '\'' || c == '"' || c == '\\')
                sb.append('\\');
            sb.append(c);
            continue; /* Loop/switch isn't completed */
        }
        if(c <= '\177')
            switch(c)
            {
            case 10: // '\n'
                sb.append("\\n");
                continue; /* Loop/switch isn't completed */

            case 13: // '\r'
                sb.append("\\r");
                continue; /* Loop/switch isn't completed */

            case 9: // '\t'
                sb.append("\\t");
                continue; /* Loop/switch isn't completed */
            }
        sb.append("\\u");
        sb.append(Character.forDigit(c >> 12, 16));
        sb.append(Character.forDigit(c >> 8 & 0xf, 16));
        sb.append(Character.forDigit(c >> 4 & 0xf, 16));
        sb.append(Character.forDigit(c & 0xf, 16));
        i++;
        if(true) goto _L3; else goto _L2
_L2:
        return sb.toString();
    }
}
