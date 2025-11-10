// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import java.awt.Color;
import java.util.Properties;
import java.util.StringTokenizer;

// Referenced classes of package com.lowagie.text.html:
//            WebColors

public class Markup
{

    public Markup()
    {
    }

    public static float parseLength(String s)
    {
        int i = 0;
        int j = s.length();
        boolean flag = true;
        do
        {
            if(!flag || i >= j)
                break;
            switch(s.charAt(i))
            {
            case 43: // '+'
            case 45: // '-'
            case 46: // '.'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
                i++;
                break;

            case 44: // ','
            case 47: // '/'
            default:
                flag = false;
                break;
            }
        } while(true);
        if(i == 0)
            return 0.0F;
        if(i == j)
            return Float.parseFloat(s + "f");
        float f = Float.parseFloat(s.substring(0, i) + "f");
        s = s.substring(i);
        if(s.startsWith("in"))
            return f * 72F;
        if(s.startsWith("cm"))
            return (f / 2.54F) * 72F;
        if(s.startsWith("mm"))
            return (f / 25.4F) * 72F;
        if(s.startsWith("pc"))
            return f * 12F;
        else
            return f;
    }

    public static float parseLength(String s, float f)
    {
        if(s == null)
            return 0.0F;
        int i = 0;
        int j = s.length();
        boolean flag = true;
        do
        {
            if(!flag || i >= j)
                break;
            switch(s.charAt(i))
            {
            case 43: // '+'
            case 45: // '-'
            case 46: // '.'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
                i++;
                break;

            case 44: // ','
            case 47: // '/'
            default:
                flag = false;
                break;
            }
        } while(true);
        if(i == 0)
            return 0.0F;
        if(i == j)
            return Float.parseFloat(s + "f");
        float f1 = Float.parseFloat(s.substring(0, i) + "f");
        s = s.substring(i);
        if(s.startsWith("in"))
            return f1 * 72F;
        if(s.startsWith("cm"))
            return (f1 / 2.54F) * 72F;
        if(s.startsWith("mm"))
            return (f1 / 25.4F) * 72F;
        if(s.startsWith("pc"))
            return f1 * 12F;
        if(s.startsWith("em"))
            return f1 * f;
        if(s.startsWith("ex"))
            return (f1 * f) / 2.0F;
        else
            return f1;
    }

    public static Color decodeColor(String s)
    {
        if(s == null)
            return null;
        s = s.toLowerCase().trim();
        try
        {
            return WebColors.getRGBColor(s);
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return null;
        }
    }

    public static Properties parseAttributes(String s)
    {
        Properties properties = new Properties();
        if(s == null)
            return properties;
        StringTokenizer stringtokenizer = new StringTokenizer(s, ";");
        do
        {
            if(!stringtokenizer.hasMoreTokens())
                break;
            StringTokenizer stringtokenizer1 = new StringTokenizer(stringtokenizer.nextToken(), ":");
            if(stringtokenizer1.hasMoreTokens())
            {
                String s1 = stringtokenizer1.nextToken().trim();
                if(stringtokenizer1.hasMoreTokens())
                {
                    String s2 = stringtokenizer1.nextToken().trim();
                    if(s2.startsWith("\""))
                        s2 = s2.substring(1);
                    if(s2.endsWith("\""))
                        s2 = s2.substring(0, s2.length() - 1);
                    properties.setProperty(s1.toLowerCase(), s2);
                }
            }
        } while(true);
        return properties;
    }

    public static String removeComment(String s, String s1, String s2)
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i = 0;
        int j = s2.length();
        for(int k = s.indexOf(s1, i); k > -1; k = s.indexOf(s1, i))
        {
            stringbuffer.append(s.substring(i, k));
            i = s.indexOf(s2, k) + j;
        }

        stringbuffer.append(s.substring(i));
        return stringbuffer.toString();
    }

    public static final String ITEXT_TAG = "tag";
    public static final String HTML_TAG_BODY = "body";
    public static final String HTML_TAG_DIV = "div";
    public static final String HTML_TAG_LINK = "link";
    public static final String HTML_TAG_SPAN = "span";
    public static final String HTML_ATTR_HEIGHT = "height";
    public static final String HTML_ATTR_HREF = "href";
    public static final String HTML_ATTR_REL = "rel";
    public static final String HTML_ATTR_STYLE = "style";
    public static final String HTML_ATTR_TYPE = "type";
    public static final String HTML_ATTR_STYLESHEET = "stylesheet";
    public static final String HTML_ATTR_WIDTH = "width";
    public static final String HTML_ATTR_CSS_CLASS = "class";
    public static final String HTML_ATTR_CSS_ID = "id";
    public static final String HTML_VALUE_JAVASCRIPT = "text/javascript";
    public static final String HTML_VALUE_CSS = "text/css";
    public static final String CSS_KEY_BGCOLOR = "background-color";
    public static final String CSS_KEY_COLOR = "color";
    public static final String CSS_KEY_DISPLAY = "display";
    public static final String CSS_KEY_FONTFAMILY = "font-family";
    public static final String CSS_KEY_FONTSIZE = "font-size";
    public static final String CSS_KEY_FONTSTYLE = "font-style";
    public static final String CSS_KEY_FONTWEIGHT = "font-weight";
    public static final String CSS_KEY_LINEHEIGHT = "line-height";
    public static final String CSS_KEY_MARGIN = "margin";
    public static final String CSS_KEY_MARGINLEFT = "margin-left";
    public static final String CSS_KEY_MARGINRIGHT = "margin-right";
    public static final String CSS_KEY_MARGINTOP = "margin-top";
    public static final String CSS_KEY_MARGINBOTTOM = "margin-bottom";
    public static final String CSS_KEY_PADDING = "padding";
    public static final String CSS_KEY_PADDINGLEFT = "padding-left";
    public static final String CSS_KEY_PADDINGRIGHT = "padding-right";
    public static final String CSS_KEY_PADDINGTOP = "padding-top";
    public static final String CSS_KEY_PADDINGBOTTOM = "padding-bottom";
    public static final String CSS_KEY_BORDERCOLOR = "border-color";
    public static final String CSS_KEY_BORDERWIDTH = "border-width";
    public static final String CSS_KEY_BORDERWIDTHLEFT = "border-left-width";
    public static final String CSS_KEY_BORDERWIDTHRIGHT = "border-right-width";
    public static final String CSS_KEY_BORDERWIDTHTOP = "border-top-width";
    public static final String CSS_KEY_BORDERWIDTHBOTTOM = "border-bottom-width";
    public static final String CSS_KEY_PAGE_BREAK_AFTER = "page-break-after";
    public static final String CSS_KEY_PAGE_BREAK_BEFORE = "page-break-before";
    public static final String CSS_KEY_TEXTALIGN = "text-align";
    public static final String CSS_KEY_TEXTDECORATION = "text-decoration";
    public static final String CSS_KEY_VERTICALALIGN = "vertical-align";
    public static final String CSS_KEY_VISIBILITY = "visibility";
    public static final String CSS_VALUE_ALWAYS = "always";
    public static final String CSS_VALUE_BLOCK = "block";
    public static final String CSS_VALUE_BOLD = "bold";
    public static final String CSS_VALUE_HIDDEN = "hidden";
    public static final String CSS_VALUE_INLINE = "inline";
    public static final String CSS_VALUE_ITALIC = "italic";
    public static final String CSS_VALUE_LINETHROUGH = "line-through";
    public static final String CSS_VALUE_LISTITEM = "list-item";
    public static final String CSS_VALUE_NONE = "none";
    public static final String CSS_VALUE_NORMAL = "normal";
    public static final String CSS_VALUE_OBLIQUE = "oblique";
    public static final String CSS_VALUE_TABLE = "table";
    public static final String CSS_VALUE_TABLEROW = "table-row";
    public static final String CSS_VALUE_TABLECELL = "table-cell";
    public static final String CSS_VALUE_TEXTALIGNLEFT = "left";
    public static final String CSS_VALUE_TEXTALIGNRIGHT = "right";
    public static final String CSS_VALUE_TEXTALIGNCENTER = "center";
    public static final String CSS_VALUE_TEXTALIGNJUSTIFY = "justify";
    public static final String CSS_VALUE_UNDERLINE = "underline";
    public static final float DEFAULT_FONT_SIZE = 12F;
}
