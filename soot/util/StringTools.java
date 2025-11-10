// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringTools.java

package soot.util;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;

public class StringTools
{

    public StringTools()
    {
    }

    public static String getEscapedStringOf(String fromString)
    {
        StringBuilder whole = new StringBuilder();
        if(!$assertionsDisabled && lineSeparator.isEmpty())
            throw new AssertionError();
        int cr = lineSeparator.charAt(0);
        int lf = lineSeparator.length() != 2 ? -1 : ((int) (lineSeparator.charAt(1)));
        char ac[] = fromString.toCharArray();
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char ch = ac[j];
            int asInt = ch;
            if(asInt != 92 && (asInt >= 32 && asInt <= 126 || asInt == cr || asInt == lf))
                whole.append(ch);
            else
                whole.append(getUnicodeStringFromChar(ch));
        }

        return whole.toString();
    }

    public static String getQuotedStringOf(String fromString)
    {
        int fromStringLen = fromString.length();
        StringBuilder toStringBuffer = new StringBuilder(fromStringLen + 20);
        toStringBuffer.append("\"");
        for(int i = 0; i < fromStringLen; i++)
        {
            char ch = fromString.charAt(i);
            switch(ch)
            {
            case 92: // '\\'
                toStringBuffer.append("\\\\");
                break;

            case 39: // '\''
                toStringBuffer.append("\\'");
                break;

            case 34: // '"'
                toStringBuffer.append("\\\"");
                break;

            case 10: // '\n'
                toStringBuffer.append("\\n");
                break;

            case 9: // '\t'
                toStringBuffer.append("\\t");
                break;

            case 13: // '\r'
                toStringBuffer.append("\\r");
                break;

            case 12: // '\f'
                toStringBuffer.append("\\f");
                break;

            default:
                if(ch >= ' ' && ch <= '~')
                    toStringBuffer.append(ch);
                else
                    toStringBuffer.append(getUnicodeStringFromChar(ch));
                break;
            }
        }

        toStringBuffer.append("\"");
        return toStringBuffer.toString();
    }

    public static String getUnicodeStringFromChar(char ch)
    {
        String s = Integer.toHexString(ch);
        switch(s.length())
        {
        case 1: // '\001'
            return (new StringBuilder()).append("\\u000").append(s).toString();

        case 2: // '\002'
            return (new StringBuilder()).append("\\u00").append(s).toString();

        case 3: // '\003'
            return (new StringBuilder()).append("\\u0").append(s).toString();

        case 4: // '\004'
            return (new StringBuilder()).append("\\u").append(s).toString();
        }
        throw new AssertionError((new StringBuilder()).append("invalid hex string '").append(s).append("' from char '").append(ch).append("'").toString());
    }

    public static String getUnEscapedStringOf(String str)
    {
        StringBuilder buf = new StringBuilder();
        CharacterIterator iter = new StringCharacterIterator(str);
        for(char ch = iter.first(); ch != '\uFFFF'; ch = iter.next())
        {
            if(ch != '\\')
            {
                buf.append(ch);
                continue;
            }
            ch = iter.next();
            if(ch == '\\')
            {
                buf.append(ch);
                continue;
            }
            char format;
            if((format = getCFormatChar(ch)) != 0)
            {
                buf.append(format);
                continue;
            }
            if(ch == 'u')
            {
                StringBuilder mini = new StringBuilder(4);
                for(int i = 0; i < 4; i++)
                    mini.append(iter.next());

                buf.append((char)Integer.parseInt(mini.toString(), 16));
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unexpected char: ").append(ch).toString());
            }
        }

        return buf.toString();
    }

    public static char getCFormatChar(char c)
    {
        switch(c)
        {
        case 110: // 'n'
            return '\n';

        case 116: // 't'
            return '\t';

        case 114: // 'r'
            return '\r';

        case 98: // 'b'
            return '\b';

        case 102: // 'f'
            return '\f';

        case 34: // '"'
            return '"';

        case 39: // '\''
            return '\'';
        }
        return '\0';
    }

    public static final String lineSeparator = System.getProperty("line.separator");
    static final boolean $assertionsDisabled = !soot/util/StringTools.desiredAssertionStatus();

}
