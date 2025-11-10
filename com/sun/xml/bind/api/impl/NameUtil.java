// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameUtil.java

package com.sun.xml.bind.api.impl;

import java.util.*;

class NameUtil
{

    NameUtil()
    {
    }

    protected boolean isPunct(char c)
    {
        return c == '-' || c == '.' || c == ':' || c == '_' || c == '\267' || c == '\u0387' || c == '\u06DD' || c == '\u06DE';
    }

    protected static boolean isDigit(char c)
    {
        return c >= '0' && c <= '9' || Character.isDigit(c);
    }

    protected static boolean isUpper(char c)
    {
        return c >= 'A' && c <= 'Z' || Character.isUpperCase(c);
    }

    protected static boolean isLower(char c)
    {
        return c >= 'a' && c <= 'z' || Character.isLowerCase(c);
    }

    protected boolean isLetter(char c)
    {
        return c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || Character.isLetter(c);
    }

    private String toLowerCase(String s)
    {
        return s.toLowerCase(Locale.ENGLISH);
    }

    private String toUpperCase(char c)
    {
        return String.valueOf(c).toUpperCase(Locale.ENGLISH);
    }

    private String toUpperCase(String s)
    {
        return s.toUpperCase(Locale.ENGLISH);
    }

    public String capitalize(String s)
    {
        if(!isLower(s.charAt(0)))
        {
            return s;
        } else
        {
            StringBuilder sb = new StringBuilder(s.length());
            sb.append(toUpperCase(s.charAt(0)));
            sb.append(toLowerCase(s.substring(1)));
            return sb.toString();
        }
    }

    private int nextBreak(String s, int start)
    {
        int n = s.length();
        char c1 = s.charAt(start);
        int t1 = classify(c1);
        for(int i = start + 1; i < n; i++)
        {
            int t0 = t1;
            c1 = s.charAt(i);
            t1 = classify(c1);
            switch(actionTable[t0 * 5 + t1])
            {
            default:
                break;

            case 0: // '\0'
                if(isPunct(c1))
                    return i;
                break;

            case 1: // '\001'
                if(i >= n - 1)
                    break;
                char c2 = s.charAt(i + 1);
                if(isLower(c2))
                    return i;
                break;

            case 2: // '\002'
                return i;
            }
        }

        return -1;
    }

    private static byte decideAction(int t0, int t1)
    {
        if(t0 == 4 && t1 == 4)
            return 0;
        if(!xor(t0 == 3, t1 == 3))
            return 2;
        if(t0 == 1 && t1 != 1)
            return 2;
        if(!xor(t0 <= 2, t1 <= 2))
            return 2;
        if(!xor(t0 == 2, t1 == 2))
            return 2;
        return ((byte)(t0 != 0 || t1 != 0 ? 3 : 1));
    }

    private static boolean xor(boolean x, boolean y)
    {
        return x && y || !x && !y;
    }

    protected int classify(char c0)
    {
        switch(Character.getType(c0))
        {
        case 1: // '\001'
            return 0;

        case 2: // '\002'
            return 1;

        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            return 2;

        case 9: // '\t'
            return 3;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        default:
            return 4;
        }
    }

    public List toWordList(String s)
    {
        ArrayList ss = new ArrayList();
        int n = s.length();
        int i = 0;
        do
        {
            if(i >= n)
                break;
            for(; i < n && isPunct(s.charAt(i)); i++);
            if(i >= n)
                break;
            int b = nextBreak(s, i);
            String w = b != -1 ? s.substring(i, b) : s.substring(i);
            ss.add(escape(capitalize(w)));
            if(b == -1)
                break;
            i = b;
        } while(true);
        return ss;
    }

    protected String toMixedCaseName(List ss, boolean startUpper)
    {
        StringBuilder sb = new StringBuilder();
        if(!ss.isEmpty())
        {
            sb.append(startUpper ? (String)ss.get(0) : toLowerCase((String)ss.get(0)));
            for(int i = 1; i < ss.size(); i++)
                sb.append((String)ss.get(i));

        }
        return sb.toString();
    }

    protected String toMixedCaseVariableName(String ss[], boolean startUpper, boolean cdrUpper)
    {
        if(cdrUpper)
        {
            for(int i = 1; i < ss.length; i++)
                ss[i] = capitalize(ss[i]);

        }
        StringBuilder sb = new StringBuilder();
        if(ss.length > 0)
        {
            sb.append(startUpper ? ss[0] : toLowerCase(ss[0]));
            for(int i = 1; i < ss.length; i++)
                sb.append(ss[i]);

        }
        return sb.toString();
    }

    public String toConstantName(String s)
    {
        return toConstantName(toWordList(s));
    }

    public String toConstantName(List ss)
    {
        StringBuilder sb = new StringBuilder();
        if(!ss.isEmpty())
        {
            sb.append(toUpperCase((String)ss.get(0)));
            for(int i = 1; i < ss.size(); i++)
            {
                sb.append('_');
                sb.append(toUpperCase((String)ss.get(i)));
            }

        }
        return sb.toString();
    }

    public static void escape(StringBuilder sb, String s, int start)
    {
        int n = s.length();
        for(int i = start; i < n; i++)
        {
            char c = s.charAt(i);
            if(Character.isJavaIdentifierPart(c))
            {
                sb.append(c);
                continue;
            }
            sb.append('_');
            if(c <= '\017')
                sb.append("000");
            else
            if(c <= '\377')
                sb.append("00");
            else
            if(c <= '\u0FFF')
                sb.append('0');
            sb.append(Integer.toString(c, 16));
        }

    }

    private static String escape(String s)
    {
        int n = s.length();
        for(int i = 0; i < n; i++)
            if(!Character.isJavaIdentifierPart(s.charAt(i)))
            {
                StringBuilder sb = new StringBuilder(s.substring(0, i));
                escape(sb, s, i);
                return sb.toString();
            }

        return s;
    }

    protected static final int UPPER_LETTER = 0;
    protected static final int LOWER_LETTER = 1;
    protected static final int OTHER_LETTER = 2;
    protected static final int DIGIT = 3;
    protected static final int OTHER = 4;
    private static final byte actionTable[];
    private static final byte ACTION_CHECK_PUNCT = 0;
    private static final byte ACTION_CHECK_C2 = 1;
    private static final byte ACTION_BREAK = 2;
    private static final byte ACTION_NOBREAK = 3;

    static 
    {
        actionTable = new byte[25];
        for(int t0 = 0; t0 < 5; t0++)
        {
            for(int t1 = 0; t1 < 5; t1++)
                actionTable[t0 * 5 + t1] = decideAction(t0, t1);

        }

    }
}
