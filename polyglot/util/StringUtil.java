// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringUtil.java

package polyglot.util;


public class StringUtil
{

    public StringUtil()
    {
    }

    public static String getPackageComponent(String fullName)
    {
        int lastDot = fullName.lastIndexOf('.');
        return lastDot < 0 ? "" : fullName.substring(0, lastDot);
    }

    public static String getShortNameComponent(String fullName)
    {
        int lastDot = fullName.lastIndexOf('.');
        return lastDot < 0 ? fullName : fullName.substring(lastDot + 1);
    }

    public static boolean isNameShort(String name)
    {
        return name.indexOf('.') < 0;
    }

    public static String getFirstComponent(String fullName)
    {
        int firstDot = fullName.indexOf('.');
        return firstDot < 0 ? fullName : fullName.substring(0, firstDot);
    }

    public static String removeFirstComponent(String fullName)
    {
        int firstDot = fullName.indexOf('.');
        return firstDot < 0 ? "" : fullName.substring(firstDot + 1);
    }

    public static String escape(String s)
    {
        return escape(s, false);
    }

    public static String escape(char c)
    {
        return escape(String.valueOf(c), false);
    }

    public static String unicodeEscape(String s)
    {
        return escape(s, true);
    }

    public static String unicodeEscape(char c)
    {
        return escape(String.valueOf(c), true);
    }

    public static String escape(String s, boolean unicode)
    {
        StringBuffer sb = new StringBuffer(s.length());
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            escape(sb, c, unicode);
        }

        return sb.toString();
    }

    private static void escape(StringBuffer sb, char c, boolean unicode)
    {
        if(c > '\377')
        {
            if(unicode)
            {
                String s;
                for(s = Integer.toHexString(c); s.length() < 4; s = "0" + s);
                sb.append("\\u" + s);
            } else
            {
                sb.append(c);
            }
            return;
        }
        switch(c)
        {
        case 8: // '\b'
            sb.append("\\b");
            return;

        case 9: // '\t'
            sb.append("\\t");
            return;

        case 10: // '\n'
            sb.append("\\n");
            return;

        case 12: // '\f'
            sb.append("\\f");
            return;

        case 13: // '\r'
            sb.append("\\r");
            return;

        case 34: // '"'
            sb.append("\\" + c);
            return;

        case 39: // '\''
            sb.append("\\" + c);
            return;

        case 92: // '\\'
            sb.append("\\" + c);
            return;
        }
        if(c >= ' ' && c < '\177')
        {
            sb.append(c);
            return;
        } else
        {
            sb.append("\\" + (char)(48 + c / 64) + (char)(48 + (c & 0x3f) / 8) + (char)(48 + (c & 7)));
            return;
        }
    }

    public static String nth(int n)
    {
        StringBuffer s = new StringBuffer(String.valueOf(n));
        if(s.length() > 1 && s.charAt(s.length() - 2) == '1')
        {
            s.append("th");
            return s.toString();
        }
        char last = s.charAt(s.length() - 1);
        switch(last)
        {
        case 49: // '1'
            s.append("st");
            break;

        case 50: // '2'
            s.append("nd");
            break;

        case 51: // '3'
            s.append("rd");
            break;

        default:
            s.append("th");
            break;
        }
        return s.toString();
    }
}
