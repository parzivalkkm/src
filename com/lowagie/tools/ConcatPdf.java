// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import com.lowagie.text.Document;
import com.lowagie.text.pdf.*;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class ConcatPdf
{

    public ConcatPdf()
    {
    }

    public static void main(String args[])
    {
        if(args.length < 2)
            System.err.println("arguments: file1 [file2 ...] destfile");
        else
            try
            {
                int i = 0;
                ArrayList arraylist = new ArrayList();
                int j = 0;
                String s = args[args.length - 1];
                Document document = null;
                PdfCopy pdfcopy = null;
                for(; j < args.length - 1; j++)
                {
                    PdfReader pdfreader = new PdfReader(args[j]);
                    pdfreader.consolidateNamedDestinations();
                    int k = pdfreader.getNumberOfPages();
                    java.util.List list = SimpleBookmark.getBookmark(pdfreader);
                    if(list != null)
                    {
                        if(i != 0)
                            SimpleBookmark.shiftPageNumbers(list, i, null);
                        arraylist.addAll(list);
                    }
                    i += k;
                    System.out.println("There are " + k + " pages in " + args[j]);
                    if(j == 0)
                    {
                        document = new Document(pdfreader.getPageSizeWithRotation(1));
                        pdfcopy = new PdfCopy(document, new FileOutputStream(s));
                        document.open();
                    }
                    for(int l = 0; l < k;)
                    {
                        l++;
                        com.lowagie.text.pdf.PdfImportedPage pdfimportedpage = pdfcopy.getImportedPage(pdfreader, l);
                        pdfcopy.addPage(pdfimportedpage);
                        System.out.println("Processed page " + l);
                    }

                    pdfcopy.freeReader(pdfreader);
                }

                if(!arraylist.isEmpty())
                    pdfcopy.setOutlines(arraylist);
                document.close();
            }
            catch(Exception exception)
            {
                exception.printStackTrace();
            }
    }
}
