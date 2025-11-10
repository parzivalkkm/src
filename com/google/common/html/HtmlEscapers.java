// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HtmlEscapers.java

package com.google.common.html;

import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

public final class HtmlEscapers
{

    public static Escaper htmlEscaper()
    {
        return HTML_ESCAPER;
    }

    private HtmlEscapers()
    {
    }

    private static final Escaper HTML_ESCAPER = Escapers.builder().addEscape('"', "&quot;").addEscape('\'', "&#39;").addEscape('&', "&amp;").addEscape('<', "&lt;").addEscape('>', "&gt;").build();

}
