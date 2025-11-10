// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.awt.Font;
import java.io.File;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            FontMapper, BaseFont

public class DefaultFontMapper
    implements FontMapper
{
    public static class BaseFontParameters
    {

        public String fontName;
        public String encoding;
        public boolean embedded;
        public boolean cached;
        public byte ttfAfm[];
        public byte pfb[];

        public BaseFontParameters(String s)
        {
            fontName = s;
            encoding = "Cp1252";
            embedded = true;
            cached = true;
        }
    }


    public DefaultFontMapper()
    {
        aliases = new HashMap();
        mapper = new HashMap();
    }

    public BaseFont awtToPdf(Font font)
    {
        String s;
        String s1;
        try
        {
            BaseFontParameters basefontparameters = getBaseFontParameters(font.getFontName());
            if(basefontparameters != null)
                return BaseFont.createFont(basefontparameters.fontName, basefontparameters.encoding, basefontparameters.embedded, basefontparameters.cached, basefontparameters.ttfAfm, basefontparameters.pfb);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        s = null;
        s1 = font.getName();
        if(s1.equalsIgnoreCase("DialogInput") || s1.equalsIgnoreCase("Monospaced") || s1.equalsIgnoreCase("Courier"))
        {
            if(font.isItalic())
            {
                if(font.isBold())
                    s = "Courier-BoldOblique";
                else
                    s = "Courier-Oblique";
            } else
            if(font.isBold())
                s = "Courier-Bold";
            else
                s = "Courier";
        } else
        if(s1.equalsIgnoreCase("Serif") || s1.equalsIgnoreCase("TimesRoman"))
        {
            if(font.isItalic())
            {
                if(font.isBold())
                    s = "Times-BoldItalic";
                else
                    s = "Times-Italic";
            } else
            if(font.isBold())
                s = "Times-Bold";
            else
                s = "Times-Roman";
        } else
        if(font.isItalic())
        {
            if(font.isBold())
                s = "Helvetica-BoldOblique";
            else
                s = "Helvetica-Oblique";
        } else
        if(font.isBold())
            s = "Helvetica-Bold";
        else
            s = "Helvetica";
        return BaseFont.createFont(s, "Cp1252", false);
    }

    public Font pdfToAwt(BaseFont basefont, int i)
    {
        String as[][] = basefont.getFullFontName();
        if(as.length == 1)
            return new Font(as[0][3], 0, i);
        String s = null;
        String s1 = null;
        for(int j = 0; j < as.length; j++)
        {
            String as1[] = as[j];
            if(as1[0].equals("1") && as1[1].equals("0"))
            {
                s = as1[3];
                continue;
            }
            if(!as1[2].equals("1033"))
                continue;
            s1 = as1[3];
            break;
        }

        String s2 = s1;
        if(s2 == null)
            s2 = s;
        if(s2 == null)
            s2 = as[0][3];
        return new Font(s2, 0, i);
    }

    public void putName(String s, BaseFontParameters basefontparameters)
    {
        mapper.put(s, basefontparameters);
    }

    public void putAlias(String s, String s1)
    {
        aliases.put(s, s1);
    }

    public BaseFontParameters getBaseFontParameters(String s)
    {
        String s1 = (String)aliases.get(s);
        if(s1 == null)
            return (BaseFontParameters)mapper.get(s);
        BaseFontParameters basefontparameters = (BaseFontParameters)mapper.get(s1);
        if(basefontparameters == null)
            return (BaseFontParameters)mapper.get(s);
        else
            return basefontparameters;
    }

    public void insertNames(Object aobj[], String s)
    {
        String as[][] = (String[][])aobj[2];
        String s1 = null;
        int i = 0;
        do
        {
            if(i >= as.length)
                break;
            String as1[] = as[i];
            if(as1[2].equals("1033"))
            {
                s1 = as1[3];
                break;
            }
            i++;
        } while(true);
        if(s1 == null)
            s1 = as[0][3];
        BaseFontParameters basefontparameters = new BaseFontParameters(s);
        mapper.put(s1, basefontparameters);
        for(int j = 0; j < as.length; j++)
            aliases.put(as[j][3], s1);

        aliases.put(aobj[0], s1);
    }

    public int insertDirectory(String s)
    {
        File file = new File(s);
        if(!file.exists() || !file.isDirectory())
            return 0;
        File afile[] = file.listFiles();
        if(afile == null)
            return 0;
        int i = 0;
        for(int j = 0; j < afile.length; j++)
        {
            File file1 = afile[j];
            String s1 = file1.getPath().toLowerCase();
            try
            {
                if(s1.endsWith(".ttf") || s1.endsWith(".otf") || s1.endsWith(".afm"))
                {
                    Object aobj[] = BaseFont.getAllFontNames(file1.getPath(), "Cp1252", null);
                    insertNames(aobj, file1.getPath());
                    i++;
                    continue;
                }
                if(!s1.endsWith(".ttc"))
                    continue;
                String as[] = BaseFont.enumerateTTCNames(file1.getPath());
                for(int k = 0; k < as.length; k++)
                {
                    String s2 = file1.getPath() + "," + k;
                    Object aobj1[] = BaseFont.getAllFontNames(s2, "Cp1252", null);
                    insertNames(aobj1, s2);
                }

                i++;
            }
            catch(Exception exception) { }
        }

        return i;
    }

    public HashMap getMapper()
    {
        return mapper;
    }

    public HashMap getAliases()
    {
        return aliases;
    }

    private HashMap aliases;
    private HashMap mapper;
}
