// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfDictionary, PdfName, PdfObject, 
//            PRStream, PdfReader, PdfImportedPage, PdfReaderInstance

public class PdfLister
{

    public PdfLister(PrintStream printstream)
    {
        out = printstream;
    }

    public void listAnyObject(PdfObject pdfobject)
    {
        switch(pdfobject.type())
        {
        case 5: // '\005'
            listArray((PdfArray)pdfobject);
            break;

        case 6: // '\006'
            listDict((PdfDictionary)pdfobject);
            break;

        case 3: // '\003'
            out.println("(" + pdfobject.toString() + ")");
            break;

        case 4: // '\004'
        default:
            out.println(pdfobject.toString());
            break;
        }
    }

    public void listDict(PdfDictionary pdfdictionary)
    {
        out.println("<<");
        PdfObject pdfobject;
        for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext(); listAnyObject(pdfobject))
        {
            PdfName pdfname = (PdfName)iterator.next();
            pdfobject = pdfdictionary.get(pdfname);
            out.print(pdfname.toString());
            out.print(' ');
        }

        out.println(">>");
    }

    public void listArray(PdfArray pdfarray)
    {
        out.println('[');
        PdfObject pdfobject;
        for(java.util.ListIterator listiterator = pdfarray.listIterator(); listiterator.hasNext(); listAnyObject(pdfobject))
            pdfobject = (PdfObject)listiterator.next();

        out.println(']');
    }

    public void listStream(PRStream prstream, PdfReaderInstance pdfreaderinstance)
    {
        try
        {
            listDict(prstream);
            out.println("startstream");
            byte abyte0[] = PdfReader.getStreamBytes(prstream);
            int i = abyte0.length - 1;
            for(int j = 0; j < i; j++)
                if(abyte0[j] == 13 && abyte0[j + 1] != 10)
                    abyte0[j] = 10;

            out.println(new String(abyte0));
            out.println("endstream");
        }
        catch(IOException ioexception)
        {
            System.err.println("I/O exception: " + ioexception);
        }
    }

    public void listPage(PdfImportedPage pdfimportedpage)
    {
        int i = pdfimportedpage.getPageNumber();
        PdfReaderInstance pdfreaderinstance = pdfimportedpage.getPdfReaderInstance();
        PdfReader pdfreader = pdfreaderinstance.getReader();
        PdfDictionary pdfdictionary = pdfreader.getPageN(i);
        listDict(pdfdictionary);
        PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.CONTENTS));
        if(pdfobject == null)
            return;
        switch(pdfobject.type)
        {
        default:
            break;

        case 7: // '\007'
            listStream((PRStream)pdfobject, pdfreaderinstance);
            break;

        case 5: // '\005'
            for(java.util.ListIterator listiterator = ((PdfArray)pdfobject).listIterator(); listiterator.hasNext(); out.println("-----------"))
            {
                PdfObject pdfobject1 = PdfReader.getPdfObject((PdfObject)listiterator.next());
                listStream((PRStream)pdfobject1, pdfreaderinstance);
            }

            break;
        }
    }

    PrintStream out;
}
