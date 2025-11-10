// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.print.PrinterGraphics;
import java.awt.print.PrinterJob;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfGraphics2D, PdfContentByte, FontMapper

public class PdfPrinterGraphics2D extends PdfGraphics2D
    implements PrinterGraphics
{

    public PdfPrinterGraphics2D(PdfContentByte pdfcontentbyte, float f, float f1, FontMapper fontmapper, boolean flag, boolean flag1, float f2, 
            PrinterJob printerjob)
    {
        super(pdfcontentbyte, f, f1, fontmapper, flag, flag1, f2);
        printerJob = printerjob;
    }

    public PrinterJob getPrinterJob()
    {
        return printerJob;
    }

    private PrinterJob printerJob;
}
