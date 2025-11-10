// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import com.lowagie.text.*;
import com.lowagie.text.html.Markup;
import com.lowagie.text.pdf.HyphenationAuto;
import com.lowagie.text.pdf.HyphenationEvent;
import java.awt.Color;
import java.util.*;

// Referenced classes of package com.lowagie.text.html.simpleparser:
//            ChainedProperties

public class FactoryProperties
{

    public FactoryProperties()
    {
        fontImp = FontFactory.getFontImp();
    }

    public Chunk createChunk(String s, ChainedProperties chainedproperties)
    {
        Font font = getFont(chainedproperties);
        float f = font.getSize();
        f /= 2.0F;
        Chunk chunk = new Chunk(s, font);
        if(chainedproperties.hasProperty("sub"))
            chunk.setTextRise(-f);
        else
        if(chainedproperties.hasProperty("sup"))
            chunk.setTextRise(f);
        chunk.setHyphenation(getHyphenation(chainedproperties));
        return chunk;
    }

    private static void setParagraphLeading(Paragraph paragraph, String s)
    {
        if(s == null)
        {
            paragraph.setLeading(0.0F, 1.5F);
            return;
        }
        StringTokenizer stringtokenizer;
        float f;
        stringtokenizer = new StringTokenizer(s, " ,");
        String s1 = stringtokenizer.nextToken();
        f = Float.parseFloat(s1);
        if(!stringtokenizer.hasMoreTokens())
        {
            paragraph.setLeading(f, 0.0F);
            return;
        }
        try
        {
            String s2 = stringtokenizer.nextToken();
            float f1 = Float.parseFloat(s2);
            paragraph.setLeading(f, f1);
        }
        catch(Exception exception)
        {
            paragraph.setLeading(0.0F, 1.5F);
        }
        return;
    }

    public static Paragraph createParagraph(HashMap hashmap)
    {
        Paragraph paragraph = new Paragraph();
        String s = (String)hashmap.get("align");
        if(s != null)
            if(s.equalsIgnoreCase("center"))
                paragraph.setAlignment(1);
            else
            if(s.equalsIgnoreCase("right"))
                paragraph.setAlignment(2);
            else
            if(s.equalsIgnoreCase("justify"))
                paragraph.setAlignment(3);
        paragraph.setHyphenation(getHyphenation(hashmap));
        setParagraphLeading(paragraph, (String)hashmap.get("leading"));
        return paragraph;
    }

    public static void createParagraph(Paragraph paragraph, ChainedProperties chainedproperties)
    {
        String s = chainedproperties.getProperty("align");
        if(s != null)
            if(s.equalsIgnoreCase("center"))
                paragraph.setAlignment(1);
            else
            if(s.equalsIgnoreCase("right"))
                paragraph.setAlignment(2);
            else
            if(s.equalsIgnoreCase("justify"))
                paragraph.setAlignment(3);
        paragraph.setHyphenation(getHyphenation(chainedproperties));
        setParagraphLeading(paragraph, chainedproperties.getProperty("leading"));
        s = chainedproperties.getProperty("before");
        if(s != null)
            try
            {
                paragraph.setSpacingBefore(Float.parseFloat(s));
            }
            catch(Exception exception) { }
        s = chainedproperties.getProperty("after");
        if(s != null)
            try
            {
                paragraph.setSpacingAfter(Float.parseFloat(s));
            }
            catch(Exception exception1) { }
        s = chainedproperties.getProperty("extraparaspace");
        if(s != null)
            try
            {
                paragraph.setExtraParagraphSpace(Float.parseFloat(s));
            }
            catch(Exception exception2) { }
    }

    public static Paragraph createParagraph(ChainedProperties chainedproperties)
    {
        Paragraph paragraph = new Paragraph();
        createParagraph(paragraph, chainedproperties);
        return paragraph;
    }

    public static ListItem createListItem(ChainedProperties chainedproperties)
    {
        ListItem listitem = new ListItem();
        createParagraph(listitem, chainedproperties);
        return listitem;
    }

    public Font getFont(ChainedProperties chainedproperties)
    {
        String s = chainedproperties.getProperty("face");
        if(s != null)
        {
            StringTokenizer stringtokenizer = new StringTokenizer(s, ",");
            do
            {
                if(!stringtokenizer.hasMoreTokens())
                    break;
                s = stringtokenizer.nextToken().trim();
                if(s.startsWith("\""))
                    s = s.substring(1);
                if(s.endsWith("\""))
                    s = s.substring(0, s.length() - 1);
            } while(!fontImp.isRegistered(s));
        }
        int i = 0;
        if(chainedproperties.hasProperty("i"))
            i |= 2;
        if(chainedproperties.hasProperty("b"))
            i |= 1;
        if(chainedproperties.hasProperty("u"))
            i |= 4;
        if(chainedproperties.hasProperty("s"))
            i |= 8;
        String s1 = chainedproperties.getProperty("size");
        float f = 12F;
        if(s1 != null)
            f = Float.parseFloat(s1);
        Color color = Markup.decodeColor(chainedproperties.getProperty("color"));
        String s2 = chainedproperties.getProperty("encoding");
        if(s2 == null)
            s2 = "Cp1252";
        return fontImp.getFont(s, s2, true, f, i, color);
    }

    public static HyphenationEvent getHyphenation(ChainedProperties chainedproperties)
    {
        return getHyphenation(chainedproperties.getProperty("hyphenation"));
    }

    public static HyphenationEvent getHyphenation(HashMap hashmap)
    {
        return getHyphenation((String)hashmap.get("hyphenation"));
    }

    public static HyphenationEvent getHyphenation(String s)
    {
        if(s == null || s.length() == 0)
            return null;
        String s1 = s;
        String s2 = null;
        int i = 2;
        int j = 2;
        int k = s.indexOf('_');
        if(k == -1)
            return new HyphenationAuto(s1, s2, i, j);
        s1 = s.substring(0, k);
        s2 = s.substring(k + 1);
        k = s2.indexOf(',');
        if(k == -1)
            return new HyphenationAuto(s1, s2, i, j);
        s = s2.substring(k + 1);
        s2 = s2.substring(0, k);
        k = s.indexOf(',');
        if(k == -1)
        {
            i = Integer.parseInt(s);
        } else
        {
            i = Integer.parseInt(s.substring(0, k));
            j = Integer.parseInt(s.substring(k + 1));
        }
        return new HyphenationAuto(s1, s2, i, j);
    }

    public static void insertStyle(HashMap hashmap)
    {
        String s = (String)hashmap.get("style");
        if(s == null)
            return;
        Properties properties = Markup.parseAttributes(s);
        Iterator iterator = properties.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s1 = (String)iterator.next();
            if(s1.equals("font-family"))
                hashmap.put("face", properties.getProperty(s1));
            else
            if(s1.equals("font-size"))
                hashmap.put("size", Float.toString(Markup.parseLength(properties.getProperty(s1))) + "px");
            else
            if(s1.equals("font-style"))
            {
                String s2 = properties.getProperty(s1).trim().toLowerCase();
                if(s2.equals("italic") || s2.equals("oblique"))
                    hashmap.put("i", null);
            } else
            if(s1.equals("font-weight"))
            {
                String s3 = properties.getProperty(s1).trim().toLowerCase();
                if(s3.equals("bold") || s3.equals("700") || s3.equals("800") || s3.equals("900"))
                    hashmap.put("b", null);
            } else
            if(s1.equals("text-decoration"))
            {
                String s4 = properties.getProperty(s1).trim().toLowerCase();
                if(s4.equals("underline"))
                    hashmap.put("u", null);
            } else
            if(s1.equals("color"))
            {
                Color color = Markup.decodeColor(properties.getProperty(s1));
                if(color != null)
                {
                    int i = color.getRGB();
                    String s7 = Integer.toHexString(i);
                    s7 = "000000" + s7;
                    s7 = "#" + s7.substring(s7.length() - 6);
                    hashmap.put("color", s7);
                }
            } else
            if(s1.equals("line-height"))
            {
                String s5 = properties.getProperty(s1).trim();
                float f = Markup.parseLength(properties.getProperty(s1));
                if(s5.endsWith("%"))
                    hashmap.put("leading", "0," + f / 100F);
                else
                if("normal".equalsIgnoreCase(s5))
                    hashmap.put("leading", "0,1.5");
                else
                    hashmap.put("leading", f + ",0");
            } else
            if(s1.equals("text-align"))
            {
                String s6 = properties.getProperty(s1).trim().toLowerCase();
                hashmap.put("align", s6);
            }
        } while(true);
    }

    public static void insertStyle(HashMap hashmap, ChainedProperties chainedproperties)
    {
        String s = (String)hashmap.get("style");
        if(s == null)
            return;
        Properties properties = Markup.parseAttributes(s);
        Iterator iterator = properties.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s1 = (String)iterator.next();
            if(s1.equals("font-family"))
                hashmap.put("face", properties.getProperty(s1));
            else
            if(s1.equals("font-size"))
            {
                float f = Markup.parseLength(chainedproperties.getProperty("size"), 12F);
                if(f <= 0.0F)
                    f = 12F;
                hashmap.put("size", Float.toString(Markup.parseLength(properties.getProperty(s1), f)) + "pt");
            } else
            if(s1.equals("font-style"))
            {
                String s2 = properties.getProperty(s1).trim().toLowerCase();
                if(s2.equals("italic") || s2.equals("oblique"))
                    hashmap.put("i", null);
            } else
            if(s1.equals("font-weight"))
            {
                String s3 = properties.getProperty(s1).trim().toLowerCase();
                if(s3.equals("bold") || s3.equals("700") || s3.equals("800") || s3.equals("900"))
                    hashmap.put("b", null);
            } else
            if(s1.equals("text-decoration"))
            {
                String s4 = properties.getProperty(s1).trim().toLowerCase();
                if(s4.equals("underline"))
                    hashmap.put("u", null);
            } else
            if(s1.equals("color"))
            {
                Color color = Markup.decodeColor(properties.getProperty(s1));
                if(color != null)
                {
                    int i = color.getRGB();
                    String s7 = Integer.toHexString(i);
                    s7 = "000000" + s7;
                    s7 = "#" + s7.substring(s7.length() - 6);
                    hashmap.put("color", s7);
                }
            } else
            if(s1.equals("line-height"))
            {
                String s5 = properties.getProperty(s1).trim();
                float f1 = Markup.parseLength(chainedproperties.getProperty("size"), 12F);
                if(f1 <= 0.0F)
                    f1 = 12F;
                float f2 = Markup.parseLength(properties.getProperty(s1), f1);
                if(s5.endsWith("%"))
                {
                    hashmap.put("leading", "0," + f2 / 100F);
                    return;
                }
                if("normal".equalsIgnoreCase(s5))
                {
                    hashmap.put("leading", "0,1.5");
                    return;
                }
                hashmap.put("leading", f2 + ",0");
            } else
            if(s1.equals("text-align"))
            {
                String s6 = properties.getProperty(s1).trim().toLowerCase();
                hashmap.put("align", s6);
            }
        } while(true);
    }

    public FontFactoryImp getFontImp()
    {
        return fontImp;
    }

    public void setFontImp(FontFactoryImp fontfactoryimp)
    {
        fontImp = fontfactoryimp;
    }

    private FontFactoryImp fontImp;
    public static HashMap followTags;

    static 
    {
        followTags = new HashMap();
        followTags.put("i", "i");
        followTags.put("b", "b");
        followTags.put("u", "u");
        followTags.put("sub", "sub");
        followTags.put("sup", "sup");
        followTags.put("em", "i");
        followTags.put("strong", "b");
        followTags.put("s", "s");
        followTags.put("strike", "s");
    }
}
