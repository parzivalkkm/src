// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.awt.Color;
import java.awt.Image;

// Referenced classes of package com.lowagie.text.pdf:
//            Barcode, BaseFont, PdfContentByte

public class BarcodeEANSUPP extends Barcode
{

    public BarcodeEANSUPP(Barcode barcode, Barcode barcode1)
    {
        n = 8F;
        ean = barcode;
        supp = barcode1;
    }

    public Rectangle getBarcodeSize()
    {
        Rectangle rectangle = ean.getBarcodeSize();
        rectangle.setRight(rectangle.getWidth() + supp.getBarcodeSize().getWidth() + n);
        return rectangle;
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        if(supp.getFont() != null)
            supp.setBarHeight((ean.getBarHeight() + supp.getBaseline()) - supp.getFont().getFontDescriptor(2, supp.getSize()));
        else
            supp.setBarHeight(ean.getBarHeight());
        Rectangle rectangle = ean.getBarcodeSize();
        pdfcontentbyte.saveState();
        ean.placeBarcode(pdfcontentbyte, color, color1);
        pdfcontentbyte.restoreState();
        pdfcontentbyte.saveState();
        pdfcontentbyte.concatCTM(1.0F, 0.0F, 0.0F, 1.0F, rectangle.getWidth() + n, rectangle.getHeight() - ean.getBarHeight());
        supp.placeBarcode(pdfcontentbyte, color, color1);
        pdfcontentbyte.restoreState();
        return getBarcodeSize();
    }

    public Image createAwtImage(Color color, Color color1)
    {
        throw new UnsupportedOperationException("The two barcodes must be composed externally.");
    }

    protected Barcode ean;
    protected Barcode supp;
}
