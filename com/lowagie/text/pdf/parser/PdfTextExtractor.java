// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.pdf.*;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            SimpleTextExtractingPdfContentStreamProcessor

public class PdfTextExtractor
{

    public PdfTextExtractor(PdfReader pdfreader)
    {
        reader = pdfreader;
    }

    private byte[] getContentBytesForPage(int i)
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = reader.getSafeFile();
        byte abyte0[] = reader.getPageContent(i, randomaccessfileorarray);
        randomaccessfileorarray.close();
        return abyte0;
    }

    public String getTextFromPage(int i)
        throws IOException
    {
        PdfDictionary pdfdictionary = reader.getPageN(i);
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.RESOURCES);
        extractionProcessor.processContent(getContentBytesForPage(i), pdfdictionary1);
        return extractionProcessor.getResultantText();
    }

    private final PdfReader reader;
    private final SimpleTextExtractingPdfContentStreamProcessor extractionProcessor = new SimpleTextExtractingPdfContentStreamProcessor();
}
