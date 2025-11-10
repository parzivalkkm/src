// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfIndirectReference, PdfDictionary, PdfNumber, PdfArray, 
//            PdfWriter, PdfName

public class PdfPages
{

    PdfPages(PdfWriter pdfwriter)
    {
        pages = new ArrayList();
        parents = new ArrayList();
        leafSize = 10;
        writer = pdfwriter;
    }

    void addPage(PdfDictionary pdfdictionary)
    {
        try
        {
            if(pages.size() % leafSize == 0)
                parents.add(writer.getPdfIndirectReference());
            PdfIndirectReference pdfindirectreference = (PdfIndirectReference)parents.get(parents.size() - 1);
            pdfdictionary.put(PdfName.PARENT, pdfindirectreference);
            PdfIndirectReference pdfindirectreference1 = writer.getCurrentPage();
            writer.addToBody(pdfdictionary, pdfindirectreference1);
            pages.add(pdfindirectreference1);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    PdfIndirectReference addPageRef(PdfIndirectReference pdfindirectreference)
    {
        try
        {
            if(pages.size() % leafSize == 0)
                parents.add(writer.getPdfIndirectReference());
            pages.add(pdfindirectreference);
            return (PdfIndirectReference)parents.get(parents.size() - 1);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    PdfIndirectReference writePageTree()
        throws IOException
    {
        if(pages.isEmpty())
            throw new IOException("The document has no pages.");
        int i = 1;
        ArrayList arraylist = parents;
        ArrayList arraylist1 = pages;
        ArrayList arraylist2 = new ArrayList();
        do
        {
            i *= leafSize;
            int j = leafSize;
            int k = arraylist1.size() % leafSize;
            if(k == 0)
                k = leafSize;
            for(int l = 0; l < arraylist.size(); l++)
            {
                int j1 = i;
                int i1;
                if(l == arraylist.size() - 1)
                {
                    i1 = k;
                    j1 = pages.size() % i;
                    if(j1 == 0)
                        j1 = i;
                } else
                {
                    i1 = j;
                }
                PdfDictionary pdfdictionary = new PdfDictionary(PdfName.PAGES);
                pdfdictionary.put(PdfName.COUNT, new PdfNumber(j1));
                PdfArray pdfarray = new PdfArray();
                ArrayList arraylist3 = pdfarray.getArrayList();
                arraylist3.addAll(arraylist1.subList(l * j, l * j + i1));
                pdfdictionary.put(PdfName.KIDS, pdfarray);
                if(arraylist.size() > 1)
                {
                    if(l % leafSize == 0)
                        arraylist2.add(writer.getPdfIndirectReference());
                    pdfdictionary.put(PdfName.PARENT, (PdfIndirectReference)arraylist2.get(l / leafSize));
                }
                writer.addToBody(pdfdictionary, (PdfIndirectReference)arraylist.get(l));
            }

            if(arraylist.size() == 1)
            {
                topParent = (PdfIndirectReference)arraylist.get(0);
                return topParent;
            }
            arraylist1 = arraylist;
            arraylist = arraylist2;
            arraylist2 = new ArrayList();
        } while(true);
    }

    PdfIndirectReference getTopParent()
    {
        return topParent;
    }

    void setLinearMode(PdfIndirectReference pdfindirectreference)
    {
        if(parents.size() > 1)
            throw new RuntimeException("Linear page mode can only be called with a single parent.");
        if(pdfindirectreference != null)
        {
            topParent = pdfindirectreference;
            parents.clear();
            parents.add(pdfindirectreference);
        }
        leafSize = 0x989680;
    }

    void addPage(PdfIndirectReference pdfindirectreference)
    {
        pages.add(pdfindirectreference);
    }

    int reorderPages(int ai[])
        throws DocumentException
    {
        if(ai == null)
            return pages.size();
        if(parents.size() > 1)
            throw new DocumentException("Page reordering requires a single parent in the page tree. Call PdfWriter.setLinearMode() after open.");
        if(ai.length != pages.size())
            throw new DocumentException("Page reordering requires an array with the same size as the number of pages.");
        int i = pages.size();
        boolean aflag[] = new boolean[i];
        for(int j = 0; j < i; j++)
        {
            int k = ai[j];
            if(k < 1 || k > i)
                throw new DocumentException("Page reordering requires pages between 1 and " + i + ". Found " + k + ".");
            if(aflag[k - 1])
                throw new DocumentException("Page reordering requires no page repetition. Page " + k + " is repeated.");
            aflag[k - 1] = true;
        }

        Object aobj[] = pages.toArray();
        for(int l = 0; l < i; l++)
            pages.set(l, aobj[ai[l] - 1]);

        return i;
    }

    private ArrayList pages;
    private ArrayList parents;
    private int leafSize;
    private PdfWriter writer;
    private PdfIndirectReference topParent;
}
