// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transform.java

package ch.qos.logback.core.helpers;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Transform
{

    public Transform()
    {
    }

    public static String escapeTags(String input)
    {
        if(input == null || input.length() == 0 || !UNSAFE_XML_CHARS.matcher(input).find())
        {
            return input;
        } else
        {
            StringBuffer buf = new StringBuffer(input);
            return escapeTags(buf);
        }
    }

    public static String escapeTags(StringBuffer buf)
    {
        for(int i = 0; i < buf.length(); i++)
        {
            char ch = buf.charAt(i);
            switch(ch)
            {
            case 9: // '\t'
            case 10: // '\n'
            case 13: // '\r'
                break;

            case 38: // '&'
                buf.replace(i, i + 1, "&amp;");
                break;

            case 60: // '<'
                buf.replace(i, i + 1, "&lt;");
                break;

            case 62: // '>'
                buf.replace(i, i + 1, "&gt;");
                break;

            case 34: // '"'
                buf.replace(i, i + 1, "&quot;");
                break;

            case 39: // '\''
                buf.replace(i, i + 1, "&#39;");
                break;

            default:
                if(ch < ' ')
                    buf.replace(i, i + 1, "\uFFFD");
                break;
            }
        }

        return buf.toString();
    }

    public static void appendEscapingCDATA(StringBuilder output, String str)
    {
        if(str == null)
            return;
        int end = str.indexOf("]]>");
        if(end < 0)
        {
            output.append(str);
            return;
        }
        int start = 0;
        while(end > -1) 
        {
            output.append(str.substring(start, end));
            output.append("]]>]]&gt;<![CDATA[");
            start = end + CDATA_END_LEN;
            if(start < str.length())
                end = str.indexOf("]]>", start);
            else
                return;
        }
        output.append(str.substring(start));
    }

    private static final String CDATA_START = "<![CDATA[";
    private static final String CDATA_END = "]]>";
    private static final String CDATA_PSEUDO_END = "]]&gt;";
    private static final String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    private static final int CDATA_END_LEN = "]]>".length();
    private static final Pattern UNSAFE_XML_CHARS = Pattern.compile("[\000-\b\013\f\016-\037<>&'\"]");

}
