// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class HandoutPdf
{

    public HandoutPdf()
    {
    }

    public static void main(String args[])
    {
        if(args.length != 3)
            System.err.println("arguments: srcfile destfile pages");
        else
            try
            {
                int i = Integer.parseInt(args[2]);
                if(i < 2 || i > 8)
                    throw new DocumentException("You can't have " + i + " pages on one page (minimum 2; maximum 8).");
                float f = 30F;
                float f1 = 280F;
                float f2 = 320F;
                float f3 = 565F;
                float af[] = new float[i];
                float af1[] = new float[i];
                float f4 = (778F - 20F * (float)(i - 1)) / (float)i;
                af[0] = 812F;
                af1[0] = 812F - f4;
                for(int j = 1; j < i; j++)
                {
                    af[j] = af1[j - 1] - 20F;
                    af1[j] = af[j] - f4;
                }

                PdfReader pdfreader = new PdfReader(args[0]);
                int k = pdfreader.getNumberOfPages();
                System.out.println("There are " + k + " pages in the original file.");
                Document document = new Document(PageSize.A4);
                PdfWriter pdfwriter = PdfWriter.getInstance(document, new FileOutputStream(args[1]));
                document.open();
                PdfContentByte pdfcontentbyte = pdfwriter.getDirectContent();
                int i1 = 0;
                int j1 = 0;
                do
                {
                    if(i1 >= k)
                        break;
                    i1++;
                    Rectangle rectangle = pdfreader.getPageSizeWithRotation(i1);
                    float f5 = (f1 - f) / rectangle.getWidth();
                    float f6 = (af[j1] - af1[j1]) / rectangle.getHeight();
                    float f7 = f5 >= f6 ? f6 : f5;
                    float f8 = f5 != f7 ? (f1 - f - rectangle.getWidth() * f7) / 2.0F : 0.0F;
                    float f9 = f6 != f7 ? (af[j1] - af1[j1] - rectangle.getHeight() * f7) / 2.0F : 0.0F;
                    com.lowagie.text.pdf.PdfImportedPage pdfimportedpage = pdfwriter.getImportedPage(pdfreader, i1);
                    int l = pdfreader.getPageRotation(i1);
                    if(l == 90 || l == 270)
                        pdfcontentbyte.addTemplate(pdfimportedpage, 0.0F, -f7, f7, 0.0F, f + f8, af1[j1] + f9 + rectangle.getHeight() * f7);
                    else
                        pdfcontentbyte.addTemplate(pdfimportedpage, f7, 0.0F, 0.0F, f7, f + f8, af1[j1] + f9);
                    pdfcontentbyte.setRGBColorStroke(192, 192, 192);
                    pdfcontentbyte.rectangle(f2 - 5F, af1[j1] - 5F, (f3 - f2) + 10F, (af[j1] - af1[j1]) + 10F);
                    for(float f10 = af[j1] - 19F; f10 > af1[j1]; f10 -= 16F)
                    {
                        pdfcontentbyte.moveTo(f2, f10);
                        pdfcontentbyte.lineTo(f3, f10);
                    }

                    pdfcontentbyte.rectangle(f + f8, af1[j1] + f9, rectangle.getWidth() * f7, rectangle.getHeight() * f7);
                    pdfcontentbyte.stroke();
                    System.out.println("Processed page " + i1);
                    if(++j1 == i)
                    {
                        j1 = 0;
                        document.newPage();
                    }
                } while(true);
                document.close();
            }
            catch(Exception exception)
            {
                System.err.println(exception.getClass().getName() + ": " + exception.getMessage());
            }
    }
}
