// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.fonts.cmaps.CMap;
import com.lowagie.text.pdf.fonts.cmaps.CMapParser;
import java.io.*;

// Referenced classes of package com.lowagie.text.pdf:
//            DocumentFont, PdfDictionary, PRStream, PdfReader, 
//            PdfName, PRIndirectReference

public class CMapAwareDocumentFont extends DocumentFont
{

    public CMapAwareDocumentFont(PRIndirectReference prindirectreference)
    {
        super(prindirectreference);
        fontDic = (PdfDictionary)PdfReader.getPdfObjectRelease(prindirectreference);
        processToUni();
        spaceWidth = super.getWidth(32);
        if(spaceWidth == 0)
            spaceWidth = computeAverageWidth();
    }

    private int computeAverageWidth()
    {
        int i = 0;
        int j = 0;
        for(int k = 0; k < super.widths.length; k++)
            if(super.widths[k] != 0)
            {
                j += super.widths[k];
                i++;
            }

        return j / i;
    }

    public int getWidth(int i)
    {
        if(i == 32)
            return spaceWidth;
        else
            return super.getWidth(i);
    }

    private void processToUni()
    {
        PdfObject pdfobject = fontDic.get(PdfName.TOUNICODE);
        if(pdfobject == null)
            return;
        try
        {
            byte abyte0[] = PdfReader.getStreamBytes((PRStream)PdfReader.getPdfObjectRelease(pdfobject));
            CMapParser cmapparser = new CMapParser();
            cmap = cmapparser.parse(new ByteArrayInputStream(abyte0));
        }
        catch(IOException ioexception)
        {
            throw new Error("Unable to obtain cmap - " + ioexception.getMessage(), ioexception);
        }
    }

    public String encode(byte abyte0[], int i, int j)
    {
        if(cmap != null)
        {
            if(j > abyte0.length)
                System.out.println("Length problem...");
            return cmap.lookup(abyte0, i, j);
        }
        if(j == 1)
            return new String(abyte0, i, 1);
        else
            throw new Error("Multi-byte glyphs not implemented yet");
    }

    private PdfDictionary fontDic;
    private CMap cmap;
    private int spaceWidth;
}
