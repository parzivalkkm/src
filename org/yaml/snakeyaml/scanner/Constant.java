// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constant.java

package org.yaml.snakeyaml.scanner;

import java.util.Arrays;

public final class Constant
{

    private Constant(String content)
    {
        contains = new boolean[128];
        noASCII = false;
        Arrays.fill(contains, false);
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < content.length(); i++)
        {
            int c = content.codePointAt(i);
            if(c < 128)
                contains[c] = true;
            else
                sb.appendCodePoint(c);
        }

        if(sb.length() > 0)
        {
            noASCII = true;
            this.content = sb.toString();
        }
    }

    public boolean has(int c)
    {
        return c >= 128 ? noASCII && content.indexOf(c) != -1 : contains[c];
    }

    public boolean hasNo(int c)
    {
        return !has(c);
    }

    public boolean has(int c, String additional)
    {
        return has(c) || additional.indexOf(c) != -1;
    }

    public boolean hasNo(int c, String additional)
    {
        return !has(c, additional);
    }

    private static final String ALPHA_S = "abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_";
    private static final String LINEBR_S = "\n\205\u2028\u2029";
    private static final String FULL_LINEBR_S = "\r\n\205\u2028\u2029";
    private static final String NULL_OR_LINEBR_S = "\000\r\n\205\u2028\u2029";
    private static final String NULL_BL_LINEBR_S = " \000\r\n\205\u2028\u2029";
    private static final String NULL_BL_T_LINEBR_S = "\t \000\r\n\205\u2028\u2029";
    private static final String NULL_BL_T_S = "\000 \t";
    private static final String URI_CHARS_S = "abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%";
    public static final Constant LINEBR = new Constant("\n\205\u2028\u2029");
    public static final Constant NULL_OR_LINEBR = new Constant("\000\r\n\205\u2028\u2029");
    public static final Constant NULL_BL_LINEBR = new Constant(" \000\r\n\205\u2028\u2029");
    public static final Constant NULL_BL_T_LINEBR = new Constant("\t \000\r\n\205\u2028\u2029");
    public static final Constant NULL_BL_T = new Constant("\000 \t");
    public static final Constant URI_CHARS = new Constant("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%");
    public static final Constant ALPHA = new Constant("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_");
    private String content;
    boolean contains[];
    boolean noASCII;

}
