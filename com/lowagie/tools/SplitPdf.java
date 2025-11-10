// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class SplitPdf
{

    public SplitPdf()
    {
    }

    public static void main(String args[])
    {
        if(args.length != 4)
            System.err.println("arguments: srcfile destfile1 destfile2 pagenumber");
        else
            try
            {
                int i = Integer.parseInt(args[3]);
                PdfReader pdfreader = new PdfReader(args[0]);
                int j = pdfreader.getNumberOfPages();
                System.out.println("There are " + j + " pages in the original file.");
                if(i < 2 || i > j)
                    throw new DocumentException("You can't split this document at page " + i + "; there is no such page.");
                Document document = new Document(pdfreader.getPageSizeWithRotation(1));
                Document document1 = new Document(pdfreader.getPageSizeWithRotation(i));
                PdfWriter pdfwriter = PdfWriter.getInstance(document, new FileOutputStream(args[1]));
                PdfWriter pdfwriter1 = PdfWriter.getInstance(document1, new FileOutputStream(args[2]));
                document.open();
                PdfContentByte pdfcontentbyte = pdfwriter.getDirectContent();
                document1.open();
                PdfContentByte pdfcontentbyte1 = pdfwriter1.getDirectContent();
                int i1;
                for(i1 = 0; i1 < i - 1;)
                {
                    i1++;
                    document.setPageSize(pdfreader.getPageSizeWithRotation(i1));
                    document.newPage();
                    com.lowagie.text.pdf.PdfImportedPage pdfimportedpage = pdfwriter.getImportedPage(pdfreader, i1);
                    int k = pdfreader.getPageRotation(i1);
                    if(k == 90 || k == 270)
                        pdfcontentbyte.addTemplate(pdfimportedpage, 0.0F, -1F, 1.0F, 0.0F, 0.0F, pdfreader.getPageSizeWithRotation(i1).getHeight());
                    else
                        pdfcontentbyte.addTemplate(pdfimportedpage, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
                }

                while(i1 < j) 
                {
                    i1++;
                    document1.setPageSize(pdfreader.getPageSizeWithRotation(i1));
                    document1.newPage();
                    com.lowagie.text.pdf.PdfImportedPage pdfimportedpage1 = pdfwriter1.getImportedPage(pdfreader, i1);
                    int l = pdfreader.getPageRotation(i1);
                    if(l == 90 || l == 270)
                        pdfcontentbyte1.addTemplate(pdfimportedpage1, 0.0F, -1F, 1.0F, 0.0F, 0.0F, pdfreader.getPageSizeWithRotation(i1).getHeight());
                    else
                        pdfcontentbyte1.addTemplate(pdfimportedpage1, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
                    System.out.println("Processed page " + i1);
                }
                document.close();
                document1.close();
            }
            catch(Exception exception)
            {
                exception.printStackTrace();
            }
    }
}
