// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import java.awt.Color;

public final class HtmlEncoder
{

    private HtmlEncoder()
    {
    }

    public static String encode(String s)
    {
        int i = s.length();
        StringBuffer stringbuffer = new StringBuffer();
        for(int j = 0; j < i; j++)
        {
            char c = s.charAt(j);
            if(c < '\u0100')
                stringbuffer.append(htmlCode[c]);
            else
                stringbuffer.append("&#").append(c).append(';');
        }

        return stringbuffer.toString();
    }

    public static String encode(Color color)
    {
        StringBuffer stringbuffer = new StringBuffer("#");
        if(color.getRed() < 16)
            stringbuffer.append('0');
        stringbuffer.append(Integer.toString(color.getRed(), 16));
        if(color.getGreen() < 16)
            stringbuffer.append('0');
        stringbuffer.append(Integer.toString(color.getGreen(), 16));
        if(color.getBlue() < 16)
            stringbuffer.append('0');
        stringbuffer.append(Integer.toString(color.getBlue(), 16));
        return stringbuffer.toString();
    }

    public static String getAlignment(int i)
    {
        switch(i)
        {
        case 0: // '\0'
            return "Left";

        case 1: // '\001'
            return "Center";

        case 2: // '\002'
            return "Right";

        case 3: // '\003'
        case 8: // '\b'
            return "Justify";

        case 4: // '\004'
            return "Top";

        case 5: // '\005'
            return "Middle";

        case 6: // '\006'
            return "Bottom";

        case 7: // '\007'
            return "Baseline";
        }
        return "";
    }

    private static final String htmlCode[];

    static 
    {
        htmlCode = new String[256];
        for(int i = 0; i < 10; i++)
            htmlCode[i] = "&#00" + i + ";";

        for(int j = 10; j < 32; j++)
            htmlCode[j] = "&#0" + j + ";";

        for(int k = 32; k < 128; k++)
            htmlCode[k] = String.valueOf((char)k);

        htmlCode[9] = "\t";
        htmlCode[10] = "<br />\n";
        htmlCode[34] = "&quot;";
        htmlCode[38] = "&amp;";
        htmlCode[60] = "&lt;";
        htmlCode[62] = "&gt;";
        for(int l = 128; l < 256; l++)
            htmlCode[l] = "&#" + l + ";";

    }
}
