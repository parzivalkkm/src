// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.awt.Color;
import java.util.Properties;
import java.util.Set;

// Referenced classes of package com.lowagie.text:
//            FontFactoryImp, Font

public final class FontFactory
{

    private FontFactory()
    {
    }

    public static Font getFont(String s, String s1, boolean flag, float f, int i, Color color)
    {
        return fontImp.getFont(s, s1, flag, f, i, color);
    }

    public static Font getFont(String s, String s1, boolean flag, float f, int i, Color color, boolean flag1)
    {
        return fontImp.getFont(s, s1, flag, f, i, color, flag1);
    }

    public static Font getFont(Properties properties)
    {
        fontImp.defaultEmbedding = defaultEmbedding;
        fontImp.defaultEncoding = defaultEncoding;
        return fontImp.getFont(properties);
    }

    public static Font getFont(String s, String s1, boolean flag, float f, int i)
    {
        return getFont(s, s1, flag, f, i, null);
    }

    public static Font getFont(String s, String s1, boolean flag, float f)
    {
        return getFont(s, s1, flag, f, -1, null);
    }

    public static Font getFont(String s, String s1, boolean flag)
    {
        return getFont(s, s1, flag, -1F, -1, null);
    }

    public static Font getFont(String s, String s1, float f, int i, Color color)
    {
        return getFont(s, s1, defaultEmbedding, f, i, color);
    }

    public static Font getFont(String s, String s1, float f, int i)
    {
        return getFont(s, s1, defaultEmbedding, f, i, null);
    }

    public static Font getFont(String s, String s1, float f)
    {
        return getFont(s, s1, defaultEmbedding, f, -1, null);
    }

    public static Font getFont(String s, String s1)
    {
        return getFont(s, s1, defaultEmbedding, -1F, -1, null);
    }

    public static Font getFont(String s, float f, int i, Color color)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, i, color);
    }

    public static Font getFont(String s, float f, Color color)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, -1, color);
    }

    public static Font getFont(String s, float f, int i)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, i, null);
    }

    public static Font getFont(String s, float f)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, -1, null);
    }

    public static Font getFont(String s)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, -1F, -1, null);
    }

    public void registerFamily(String s, String s1, String s2)
    {
        fontImp.registerFamily(s, s1, s2);
    }

    public static void register(String s)
    {
        register(s, null);
    }

    public static void register(String s, String s1)
    {
        fontImp.register(s, s1);
    }

    public static int registerDirectory(String s)
    {
        return fontImp.registerDirectory(s);
    }

    public static int registerDirectory(String s, boolean flag)
    {
        return fontImp.registerDirectory(s, flag);
    }

    public static int registerDirectories()
    {
        return fontImp.registerDirectories();
    }

    public static Set getRegisteredFonts()
    {
        return fontImp.getRegisteredFonts();
    }

    public static Set getRegisteredFamilies()
    {
        return fontImp.getRegisteredFamilies();
    }

    public static boolean contains(String s)
    {
        return fontImp.isRegistered(s);
    }

    public static boolean isRegistered(String s)
    {
        return fontImp.isRegistered(s);
    }

    public static FontFactoryImp getFontImp()
    {
        return fontImp;
    }

    public static void setFontImp(FontFactoryImp fontfactoryimp)
    {
        if(fontfactoryimp == null)
        {
            throw new NullPointerException("FontFactoryImp cannot be null.");
        } else
        {
            fontImp = fontfactoryimp;
            return;
        }
    }

    public static final String COURIER = "Courier";
    public static final String COURIER_BOLD = "Courier-Bold";
    public static final String COURIER_OBLIQUE = "Courier-Oblique";
    public static final String COURIER_BOLDOBLIQUE = "Courier-BoldOblique";
    public static final String HELVETICA = "Helvetica";
    public static final String HELVETICA_BOLD = "Helvetica-Bold";
    public static final String HELVETICA_OBLIQUE = "Helvetica-Oblique";
    public static final String HELVETICA_BOLDOBLIQUE = "Helvetica-BoldOblique";
    public static final String SYMBOL = "Symbol";
    public static final String TIMES = "Times";
    public static final String TIMES_ROMAN = "Times-Roman";
    public static final String TIMES_BOLD = "Times-Bold";
    public static final String TIMES_ITALIC = "Times-Italic";
    public static final String TIMES_BOLDITALIC = "Times-BoldItalic";
    public static final String ZAPFDINGBATS = "ZapfDingbats";
    private static FontFactoryImp fontImp = new FontFactoryImp();
    public static String defaultEncoding = "Cp1252";
    public static boolean defaultEmbedding = false;

}
