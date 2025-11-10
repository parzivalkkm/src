// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfTemplate, FontDetails, DocumentFont, PdfName, 
//            PdfArray, PdfWriter, BaseFont, PageResources, 
//            ByteBuffer, PdfContentByte, PdfIndirectReference

public class PdfAppearance extends PdfTemplate
{

    PdfAppearance()
    {
        separator = 32;
    }

    PdfAppearance(PdfIndirectReference pdfindirectreference)
    {
        thisReference = pdfindirectreference;
    }

    PdfAppearance(PdfWriter pdfwriter)
    {
        super(pdfwriter);
        separator = 32;
    }

    public static PdfAppearance createAppearance(PdfWriter pdfwriter, float f, float f1)
    {
        return createAppearance(pdfwriter, f, f1, null);
    }

    static PdfAppearance createAppearance(PdfWriter pdfwriter, float f, float f1, PdfName pdfname)
    {
        PdfAppearance pdfappearance = new PdfAppearance(pdfwriter);
        pdfappearance.setWidth(f);
        pdfappearance.setHeight(f1);
        pdfwriter.addDirectTemplateSimple(pdfappearance, pdfname);
        return pdfappearance;
    }

    public void setFontAndSize(BaseFont basefont, float f)
    {
        checkWriter();
        state.size = f;
        if(basefont.getFontType() == 4)
            state.fontDetails = new FontDetails(null, ((DocumentFont)basefont).getIndirectReference(), basefont);
        else
            state.fontDetails = writer.addSimple(basefont);
        PdfName pdfname = (PdfName)stdFieldFontNames.get(basefont.getPostscriptFontName());
        if(pdfname == null)
            if(basefont.isSubset() && basefont.getFontType() == 3)
            {
                pdfname = state.fontDetails.getFontName();
            } else
            {
                pdfname = new PdfName(basefont.getPostscriptFontName());
                state.fontDetails.setSubset(false);
            }
        PageResources pageresources = getPageResources();
        pageresources.addFont(pdfname, state.fontDetails.getIndirectReference());
        content.append(pdfname.getBytes()).append(' ').append(f).append(" Tf").append_i(separator);
    }

    public PdfContentByte getDuplicate()
    {
        PdfAppearance pdfappearance = new PdfAppearance();
        pdfappearance.writer = writer;
        pdfappearance.pdf = pdf;
        pdfappearance.thisReference = thisReference;
        pdfappearance.pageResources = pageResources;
        pdfappearance.bBox = new Rectangle(bBox);
        pdfappearance.group = group;
        pdfappearance.layer = layer;
        if(matrix != null)
            pdfappearance.matrix = new PdfArray(matrix);
        pdfappearance.separator = separator;
        return pdfappearance;
    }

    public static final HashMap stdFieldFontNames;

    static 
    {
        stdFieldFontNames = new HashMap();
        stdFieldFontNames.put("Courier-BoldOblique", new PdfName("CoBO"));
        stdFieldFontNames.put("Courier-Bold", new PdfName("CoBo"));
        stdFieldFontNames.put("Courier-Oblique", new PdfName("CoOb"));
        stdFieldFontNames.put("Courier", new PdfName("Cour"));
        stdFieldFontNames.put("Helvetica-BoldOblique", new PdfName("HeBO"));
        stdFieldFontNames.put("Helvetica-Bold", new PdfName("HeBo"));
        stdFieldFontNames.put("Helvetica-Oblique", new PdfName("HeOb"));
        stdFieldFontNames.put("Helvetica", PdfName.HELV);
        stdFieldFontNames.put("Symbol", new PdfName("Symb"));
        stdFieldFontNames.put("Times-BoldItalic", new PdfName("TiBI"));
        stdFieldFontNames.put("Times-Bold", new PdfName("TiBo"));
        stdFieldFontNames.put("Times-Italic", new PdfName("TiIt"));
        stdFieldFontNames.put("Times-Roman", new PdfName("TiRo"));
        stdFieldFontNames.put("ZapfDingbats", PdfName.ZADB);
        stdFieldFontNames.put("HYSMyeongJo-Medium", new PdfName("HySm"));
        stdFieldFontNames.put("HYGoThic-Medium", new PdfName("HyGo"));
        stdFieldFontNames.put("HeiseiKakuGo-W5", new PdfName("KaGo"));
        stdFieldFontNames.put("HeiseiMin-W3", new PdfName("KaMi"));
        stdFieldFontNames.put("MHei-Medium", new PdfName("MHei"));
        stdFieldFontNames.put("MSung-Light", new PdfName("MSun"));
        stdFieldFontNames.put("STSong-Light", new PdfName("STSo"));
        stdFieldFontNames.put("MSungStd-Light", new PdfName("MSun"));
        stdFieldFontNames.put("STSongStd-Light", new PdfName("STSo"));
        stdFieldFontNames.put("HYSMyeongJoStd-Medium", new PdfName("HySm"));
        stdFieldFontNames.put("KozMinPro-Regular", new PdfName("KaMi"));
    }
}
