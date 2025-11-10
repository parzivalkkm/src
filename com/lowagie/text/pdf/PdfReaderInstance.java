// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfImportedPage, PdfDictionary, PRStream, PdfRectangle, 
//            PdfLiteral, PdfNumber, PdfReader, PdfWriter, 
//            PdfName, PdfObject, RandomAccessFileOrArray, PdfStream

class PdfReaderInstance
{

    PdfReaderInstance(PdfReader pdfreader, PdfWriter pdfwriter)
    {
        importedPages = new HashMap();
        visited = new HashMap();
        nextRound = new ArrayList();
        reader = pdfreader;
        writer = pdfwriter;
        file = pdfreader.getSafeFile();
        myXref = new int[pdfreader.getXrefSize()];
    }

    PdfReader getReader()
    {
        return reader;
    }

    PdfImportedPage getImportedPage(int i)
    {
        if(!reader.isOpenedWithFullPermissions())
            throw new IllegalArgumentException("PdfReader not opened with owner password");
        if(i < 1 || i > reader.getNumberOfPages())
            throw new IllegalArgumentException("Invalid page number: " + i);
        Integer integer = new Integer(i);
        PdfImportedPage pdfimportedpage = (PdfImportedPage)importedPages.get(integer);
        if(pdfimportedpage == null)
        {
            pdfimportedpage = new PdfImportedPage(this, writer, i);
            importedPages.put(integer, pdfimportedpage);
        }
        return pdfimportedpage;
    }

    int getNewObjectNumber(int i, int j)
    {
        if(myXref[i] == 0)
        {
            myXref[i] = writer.getIndirectReferenceNumber();
            nextRound.add(new Integer(i));
        }
        return myXref[i];
    }

    RandomAccessFileOrArray getReaderFile()
    {
        return file;
    }

    PdfObject getResources(int i)
    {
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(reader.getPageNRelease(i).get(PdfName.RESOURCES));
        return pdfobject;
    }

    PdfStream getFormXObject(int i, int j)
        throws IOException
    {
        PdfDictionary pdfdictionary = reader.getPageNRelease(i);
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.CONTENTS));
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        byte abyte0[] = null;
        if(pdfobject != null)
        {
            if(pdfobject.isStream())
                pdfdictionary1.putAll((PRStream)pdfobject);
            else
                abyte0 = reader.getPageContent(i, file);
        } else
        {
            abyte0 = new byte[0];
        }
        pdfdictionary1.put(PdfName.RESOURCES, PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.RESOURCES)));
        pdfdictionary1.put(PdfName.TYPE, PdfName.XOBJECT);
        pdfdictionary1.put(PdfName.SUBTYPE, PdfName.FORM);
        PdfImportedPage pdfimportedpage = (PdfImportedPage)importedPages.get(new Integer(i));
        pdfdictionary1.put(PdfName.BBOX, new PdfRectangle(pdfimportedpage.getBoundingBox()));
        PdfArray pdfarray = pdfimportedpage.getMatrix();
        if(pdfarray == null)
            pdfdictionary1.put(PdfName.MATRIX, IDENTITYMATRIX);
        else
            pdfdictionary1.put(PdfName.MATRIX, pdfarray);
        pdfdictionary1.put(PdfName.FORMTYPE, ONE);
        PRStream prstream;
        if(abyte0 == null)
        {
            prstream = new PRStream((PRStream)pdfobject, pdfdictionary1);
        } else
        {
            prstream = new PRStream(reader, abyte0, j);
            prstream.putAll(pdfdictionary1);
        }
        return prstream;
    }

    void writeAllVisited()
        throws IOException
    {
        while(!nextRound.isEmpty()) 
        {
            ArrayList arraylist = nextRound;
            nextRound = new ArrayList();
            int i = 0;
            while(i < arraylist.size()) 
            {
                Integer integer = (Integer)arraylist.get(i);
                if(!visited.containsKey(integer))
                {
                    visited.put(integer, null);
                    int j = integer.intValue();
                    writer.addToBody(reader.getPdfObjectRelease(j), myXref[j]);
                }
                i++;
            }
        }
    }

    void writeAllPages()
        throws IOException
    {
        file.reOpen();
        PdfImportedPage pdfimportedpage;
        for(Iterator iterator = importedPages.values().iterator(); iterator.hasNext(); writer.addToBody(pdfimportedpage.getFormXObject(writer.getCompressionLevel()), pdfimportedpage.getIndirectReference()))
            pdfimportedpage = (PdfImportedPage)iterator.next();

        writeAllVisited();
        try
        {
            reader.close();
            file.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_112;
        Exception exception1;
        exception1;
        try
        {
            reader.close();
            file.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    static final PdfLiteral IDENTITYMATRIX = new PdfLiteral("[1 0 0 1 0 0]");
    static final PdfNumber ONE = new PdfNumber(1);
    int myXref[];
    PdfReader reader;
    RandomAccessFileOrArray file;
    HashMap importedPages;
    PdfWriter writer;
    HashMap visited;
    ArrayList nextRound;

}
