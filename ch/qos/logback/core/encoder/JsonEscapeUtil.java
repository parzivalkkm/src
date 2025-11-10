// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonEscapeUtil.java

package ch.qos.logback.core.encoder;


public class JsonEscapeUtil
{

    public JsonEscapeUtil()
    {
    }

    private static String _computeEscapeCodeBelowASCII32(char c)
    {
        if(c > ' ')
        {
            throw new IllegalArgumentException("input must be less than 32");
        } else
        {
            StringBuilder sb = new StringBuilder(6);
            sb.append("\\u00");
            int highPart = c >> 4;
            sb.append(HEXADECIMALS_TABLE[highPart]);
            int lowPart = c & 0xf;
            sb.append(HEXADECIMALS_TABLE[lowPart]);
            return sb.toString();
        }
    }

    static String getObligatoryEscapeCode(char c)
    {
        if(c < ' ')
            return ESCAPE_CODES[c];
        if(c == '"')
            return "\\\"";
        if(c == '\\')
            return "\\/";
        else
            return null;
    }

    public static String jsonEscapeString(String input)
    {
        int length = input.length();
        int lenthWithLeeway = (int)((double)length * 1.1000000000000001D);
        StringBuilder sb = new StringBuilder(lenthWithLeeway);
        for(int i = 0; i < length; i++)
        {
            char c = input.charAt(i);
            String escaped = getObligatoryEscapeCode(c);
            if(escaped == null)
                sb.append(c);
            else
                sb.append(escaped);
        }

        return sb.toString();
    }

    protected static final char HEXADECIMALS_TABLE[] = "0123456789ABCDEF".toCharArray();
    static final int ESCAPE_CODES_COUNT = 32;
    static final String ESCAPE_CODES[];

    static 
    {
        ESCAPE_CODES = new String[32];
        for(char c = '\0'; c < ' '; c++)
            switch(c)
            {
            case 8: // '\b'
                ESCAPE_CODES[c] = "\\b";
                break;

            case 9: // '\t'
                ESCAPE_CODES[c] = "\\t";
                break;

            case 10: // '\n'
                ESCAPE_CODES[c] = "\\n";
                break;

            case 12: // '\f'
                ESCAPE_CODES[c] = "\\f";
                break;

            case 13: // '\r'
                ESCAPE_CODES[c] = "\\r";
                break;

            case 11: // '\013'
            default:
                ESCAPE_CODES[c] = _computeEscapeCodeBelowASCII32(c);
                break;
            }

    }
}
