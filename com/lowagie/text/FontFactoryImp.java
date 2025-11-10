// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.html.Markup;
import com.lowagie.text.pdf.BaseFont;
import java.awt.Color;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text:
//            Font, DocumentException, ExceptionConverter, Utilities

public class FontFactoryImp
{

    public FontFactoryImp()
    {
        trueTypeFonts = new Properties();
        fontFamilies = new Hashtable();
        defaultEncoding = "Cp1252";
        defaultEmbedding = false;
        trueTypeFonts.setProperty("Courier".toLowerCase(), "Courier");
        trueTypeFonts.setProperty("Courier-Bold".toLowerCase(), "Courier-Bold");
        trueTypeFonts.setProperty("Courier-Oblique".toLowerCase(), "Courier-Oblique");
        trueTypeFonts.setProperty("Courier-BoldOblique".toLowerCase(), "Courier-BoldOblique");
        trueTypeFonts.setProperty("Helvetica".toLowerCase(), "Helvetica");
        trueTypeFonts.setProperty("Helvetica-Bold".toLowerCase(), "Helvetica-Bold");
        trueTypeFonts.setProperty("Helvetica-Oblique".toLowerCase(), "Helvetica-Oblique");
        trueTypeFonts.setProperty("Helvetica-BoldOblique".toLowerCase(), "Helvetica-BoldOblique");
        trueTypeFonts.setProperty("Symbol".toLowerCase(), "Symbol");
        trueTypeFonts.setProperty("Times-Roman".toLowerCase(), "Times-Roman");
        trueTypeFonts.setProperty("Times-Bold".toLowerCase(), "Times-Bold");
        trueTypeFonts.setProperty("Times-Italic".toLowerCase(), "Times-Italic");
        trueTypeFonts.setProperty("Times-BoldItalic".toLowerCase(), "Times-BoldItalic");
        trueTypeFonts.setProperty("ZapfDingbats".toLowerCase(), "ZapfDingbats");
        ArrayList arraylist = new ArrayList();
        arraylist.add("Courier");
        arraylist.add("Courier-Bold");
        arraylist.add("Courier-Oblique");
        arraylist.add("Courier-BoldOblique");
        fontFamilies.put("Courier".toLowerCase(), arraylist);
        arraylist = new ArrayList();
        arraylist.add("Helvetica");
        arraylist.add("Helvetica-Bold");
        arraylist.add("Helvetica-Oblique");
        arraylist.add("Helvetica-BoldOblique");
        fontFamilies.put("Helvetica".toLowerCase(), arraylist);
        arraylist = new ArrayList();
        arraylist.add("Symbol");
        fontFamilies.put("Symbol".toLowerCase(), arraylist);
        arraylist = new ArrayList();
        arraylist.add("Times-Roman");
        arraylist.add("Times-Bold");
        arraylist.add("Times-Italic");
        arraylist.add("Times-BoldItalic");
        fontFamilies.put("Times".toLowerCase(), arraylist);
        fontFamilies.put("Times-Roman".toLowerCase(), arraylist);
        arraylist = new ArrayList();
        arraylist.add("ZapfDingbats");
        fontFamilies.put("ZapfDingbats".toLowerCase(), arraylist);
    }

    public Font getFont(String s, String s1, boolean flag, float f, int i, Color color)
    {
        return getFont(s, s1, flag, f, i, color, true);
    }

    public Font getFont(String s, String s1, boolean flag, float f, int i, Color color, boolean flag1)
    {
        BaseFont basefont;
        if(s == null)
            return new Font(-1, f, i, color);
        String s2 = s.toLowerCase();
        ArrayList arraylist = (ArrayList)fontFamilies.get(s2);
        if(arraylist != null)
        {
            int j = i != -1 ? i : 0;
            int k = 0;
            boolean flag2 = false;
            Iterator iterator = arraylist.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String s3 = (String)iterator.next();
                String s4 = s3.toLowerCase();
                k = 0;
                if(s4.toLowerCase().indexOf("bold") != -1)
                    k |= 1;
                if(s4.toLowerCase().indexOf("italic") != -1 || s4.toLowerCase().indexOf("oblique") != -1)
                    k |= 2;
                if((j & 3) != k)
                    continue;
                s = s3;
                flag2 = true;
                break;
            } while(true);
            if(i != -1 && flag2)
                i &= ~k;
        }
        basefont = null;
        try
        {
            basefont = BaseFont.createFont(s, s1, flag, flag1, null, null, true);
        }
        catch(DocumentException documentexception) { }
        if(basefont != null)
            break MISSING_BLOCK_LABEL_313;
        s = trueTypeFonts.getProperty(s.toLowerCase());
        if(s == null)
            return new Font(-1, f, i, color);
        try
        {
            basefont = BaseFont.createFont(s, s1, flag, flag1, null, null);
        }
        catch(DocumentException documentexception1)
        {
            throw new ExceptionConverter(documentexception1);
        }
        catch(IOException ioexception)
        {
            return new Font(-1, f, i, color);
        }
        catch(NullPointerException nullpointerexception)
        {
            return new Font(-1, f, i, color);
        }
        return new Font(basefont, f, i, color);
    }

    public Font getFont(Properties properties)
    {
        String s = null;
        String s1 = defaultEncoding;
        boolean flag = defaultEmbedding;
        float f = -1F;
        int i = 0;
        Color color = null;
        String s2 = properties.getProperty("style");
        if(s2 != null && s2.length() > 0)
        {
            Properties properties1 = Markup.parseAttributes(s2);
            if(properties1.isEmpty())
            {
                properties.put("style", s2);
            } else
            {
                s = properties1.getProperty("font-family");
                if(s != null)
                    while(s.indexOf(',') != -1) 
                    {
                        String s4 = s.substring(0, s.indexOf(','));
                        if(isRegistered(s4))
                            s = s4;
                        else
                            s = s.substring(s.indexOf(',') + 1);
                    }
                if((s2 = properties1.getProperty("font-size")) != null)
                    f = Markup.parseLength(s2);
                if((s2 = properties1.getProperty("font-weight")) != null)
                    i |= Font.getStyleValue(s2);
                if((s2 = properties1.getProperty("font-style")) != null)
                    i |= Font.getStyleValue(s2);
                if((s2 = properties1.getProperty("color")) != null)
                    color = Markup.decodeColor(s2);
                properties.putAll(properties1);
                Object obj;
                for(Enumeration enumeration = properties1.keys(); enumeration.hasMoreElements(); properties.put(obj, properties1.get(obj)))
                    obj = enumeration.nextElement();

            }
        }
        if((s2 = properties.getProperty("encoding")) != null)
            s1 = s2;
        if("true".equals(properties.getProperty("embedded")))
            flag = true;
        if((s2 = properties.getProperty("font")) != null)
            s = s2;
        if((s2 = properties.getProperty("size")) != null)
            f = Markup.parseLength(s2);
        if((s2 = properties.getProperty("style")) != null)
            i |= Font.getStyleValue(s2);
        if((s2 = properties.getProperty("fontstyle")) != null)
            i |= Font.getStyleValue(s2);
        String s3 = properties.getProperty("red");
        String s5 = properties.getProperty("green");
        String s6 = properties.getProperty("blue");
        if(s3 != null || s5 != null || s6 != null)
        {
            int j = 0;
            int k = 0;
            int l = 0;
            if(s3 != null)
                j = Integer.parseInt(s3);
            if(s5 != null)
                k = Integer.parseInt(s5);
            if(s6 != null)
                l = Integer.parseInt(s6);
            color = new Color(j, k, l);
        } else
        if((s2 = properties.getProperty("color")) != null)
            color = Markup.decodeColor(s2);
        if(s == null)
            return getFont(null, s1, flag, f, i, color);
        else
            return getFont(s, s1, flag, f, i, color);
    }

    public Font getFont(String s, String s1, boolean flag, float f, int i)
    {
        return getFont(s, s1, flag, f, i, null);
    }

    public Font getFont(String s, String s1, boolean flag, float f)
    {
        return getFont(s, s1, flag, f, -1, null);
    }

    public Font getFont(String s, String s1, boolean flag)
    {
        return getFont(s, s1, flag, -1F, -1, null);
    }

    public Font getFont(String s, String s1, float f, int i, Color color)
    {
        return getFont(s, s1, defaultEmbedding, f, i, color);
    }

    public Font getFont(String s, String s1, float f, int i)
    {
        return getFont(s, s1, defaultEmbedding, f, i, null);
    }

    public Font getFont(String s, String s1, float f)
    {
        return getFont(s, s1, defaultEmbedding, f, -1, null);
    }

    public Font getFont(String s, float f, Color color)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, -1, color);
    }

    public Font getFont(String s, String s1)
    {
        return getFont(s, s1, defaultEmbedding, -1F, -1, null);
    }

    public Font getFont(String s, float f, int i, Color color)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, i, color);
    }

    public Font getFont(String s, float f, int i)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, i, null);
    }

    public Font getFont(String s, float f)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, f, -1, null);
    }

    public Font getFont(String s)
    {
        return getFont(s, defaultEncoding, defaultEmbedding, -1F, -1, null);
    }

    public void registerFamily(String s, String s1, String s2)
    {
        if(s2 != null)
            trueTypeFonts.setProperty(s1, s2);
        ArrayList arraylist = (ArrayList)fontFamilies.get(s);
        if(arraylist == null)
        {
            arraylist = new ArrayList();
            arraylist.add(s1);
            fontFamilies.put(s, arraylist);
        } else
        {
            int i = s1.length();
            boolean flag = false;
            int j = 0;
            do
            {
                if(j >= arraylist.size())
                    break;
                if(((String)arraylist.get(j)).length() >= i)
                {
                    arraylist.add(j, s1);
                    flag = true;
                    break;
                }
                j++;
            } while(true);
            if(!flag)
                arraylist.add(s1);
        }
    }

    public void register(String s)
    {
        register(s, null);
    }

    public void register(String s, String s1)
    {
        try
        {
            if(s.toLowerCase().endsWith(".ttf") || s.toLowerCase().endsWith(".otf") || s.toLowerCase().indexOf(".ttc,") > 0)
            {
                Object aobj[] = BaseFont.getAllFontNames(s, "Cp1252", null);
                trueTypeFonts.setProperty(((String)aobj[0]).toLowerCase(), s);
                if(s1 != null)
                    trueTypeFonts.setProperty(s1.toLowerCase(), s);
                String as1[][] = (String[][])aobj[2];
                for(int j = 0; j < as1.length; j++)
                    trueTypeFonts.setProperty(as1[j][3].toLowerCase(), s);

                Object obj = null;
                String s5 = null;
                as1 = (String[][])aobj[1];
label0:
                for(int k = 0; k < TTFamilyOrder.length; k += 3)
                {
                    int l = 0;
                    do
                    {
                        if(l >= as1.length)
                            continue label0;
                        if(TTFamilyOrder[k].equals(as1[l][0]) && TTFamilyOrder[k + 1].equals(as1[l][1]) && TTFamilyOrder[k + 2].equals(as1[l][2]))
                        {
                            s5 = as1[l][3].toLowerCase();
                            k = TTFamilyOrder.length;
                            continue label0;
                        }
                        l++;
                    } while(true);
                }

                if(s5 != null)
                {
                    String s7 = "";
                    String as2[][] = (String[][])aobj[2];
                    for(int i1 = 0; i1 < as2.length; i1++)
                    {
                        for(int j1 = 0; j1 < TTFamilyOrder.length; j1 += 3)
                        {
                            if(!TTFamilyOrder[j1].equals(as2[i1][0]) || !TTFamilyOrder[j1 + 1].equals(as2[i1][1]) || !TTFamilyOrder[j1 + 2].equals(as2[i1][2]))
                                continue;
                            String s3 = as2[i1][3];
                            if(s3.equals(s7))
                                continue;
                            s7 = s3;
                            registerFamily(s5, s3, null);
                            break;
                        }

                    }

                }
            } else
            if(s.toLowerCase().endsWith(".ttc"))
            {
                if(s1 != null)
                    System.err.println("class FontFactory: You can't define an alias for a true type collection.");
                String as[] = BaseFont.enumerateTTCNames(s);
                for(int i = 0; i < as.length; i++)
                    register(s + "," + i);

            } else
            if(s.toLowerCase().endsWith(".afm") || s.toLowerCase().endsWith(".pfm"))
            {
                BaseFont basefont = BaseFont.createFont(s, "Cp1252", false);
                String s2 = basefont.getFullFontName()[0][3].toLowerCase();
                String s4 = basefont.getFamilyFontName()[0][3].toLowerCase();
                String s6 = basefont.getPostscriptFontName().toLowerCase();
                registerFamily(s4, s2, null);
                trueTypeFonts.setProperty(s6, s);
                trueTypeFonts.setProperty(s2, s);
            }
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public int registerDirectory(String s)
    {
        return registerDirectory(s, false);
    }

    public int registerDirectory(String s, boolean flag)
    {
        int i = 0;
        File file;
        file = new File(s);
        if(!file.exists() || !file.isDirectory())
            return 0;
        String as[];
        as = file.list();
        if(as == null)
            return 0;
        try
        {
            for(int j = 0; j < as.length; j++)
                try
                {
                    File file1 = new File(s, as[j]);
                    if(file1.isDirectory())
                    {
                        if(flag)
                            i += registerDirectory(file1.getAbsolutePath(), true);
                    } else
                    {
                        String s1 = file1.getPath();
                        String s2 = s1.length() >= 4 ? s1.substring(s1.length() - 4).toLowerCase() : null;
                        if(".afm".equals(s2) || ".pfm".equals(s2))
                        {
                            File file2 = new File(s1.substring(0, s1.length() - 4) + ".pfb");
                            if(file2.exists())
                            {
                                register(s1, null);
                                i++;
                            }
                        } else
                        if(".ttf".equals(s2) || ".otf".equals(s2) || ".ttc".equals(s2))
                        {
                            register(s1, null);
                            i++;
                        }
                    }
                }
                catch(Exception exception1) { }

        }
        catch(Exception exception) { }
        return i;
    }

    public int registerDirectories()
    {
        int i = 0;
        i += registerDirectory("c:/windows/fonts");
        i += registerDirectory("c:/winnt/fonts");
        i += registerDirectory("d:/windows/fonts");
        i += registerDirectory("d:/winnt/fonts");
        i += registerDirectory("/usr/share/X11/fonts", true);
        i += registerDirectory("/usr/X/lib/X11/fonts", true);
        i += registerDirectory("/usr/openwin/lib/X11/fonts", true);
        i += registerDirectory("/usr/share/fonts", true);
        i += registerDirectory("/usr/X11R6/lib/X11/fonts", true);
        i += registerDirectory("/Library/Fonts");
        i += registerDirectory("/System/Library/Fonts");
        return i;
    }

    public Set getRegisteredFonts()
    {
        return Utilities.getKeySet(trueTypeFonts);
    }

    public Set getRegisteredFamilies()
    {
        return Utilities.getKeySet(fontFamilies);
    }

    public boolean isRegistered(String s)
    {
        return trueTypeFonts.containsKey(s.toLowerCase());
    }

    private Properties trueTypeFonts;
    private static String TTFamilyOrder[] = {
        "3", "1", "1033", "3", "0", "1033", "1", "0", "0", "0", 
        "3", "0"
    };
    private Hashtable fontFamilies;
    public String defaultEncoding;
    public boolean defaultEmbedding;

}
