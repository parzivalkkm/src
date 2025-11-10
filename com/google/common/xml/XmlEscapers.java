// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlEscapers.java

package com.google.common.xml;

import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

public class XmlEscapers
{

    private XmlEscapers()
    {
    }

    public static Escaper xmlContentEscaper()
    {
        return XML_CONTENT_ESCAPER;
    }

    public static Escaper xmlAttributeEscaper()
    {
        return XML_ATTRIBUTE_ESCAPER;
    }

    private static final char MIN_ASCII_CONTROL_CHAR = 0;
    private static final char MAX_ASCII_CONTROL_CHAR = 31;
    private static final Escaper XML_ESCAPER;
    private static final Escaper XML_CONTENT_ESCAPER;
    private static final Escaper XML_ATTRIBUTE_ESCAPER;

    static 
    {
        com.google.common.escape.Escapers.Builder builder = Escapers.builder();
        builder.setSafeRange('\0', '\uFFFD');
        builder.setUnsafeReplacement("\uFFFD");
        for(char c = '\0'; c <= '\037'; c++)
            if(c != '\t' && c != '\n' && c != '\r')
                builder.addEscape(c, "\uFFFD");

        builder.addEscape('&', "&amp;");
        builder.addEscape('<', "&lt;");
        builder.addEscape('>', "&gt;");
        XML_CONTENT_ESCAPER = builder.build();
        builder.addEscape('\'', "&apos;");
        builder.addEscape('"', "&quot;");
        XML_ESCAPER = builder.build();
        builder.addEscape('\t', "&#x9;");
        builder.addEscape('\n', "&#xA;");
        builder.addEscape('\r', "&#xD;");
        XML_ATTRIBUTE_ESCAPER = builder.build();
    }
}
