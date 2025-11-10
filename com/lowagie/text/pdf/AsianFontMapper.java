// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Font;

// Referenced classes of package com.lowagie.text.pdf:
//            DefaultFontMapper, BaseFont

public class AsianFontMapper extends DefaultFontMapper
{

    public AsianFontMapper(String s, String s1)
    {
        defaultFont = s;
        encoding = s1;
    }

    public BaseFont awtToPdf(Font font)
    {
        DefaultFontMapper.BaseFontParameters basefontparameters = getBaseFontParameters(font.getFontName());
        if(basefontparameters != null)
            return BaseFont.createFont(basefontparameters.fontName, basefontparameters.encoding, basefontparameters.embedded, basefontparameters.cached, basefontparameters.ttfAfm, basefontparameters.pfb);
        try
        {
            return BaseFont.createFont(defaultFont, encoding, true);
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
        return null;
    }

    public static final String ChineseSimplifiedFont = "STSong-Light";
    public static final String ChineseSimplifiedEncoding_H = "UniGB-UCS2-H";
    public static final String ChineseSimplifiedEncoding_V = "UniGB-UCS2-V";
    public static final String ChineseTraditionalFont_MHei = "MHei-Medium";
    public static final String ChineseTraditionalFont_MSung = "MSung-Light";
    public static final String ChineseTraditionalEncoding_H = "UniCNS-UCS2-H";
    public static final String ChineseTraditionalEncoding_V = "UniCNS-UCS2-V";
    public static final String JapaneseFont_Go = "HeiseiKakuGo-W5";
    public static final String JapaneseFont_Min = "HeiseiMin-W3";
    public static final String JapaneseEncoding_H = "UniJIS-UCS2-H";
    public static final String JapaneseEncoding_V = "UniJIS-UCS2-V";
    public static final String JapaneseEncoding_HW_H = "UniJIS-UCS2-HW-H";
    public static final String JapaneseEncoding_HW_V = "UniJIS-UCS2-HW-V";
    public static final String KoreanFont_GoThic = "HYGoThic-Medium";
    public static final String KoreanFont_SMyeongJo = "HYSMyeongJo-Medium";
    public static final String KoreanEncoding_H = "UniKS-UCS2-H";
    public static final String KoreanEncoding_V = "UniKS-UCS2-V";
    private final String defaultFont;
    private final String encoding;
}
