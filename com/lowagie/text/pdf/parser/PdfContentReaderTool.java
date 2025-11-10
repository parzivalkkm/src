// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.pdf.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            PdfTextExtractor

public class PdfContentReaderTool
{

    public PdfContentReaderTool()
    {
    }

    public static String getDictionaryDetail(PdfDictionary pdfdictionary)
    {
        return getDictionaryDetail(pdfdictionary, 0);
    }

    public static String getDictionaryDetail(PdfDictionary pdfdictionary, int i)
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append('(');
        ArrayList arraylist = new ArrayList();
        for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext(); stringbuffer.append(", "))
        {
            PdfName pdfname1 = (PdfName)iterator.next();
            PdfObject pdfobject = pdfdictionary.getDirectObject(pdfname1);
            if(pdfobject.isDictionary())
                arraylist.add(pdfname1);
            stringbuffer.append(pdfname1);
            stringbuffer.append('=');
            stringbuffer.append(pdfobject);
        }

        stringbuffer.setLength(stringbuffer.length() - 2);
        stringbuffer.append(')');
        PdfName pdfname;
        for(Iterator iterator1 = arraylist.iterator(); iterator1.hasNext(); stringbuffer.append(getDictionaryDetail(pdfdictionary.getAsDict(pdfname), i + 1)))
        {
            pdfname = (PdfName)iterator1.next();
            stringbuffer.append('\n');
            for(int j = 0; j < i + 1; j++)
                stringbuffer.append('\t');

            stringbuffer.append("Subdictionary ");
            stringbuffer.append(pdfname);
            stringbuffer.append(" = ");
        }

        return stringbuffer.toString();
    }

    public static void listContentStreamForPage(PdfReader pdfreader, int i, PrintWriter printwriter)
        throws IOException
    {
        printwriter.println("==============Page " + i + "====================");
        printwriter.println("- - - - - Dictionary - - - - - -");
        PdfDictionary pdfdictionary = pdfreader.getPageN(i);
        printwriter.println(getDictionaryDetail(pdfdictionary));
        printwriter.println("- - - - - Content Stream - - - - - -");
        RandomAccessFileOrArray randomaccessfileorarray = pdfreader.getSafeFile();
        byte abyte0[] = pdfreader.getPageContent(i, randomaccessfileorarray);
        randomaccessfileorarray.close();
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        int j;
        while((j = bytearrayinputstream.read()) != -1) 
            printwriter.print((char)j);
        printwriter.println("- - - - - Text Extraction - - - - - -");
        PdfTextExtractor pdftextextractor = new PdfTextExtractor(pdfreader);
        String s = pdftextextractor.getTextFromPage(i);
        if(s.length() != 0)
            printwriter.println(s);
        else
            printwriter.println("No text found on page " + i);
        printwriter.println();
    }

    public static void listContentStream(File file, PrintWriter printwriter)
        throws IOException
    {
        PdfReader pdfreader = new PdfReader(file.getCanonicalPath());
        int i = pdfreader.getNumberOfPages();
        for(int j = 1; j <= i; j++)
            listContentStreamForPage(pdfreader, j, printwriter);

    }

    public static void listContentStream(File file, int i, PrintWriter printwriter)
        throws IOException
    {
        PdfReader pdfreader = new PdfReader(file.getCanonicalPath());
        listContentStreamForPage(pdfreader, i, printwriter);
    }

    public static void main(String args[])
    {
        if(args.length < 1 || args.length > 3)
        {
            System.out.println("Usage:  PdfContentReaderTool <pdf file> [<output file>|stdout] [<page num>]");
            return;
        }
        try
        {
            PrintWriter printwriter = new PrintWriter(System.out);
            if(args.length >= 2 && args[1].compareToIgnoreCase("stdout") != 0)
            {
                System.out.println("Writing PDF content to " + args[1]);
                printwriter = new PrintWriter(new FileOutputStream(new File(args[1])));
            }
            int i = -1;
            if(args.length >= 3)
                i = Integer.parseInt(args[2]);
            if(i == -1)
                listContentStream(new File(args[0]), printwriter);
            else
                listContentStream(new File(args[0]), i, printwriter);
            printwriter.flush();
            if(args.length >= 2)
            {
                printwriter.close();
                System.out.println("Finished writing content to " + args[1]);
            }
        }
        catch(Exception exception)
        {
            exception.printStackTrace(System.err);
        }
        return;
    }
}
