// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import com.lowagie.text.ElementTags;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.html:
//            HtmlPeer, HtmlTags

public class HtmlTagMap extends HashMap
{

    public HtmlTagMap()
    {
        HtmlPeer htmlpeer = new HtmlPeer("itext", "html");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "span");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("chunk", "font");
        htmlpeer.addAlias("font", "face");
        htmlpeer.addAlias("size", "point-size");
        htmlpeer.addAlias("color", "color");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("anchor", "a");
        htmlpeer.addAlias("name", "name");
        htmlpeer.addAlias("reference", "href");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", "p");
        htmlpeer.addAlias("align", "align");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", "div");
        htmlpeer.addAlias("align", "align");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[0]);
        htmlpeer.addValue("size", "20");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[1]);
        htmlpeer.addValue("size", "18");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[2]);
        htmlpeer.addValue("size", "16");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[3]);
        htmlpeer.addValue("size", "14");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[4]);
        htmlpeer.addValue("size", "12");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("paragraph", HtmlTags.H[5]);
        htmlpeer.addValue("size", "10");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("list", "ol");
        htmlpeer.addValue("numbered", "true");
        htmlpeer.addValue("symbolindent", "20");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("list", "ul");
        htmlpeer.addValue("numbered", "false");
        htmlpeer.addValue("symbolindent", "20");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("listitem", "li");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "i");
        htmlpeer.addValue("fontstyle", "italic");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "em");
        htmlpeer.addValue("fontstyle", "italic");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "b");
        htmlpeer.addValue("fontstyle", "bold");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "strong");
        htmlpeer.addValue("fontstyle", "bold");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "s");
        htmlpeer.addValue("fontstyle", "line-through");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "code");
        htmlpeer.addValue("font", "Courier");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "var");
        htmlpeer.addValue("font", "Courier");
        htmlpeer.addValue("fontstyle", "italic");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("phrase", "u");
        htmlpeer.addValue("fontstyle", "underline");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("chunk", "sup");
        htmlpeer.addValue(ElementTags.SUBSUPSCRIPT, "6.0");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("chunk", "sub");
        htmlpeer.addValue(ElementTags.SUBSUPSCRIPT, "-6.0");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("horizontalrule", "hr");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("table", "table");
        htmlpeer.addAlias("width", "width");
        htmlpeer.addAlias("backgroundcolor", "bgcolor");
        htmlpeer.addAlias("bordercolor", "bordercolor");
        htmlpeer.addAlias("columns", "cols");
        htmlpeer.addAlias("cellpadding", "cellpadding");
        htmlpeer.addAlias("cellspacing", "cellspacing");
        htmlpeer.addAlias("borderwidth", "border");
        htmlpeer.addAlias("align", "align");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("row", "tr");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("cell", "td");
        htmlpeer.addAlias("width", "width");
        htmlpeer.addAlias("backgroundcolor", "bgcolor");
        htmlpeer.addAlias("bordercolor", "bordercolor");
        htmlpeer.addAlias("colspan", "colspan");
        htmlpeer.addAlias("rowspan", "rowspan");
        htmlpeer.addAlias("nowrap", "nowrap");
        htmlpeer.addAlias("horizontalalign", "align");
        htmlpeer.addAlias("verticalalign", "valign");
        htmlpeer.addValue("header", "false");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("cell", "th");
        htmlpeer.addAlias("width", "width");
        htmlpeer.addAlias("backgroundcolor", "bgcolor");
        htmlpeer.addAlias("bordercolor", "bordercolor");
        htmlpeer.addAlias("colspan", "colspan");
        htmlpeer.addAlias("rowspan", "rowspan");
        htmlpeer.addAlias("nowrap", "nowrap");
        htmlpeer.addAlias("horizontalalign", "align");
        htmlpeer.addAlias("verticalalign", "valign");
        htmlpeer.addValue("header", "true");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("image", "img");
        htmlpeer.addAlias("url", "src");
        htmlpeer.addAlias("alt", "alt");
        htmlpeer.addAlias("plainwidth", "width");
        htmlpeer.addAlias("plainheight", "height");
        put(htmlpeer.getAlias(), htmlpeer);
        htmlpeer = new HtmlPeer("newline", "br");
        put(htmlpeer.getAlias(), htmlpeer);
    }

    public static boolean isHtml(String s)
    {
        return "html".equalsIgnoreCase(s);
    }

    public static boolean isHead(String s)
    {
        return "head".equalsIgnoreCase(s);
    }

    public static boolean isMeta(String s)
    {
        return "meta".equalsIgnoreCase(s);
    }

    public static boolean isLink(String s)
    {
        return "link".equalsIgnoreCase(s);
    }

    public static boolean isTitle(String s)
    {
        return "title".equalsIgnoreCase(s);
    }

    public static boolean isBody(String s)
    {
        return "body".equalsIgnoreCase(s);
    }

    public static boolean isSpecialTag(String s)
    {
        return isHtml(s) || isHead(s) || isMeta(s) || isLink(s) || isBody(s);
    }

    private static final long serialVersionUID = 0x4960b99fca0c4f86L;
}
